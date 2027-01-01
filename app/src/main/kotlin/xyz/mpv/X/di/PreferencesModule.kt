package xyz.mpv.X.di

import xyz.mpv.X.database.MpvExDatabase
import xyz.mpv.X.preferences.AdvancedPreferences
import xyz.mpv.X.preferences.AppearancePreferences
import xyz.mpv.X.preferences.AudioPreferences
import xyz.mpv.X.preferences.BrowserPreferences
import xyz.mpv.X.preferences.DecoderPreferences
import xyz.mpv.X.preferences.FoldersPreferences
import xyz.mpv.X.preferences.GesturePreferences
import xyz.mpv.X.preferences.PlayerPreferences
import xyz.mpv.X.preferences.SettingsManager
import xyz.mpv.X.preferences.SubtitlesPreferences
import xyz.mpv.X.preferences.UiPreferences
import xyz.mpv.X.ui.player.PlayerTutorialManager
import xyz.mpv.X.preferences.preference.AndroidPreferenceStore
import xyz.mpv.X.preferences.preference.PreferenceStore
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val PreferencesModule =
  module {
    single { AndroidPreferenceStore(androidContext()) }.bind(PreferenceStore::class)

    single { AppearancePreferences(get()) }
    singleOf(::PlayerPreferences)
    singleOf(::GesturePreferences)
    singleOf(::DecoderPreferences)
    singleOf(::SubtitlesPreferences)
    singleOf(::AudioPreferences)
    singleOf(::AdvancedPreferences)
    single { BrowserPreferences(get(), androidContext()) }
    singleOf(::FoldersPreferences)
    singleOf(::SettingsManager)
    singleOf(::UiPreferences)
    singleOf(::PlayerTutorialManager)
  }
