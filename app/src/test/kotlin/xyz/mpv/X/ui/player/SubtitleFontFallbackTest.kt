package xyz.mpv.X.ui.player

import org.junit.Assert.assertEquals
import org.junit.Test
import xyz.mpv.X.utils.media.DEFAULT_SUBTITLE_BORDER_SIZE
import xyz.mpv.X.utils.media.DEFAULT_SUBTITLE_FONT_NAME
import xyz.mpv.X.utils.media.DEFAULT_SUBTITLE_FONT_SIZE
import xyz.mpv.X.utils.media.resolveSubtitleFont

class SubtitleFontFallbackTest {

  @Test
  fun resolveSubtitleFont_blankFontPreference_returnsRoboto() {
    assertEquals(DEFAULT_SUBTITLE_FONT_NAME, resolveSubtitleFont(""))
    assertEquals(DEFAULT_SUBTITLE_FONT_NAME, resolveSubtitleFont("   "))
  }

  @Test
  fun resolveSubtitleFont_customFontPreference_preservesCustomFont() {
    assertEquals("Open Sans", resolveSubtitleFont("Open Sans"))
  }

  @Test
  fun defaultSubtitleFontSize_is46() {
    assertEquals(46, DEFAULT_SUBTITLE_FONT_SIZE)
  }

  @Test
  fun defaultSubtitleBorderSize_is2() {
    assertEquals(2, DEFAULT_SUBTITLE_BORDER_SIZE)
  }
}
