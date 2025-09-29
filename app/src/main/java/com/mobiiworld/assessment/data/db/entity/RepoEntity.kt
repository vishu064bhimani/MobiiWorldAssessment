package com.mobiiworld.assessment.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repos")
data class RepoEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val stars: Int,
    val isBookmarked: Boolean = false,
)