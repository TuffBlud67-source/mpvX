package xyz.mpv.X.utils.media

import android.util.Log
import xyz.mpv.X.domain.playbackstate.repository.PlaybackStateRepository
import org.koin.java.KoinJavaComponent.inject
import java.io.File

/**
 * Utility for managing playback state when files are renamed or deleted.
 */
object PlaybackStateOps {
  private const val TAG = "PlaybackStateOps"
  private val repository: PlaybackStateRepository by inject(PlaybackStateRepository::class.java)

  /**
   * Called when a video file is renamed
   * Updates the playback state entry to use the new filename
   *
   * @param oldPath The original file path
   * @param newPath The new file path after renaming
   */
  suspend fun onVideoRenamed(
    oldPath: String,
    newPath: String,
  ) {
    if (oldPath.isBlank() || newPath.isBlank()) return
    // Content-keyed playback states (size + duration) survive renames/moves untouched.
    // Legacy bare-filename rows are intentionally left alone so same-named files in
    // other folders are never mutated.
    Log.d(TAG, "Preserved playback state across rename: $oldPath -> $newPath")
  }

  /**
   * Called when a video file is deleted.
   */
  suspend fun onVideoDeleted(filePath: String) {
    if (filePath.isBlank()) return
    // Do not delete by bare filename: legacy rows may be shared with same-named files
    // in other folders, and content-keyed rows are tied to the media content itself.
    Log.d(TAG, "Skipped bare-filename playback state delete for: $filePath")
  }
}
