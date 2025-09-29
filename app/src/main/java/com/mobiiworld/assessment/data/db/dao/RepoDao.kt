package com.mobiiworld.assessment.data.db.dao

import androidx.paging.PagingSource
import androidx.room.*
import com.mobiiworld.assessment.data.db.entity.RepoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface RepoDao {
    @Query("SELECT * FROM repos")
    fun pagingSource(): PagingSource<Int, RepoEntity>


    @Query("SELECT * FROM repos WHERE id = :id")
    fun observeById(id: Long): Flow<RepoEntity?>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<RepoEntity>)


    @Query("DELETE FROM repos")
    suspend fun clearAll()


    @Query("UPDATE repos SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmark(id: Long, bookmarked: Boolean)


    @Query("SELECT COUNT(*) FROM repos WHERE isBookmarked = 1")
    fun bookmarkCount(): Flow<Int>
}