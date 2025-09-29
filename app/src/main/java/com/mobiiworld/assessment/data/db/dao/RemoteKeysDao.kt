package com.mobiiworld.assessment.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mobiiworld.assessment.data.db.entity.RemoteKeys


@Dao
interface RemoteKeysDao {
    @Query("SELECT * FROM remote_keys WHERE label = :label")
    suspend fun remoteKeys(label: String = "square"): RemoteKeys?


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(keys: RemoteKeys)


    @Query("DELETE FROM remote_keys WHERE label = :label")
    suspend fun delete(label: String = "square")
}