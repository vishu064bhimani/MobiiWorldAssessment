package com.mobiiworld.assessment.data.api

import com.mobiiworld.assessment.data.model.RepoDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface ApiService {
    @GET("orgs/square/repos")
    suspend fun getOrgRepos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
    ): List<RepoDto>
}