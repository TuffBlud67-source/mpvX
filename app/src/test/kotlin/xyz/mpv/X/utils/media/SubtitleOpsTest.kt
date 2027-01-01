package xyz.mpv.X.utils.media

import android.net.Uri
import com.sun.net.httpserver.HttpServer
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import xyz.mpv.X.preferences.SubtitlesPreferences
import xyz.mpv.X.repository.NetworkRepository
import xyz.mpv.X.ui.player.MPVLifecycleLock
import java.net.InetSocketAddress
import java.net.URI

class SubtitleOpsTest {

  private data class SubAddCall(
    val url: String,
    val flag: String,
    val title: String?,
  )

  private val networkRepository = mockk<NetworkRepository>(relaxed = true)
  private val subtitlesPreferences = mockk<SubtitlesPreferences>(relaxed = true)

  @Before
  fun setUp() {
    stopKoin()
    startKoin {
      modules(
        module {
          single { networkRepository }
          single { subtitlesPreferences }
        },
      )
    }

    mockkStatic(Uri::class)
    every { Uri.parse(any()) } answers {
      val raw = firstArg<String>()
      val parsed = runCatching { URI(raw) }.getOrNull()
      mockk<Uri>(relaxed = true) {
        every { scheme } returns parsed?.scheme
        every { host } returns parsed?.host
        every { path } returns parsed?.path
        every { query } returns parsed?.query
        every { lastPathSegment } returns parsed?.path?.substringAfterLast('/')
        every { this@mockk.toString() } returns raw
      }
    }

    MPVLifecycleLock.onTeardownComplete()
  }

  @After
  fun tearDown() {
    MPVLifecycleLock.onTeardownComplete()
    unmockkAll()
    stopKoin()
  }

  @Test
  fun shouldSkipNetworkSubtitleAutoload_skipsSignedPlaylistAndNonMediaUrls_allowsDirectMedia() {
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://cdn.example.com/video.mp4?token=abc123", "video.mp4"))
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/live/stream.m3u8", "stream.m3u8"))
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://example.com/watch/12345", "12345"))
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/video.mp4", "Network Stream"))
    assertFalse(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/movies/sample_video.mp4", "sample_video.mp4"))
  }

  @Test
  fun autoloadSubtitles_onlyAddsHttpSubtitlesThatExist() = runTest {
    val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
    try {
      server.createContext("/movies/sample_video.ass") { exchange ->
        exchange.responseHeaders.add("Content-Type", "text/plain")
        exchange.sendResponseHeaders(200, -1)
        exchange.close()
      }
      server.createContext("/") { exchange ->
        exchange.sendResponseHeaders(404, -1)
        exchange.close()
      }
      server.start()

      MPVLifecycleLock.onNativeInitialized()
      every { subtitlesPreferences.disableSubtitlesByDefault.get() } returns false

      val calls = mutableListOf<SubAddCall>()
      val baseUrl = "http://127.0.0.1:${server.address.port}/movies"
      assertFalse(SubtitleOps.shouldSkipNetworkSubtitleAutoload("$baseUrl/sample_video.mp4", "sample_video.mp4"))
      assertTrue(SubtitleOps.httpSubtitleExists("$baseUrl/sample_video.ass"))
      SubtitleOps.autoloadSubtitlesInternal(
        videoFilePath = "$baseUrl/sample_video.mp4",
        videoFileName = "sample_video.mp4",
        subAdd = { url, flag, title -> calls += SubAddCall(url, flag, title) },
      )

      assertEquals(
        listOf(SubAddCall("$baseUrl/sample_video.ass", "select", "sample_video.ass")),
        calls,
      )
    } finally {
      server.stop(0)
    }
  }

  @Test
  fun autoloadSubtitles_doesNotInvokeMpvWhenTearingDown() = runTest {
    MPVLifecycleLock.onNativeInitialized()
    MPVLifecycleLock.onTeardownStart()
    every { subtitlesPreferences.disableSubtitlesByDefault.get() } returns false

    val calls = mutableListOf<SubAddCall>()
    SubtitleOps.autoloadSubtitlesInternal(
      videoFilePath = "ftp://media.example.com/movies/sample_video.mp4",
      videoFileName = "sample_video.mp4",
      subAdd = { url, flag, title -> calls += SubAddCall(url, flag, title) },
    )

    assertTrue(calls.isEmpty())
  }
}
