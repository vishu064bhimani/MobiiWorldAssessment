package com.mobiiworld.assessment.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mobiiworld.assessment.data.db.dao.RemoteKeysDao
import com.mobiiworld.assessment.data.db.dao.RepoDao
import com.mobiiworld.assessment.data.db.entity.RemoteKeys
import com.mobiiworld.assessment.data.db.entity.RepoEntity


@Database(
    entities = [RepoEntity::class, RemoteKeys::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun repoDao(): RepoDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}