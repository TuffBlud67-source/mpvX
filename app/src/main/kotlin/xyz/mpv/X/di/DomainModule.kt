package xyz.mpv.X.di

import xyz.mpv.X.domain.anime4k.Anime4KManager
import xyz.mpv.X.domain.hdr.HdrToysManager
import xyz.mpv.X.repository.wyzie.WyzieSearchRepository
import xyz.mpv.X.ui.player.PlaybackManager
import xyz.mpv.X.ui.player.HeadlessPlaybackController
import okhttp3.OkHttpClient
import org.koin.dsl.module
import org.koin.android.ext.koin.androidContext
import java.util.concurrent.TimeUnit

import xyz.mpv.X.ui.browser.miniplayer.MiniPlayerStateManager

val domainModule = module {
    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    single { Anime4KManager(androidContext()) }
    single { HdrToysManager(androidContext()) }
    single { WyzieSearchRepository(androidContext(), get(), get(), get()) }
    single { PlaybackManager(get()) }
    single { MiniPlayerStateManager() }
    single { HeadlessPlaybackController(androidContext()) }
}


