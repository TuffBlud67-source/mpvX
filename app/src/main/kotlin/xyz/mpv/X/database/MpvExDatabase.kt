package xyz.mpv.X.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import xyz.mpv.X.database.converters.NetworkProtocolConverter
import xyz.mpv.X.database.dao.HybridMediaDao
import xyz.mpv.X.database.dao.NetworkConnectionDao
import xyz.mpv.X.database.dao.PlaybackStateDao
import xyz.mpv.X.database.dao.PlaylistDao
import xyz.mpv.X.database.dao.RecentlyPlayedDao
import xyz.mpv.X.database.dao.VideoMetadataDao
import xyz.mpv.X.database.dao.ShortsMediaDao
import xyz.mpv.X.database.entities.HybridMediaEntity
import xyz.mpv.X.database.entities.HybridMediaRootEntity
import xyz.mpv.X.database.entities.PlaybackStateEntity
import xyz.mpv.X.database.entities.PlaylistEntity
import xyz.mpv.X.database.entities.PlaylistItemEntity
import xyz.mpv.X.database.entities.RecentlyPlayedEntity
import xyz.mpv.X.database.entities.ShortsMediaEntity
import xyz.mpv.X.database.entities.VideoMetadataEntity
import xyz.mpv.X.domain.network.NetworkConnection

@Database(
  entities = [
    PlaybackStateEntity::class,
    RecentlyPlayedEntity::class,
    VideoMetadataEntity::class,
    NetworkConnection::class,
    PlaylistEntity::class,
    PlaylistItemEntity::class,
    ShortsMediaEntity::class,
    HybridMediaEntity::class,
    HybridMediaRootEntity::class,
  ],
  version = 15,
  exportSchema = true,
)
@TypeConverters(NetworkProtocolConverter::class)
abstract class MpvExDatabase : RoomDatabase() {
  abstract fun videoDataDao(): PlaybackStateDao

  abstract fun recentlyPlayedDao(): RecentlyPlayedDao

  abstract fun videoMetadataDao(): VideoMetadataDao

  abstract fun networkConnectionDao(): NetworkConnectionDao

  abstract fun playlistDao(): PlaylistDao

  abstract fun shortsMediaDao(): ShortsMediaDao

  abstract fun hybridMediaDao(): HybridMediaDao
}
