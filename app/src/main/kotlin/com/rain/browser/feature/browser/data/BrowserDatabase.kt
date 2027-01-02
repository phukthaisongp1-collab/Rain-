package com.rain.browser.feature.browser.data

import androidx.room3.ColumnInfo
import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.PrimaryKey
import androidx.room3.Query
import androidx.room3.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "browser_tabs",
    indices = [
        Index(value = ["position"]),
        Index(value = ["last_accessed_at"])
    ]
)
data class BrowserTabEntity(
    @PrimaryKey
    @ColumnInfo(name = "tab_id")
    val tabId: String,
    val url: String?,
    val title: String,
    val position: Int,
    val selected: Boolean,
    @ColumnInfo(name = "can_go_back")
    val canGoBack: Boolean,
    @ColumnInfo(name = "can_go_forward")
    val canGoForward: Boolean,
    @ColumnInfo(name = "last_accessed_at")
    val lastAccessedAt: Long
)

@Entity(
    tableName = "browser_history",
    indices = [
        Index(value = ["visited_at"]),
        Index(value = ["normalized_url"])
    ]
)
data class BrowserHistoryEntity(
    @PrimaryKey
    @ColumnInfo(name = "visit_id")
    val visitId: String,
    val url: String,
    @ColumnInfo(name = "normalized_url")
    val normalizedUrl: String,
    val title: String,
    @ColumnInfo(name = "visited_at")
    val visitedAt: Long
)

@Entity(
    tableName = "bookmarks",
    indices = [
        Index(value = ["normalized_url", "folder_key"], unique = true),
        Index(value = ["created_at"])
    ]
)
data class BookmarkEntity(
    @PrimaryKey
    @ColumnInfo(name = "bookmark_id")
    val bookmarkId: String,
    val url: String,
    @ColumnInfo(name = "normalized_url")
    val normalizedUrl: String,
    val title: String,
    @ColumnInfo(name = "folder_id")
    val folderId: String?,
    @ColumnInfo(name = "folder_key")
    val folderKey: String,
    @ColumnInfo(name = "created_at")
    val createdAt: Long
)

@Dao
interface BrowserDao {
    @Query("SELECT * FROM browser_tabs ORDER BY position ASC")
    fun observeTabs(): Flow<List<BrowserTabEntity>>

    @Query("SELECT * FROM browser_tabs ORDER BY position ASC")
    suspend fun getTabs(): List<BrowserTabEntity>

    @Query("SELECT * FROM browser_tabs WHERE tab_id = :tabId LIMIT 1")
    suspend fun getTab(tabId: String): BrowserTabEntity?

    @Query("SELECT * FROM browser_tabs WHERE selected = 1 LIMIT 1")
    suspend fun getSelectedTab(): BrowserTabEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTab(tab: BrowserTabEntity)

    @Query("""
        UPDATE browser_tabs
        SET selected = CASE WHEN tab_id = :tabId THEN 1 ELSE 0 END,
            last_accessed_at = CASE WHEN tab_id = :tabId THEN :lastAccessedAt ELSE last_accessed_at END
    """)
    suspend fun selectTab(tabId: String, lastAccessedAt: Long)

    @Query("UPDATE browser_tabs SET can_go_back = 0, can_go_forward = 0")
    suspend fun resetNavigationHistory()

    @Query("""
        UPDATE browser_tabs
        SET url = :url, title = :title, can_go_back = :canGoBack,
            can_go_forward = :canGoForward, last_accessed_at = :lastAccessedAt
        WHERE tab_id = :tabId
    """)
    suspend fun updateNavigation(
        tabId: String,
        url: String?,
        title: String,
        canGoBack: Boolean,
        canGoForward: Boolean,
        lastAccessedAt: Long
    )

    @Query("""
        UPDATE browser_tabs
        SET url = :url, last_accessed_at = :lastAccessedAt
        WHERE tab_id = :tabId
    """)
    suspend fun updateStartedNavigation(tabId: String, url: String, lastAccessedAt: Long)

    @Query("DELETE FROM browser_tabs WHERE tab_id = :tabId")
    suspend fun deleteTab(tabId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(visit: BrowserHistoryEntity)

    @Query("SELECT * FROM browser_history ORDER BY visited_at DESC")
    fun observeHistory(): Flow<List<BrowserHistoryEntity>>

    @Query("DELETE FROM browser_history WHERE visit_id = :visitId")
    suspend fun deleteHistory(visitId: String)

    @Query("DELETE FROM browser_history")
    suspend fun clearHistory()

    @Query("SELECT * FROM bookmarks WHERE bookmark_id = :bookmarkId LIMIT 1")
    suspend fun getBookmark(bookmarkId: String): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("SELECT * FROM bookmarks ORDER BY created_at DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("DELETE FROM bookmarks WHERE bookmark_id = :bookmarkId")
    suspend fun deleteBookmark(bookmarkId: String)
}

@Database(
    entities = [
        BrowserTabEntity::class,
        BrowserHistoryEntity::class,
        BookmarkEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class BrowserDatabase : RoomDatabase() {
    abstract fun browserDao(): BrowserDao
}
