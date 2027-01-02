package xyz.mpv.X.utils.media

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.util.Log
import com.github.k1rakishou.fsaf.FileManager
import com.yubyf.truetypeparser.TTFFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

val DEFAULT_SUBTITLE_FONT_FILES =
  listOf(
    "Roboto-Regular.ttf",
    "Roboto-Bold.ttf",
    "Roboto-Italic.ttf",
    "Roboto-BoldItalic.ttf",
  )
private const val LEGACY_VARIABLE_SUBTITLE_FONT_FILE = "Roboto-VariableFont_wdth,wght.ttf"
const val DEFAULT_SUBTITLE_FONT_NAME = "Roboto"
const val DEFAULT_SUBTITLE_FONT_SIZE = 46
const val DEFAULT_SUBTITLE_BORDER_SIZE = 2

/** Returns the subtitle font family to pass to libmpv, falling back to Roboto when blank. */
fun resolveSubtitleFont(preferredFont: String): String =
  preferredFont.trim().ifEmpty { DEFAULT_SUBTITLE_FONT_NAME }

/**
 * Ensures the bundled static hinted Roboto subtitle fonts exist in the app's internal `fonts/`
 * directory (and removes any legacy variable font file) so libmpv/libass can resolve
 * [DEFAULT_SUBTITLE_FONT_NAME] sharply via `sub-fonts-dir`.
 */
fun ensureDefaultSubtitleFont(context: Context): File? =
  runCatching {
    val fontsDir = File(context.filesDir, "fonts").apply { mkdirs() }
    val legacyFile = File(fontsDir, LEGACY_VARIABLE_SUBTITLE_FONT_FILE)
    if (legacyFile.exists()) {
      legacyFile.delete()
    }
    DEFAULT_SUBTITLE_FONT_FILES.forEach { fileName ->
      runCatching {
        val target = File(fontsDir, fileName)
        if (target.exists() && target.length() > 0L) {
          return@runCatching
        }
        val tempFile = File(fontsDir, "$fileName.tmp")
        context.assets.open("fonts/$fileName").use { input ->
          tempFile.outputStream().use { output ->
            input.copyTo(output)
          }
        }
        if (!tempFile.renameTo(target)) {
          tempFile.copyTo(target, overwrite = true)
          tempFile.delete()
        }
      }.onFailure { e ->
        Log.e("SubtitlesPreferences", "Error extracting default subtitle font $fileName", e)
      }
    }
    File(fontsDir, DEFAULT_SUBTITLE_FONT_FILES.first()).takeIf { it.exists() && it.length() > 0L }
  }.onFailure { e ->
    Log.e("SubtitlesPreferences", "Error preparing default subtitle fonts", e)
  }.getOrNull()

/** Copies font files from the selected directory to the app's internal storage. */
@SuppressLint("UseKtx")
fun copyFontsFromDirectory(
  context: Context,
  fileManager: FileManager,
  uriString: String,
) {
  runCatching {
    val destinationPath = context.filesDir.path + "/fonts"
    val destinationDir = fileManager.fromPath(destinationPath)

    if (!fileManager.exists(destinationDir)) {
      File(destinationPath).mkdirs()
    }

    val sourceDir = fileManager.fromUri(Uri.parse(uriString))
    if (sourceDir != null && fileManager.exists(sourceDir)) {
      fileManager.listFiles(sourceDir).forEach { file ->
        if (fileManager.isFile(file)) {
          val fileName = fileManager.getName(file)
          if (fileName.lowercase().matches(".*\\.[ot]tf$".toRegex())) {
            val inputStream = fileManager.getInputStream(file) ?: return@forEach
            val outputFile = File(destinationPath, fileName)
            outputFile.outputStream().use { outputStream ->
              inputStream.use { it.copyTo(outputStream) }
            }
          }
        }
      }
    }
  }.onFailure { e ->
    Log.e("SubtitlesPreferences", "Error copying fonts", e)
  }
}

// getSimplifiedPathFromUri is defined in AdvancedPreferencesScreen.kt within this package.

/** Represents a custom font discovered in the app's internal fonts directory. */
data class CustomFontEntry(
  val familyName: String,
  val file: File,
)

/**
 * Loads custom fonts (family name + file) from the app's internal fonts directory for previews.
 * Returns one entry per family name (first match kept if duplicates exist).
 */
suspend fun loadCustomFontEntries(context: Context): List<CustomFontEntry> =
  withContext(Dispatchers.IO) {
    val fontsDir = File(context.filesDir, "fonts")
    if (!fontsDir.exists()) return@withContext emptyList()

    val fontFiles =
      fontsDir
        .listFiles()
        ?.filter { it.isFile && it.name.lowercase(Locale.ROOT).matches(".*\\.[ot]tf$".toRegex()) }
        .orEmpty()

    val entries = mutableListOf<CustomFontEntry>()
    val seenFamilies = mutableSetOf<String>()

    for (fontFile in fontFiles) {
      val familyName =
        runCatching {
          fontFile.inputStream().use { input ->
            TTFFile
              .open(input)
              .families
              .values
              .firstOrNull()
          }
        }.getOrNull()

      if (!familyName.isNullOrBlank() && seenFamilies.add(familyName)) {
        entries += CustomFontEntry(familyName, fontFile)
      }
    }

    entries.sortedBy { it.familyName }
  }
