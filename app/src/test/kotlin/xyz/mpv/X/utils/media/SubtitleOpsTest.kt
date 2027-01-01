package xyz.mpv.X.utils.media

import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.After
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
    MPVLifecycleLock.onTeardownComplete()
  }

  @After
  fun tearDown() {
    MPVLifecycleLock.onTeardownComplete()
    stopKoin()
  }

  @Test
  fun shouldSkipNetworkSubtitleAutoload_skipsPlaylistsAndGenericNames() {
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/live/stream.m3u8", "stream.m3u8"))
    assertTrue(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/video.mp4", "Network Stream"))
    assertFalse(SubtitleOps.shouldSkipNetworkSubtitleAutoload("https://media.example.com/movies/sample_video.mp4", "sample_video.mp4"))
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
