package com.mobiiworld.assessment.data.model

import com.google.gson.annotations.SerializedName

data class RepoDto(
    val id: Long,
    val name: String,
    @SerializedName("stargazers_count")
    val stars: Int,
)