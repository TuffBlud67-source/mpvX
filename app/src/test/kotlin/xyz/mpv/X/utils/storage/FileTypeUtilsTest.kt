package xyz.mpv.X.utils.storage

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FileTypeUtilsTest {

  @Test
  fun isSubtitleFileName_acceptsSubtitleExtensionsOnly() {
    assertTrue(FileTypeUtils.isSubtitleFileName("movie.srt"))
    assertTrue(FileTypeUtils.isSubtitleFileName("SHOW.ASS"))
    assertTrue(FileTypeUtils.isSubtitleFileName("clip.en.vtt"))
    assertTrue(FileTypeUtils.isSubtitleFileName("disc.idx"))
    assertTrue(FileTypeUtils.isSubtitleFileName("disc.sub"))
    assertTrue(FileTypeUtils.isSubtitleFileName("anime.ssa"))

    assertFalse(FileTypeUtils.isSubtitleFileName("movie.mp4"))
    assertFalse(FileTypeUtils.isSubtitleFileName("movie.mkv"))
    assertFalse(FileTypeUtils.isSubtitleFileName("notes.pdf"))
    assertFalse(FileTypeUtils.isSubtitleFileName("srt"))
    assertFalse(FileTypeUtils.isSubtitleFileName(""))
    assertFalse(FileTypeUtils.isSubtitleFileName(null))
  }
}
