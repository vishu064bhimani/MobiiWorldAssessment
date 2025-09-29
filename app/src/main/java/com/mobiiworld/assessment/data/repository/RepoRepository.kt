package com.mobiiworld.assessment.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.mobiiworld.assessment.data.api.ApiService
import com.mobiiworld.assessment.data.db.AppDatabase
import com.mobiiworld.assessment.data.db.entity.RepoEntity
import com.mobiiworld.assessment.data.model.RepoModel
import com.mobiiworld.assessment.data.paging.ReposRemoteMediator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class RepoRepository(
    private val api: ApiService,
    private val db: AppDatabase,
) {
    private val repoDao = db.repoDao()

    @OptIn(ExperimentalPagingApi::class)
    fun pagedRepos(): Flow<PagingData<RepoModel>> =
        Pager(
            config = PagingConfig(pageSize = 40, prefetchDistance = 1,
                enablePlaceholders = true,
                initialLoadSize = 40),
            remoteMediator = ReposRemoteMediator(api, db),
            pagingSourceFactory = { repoDao.pagingSource() }
        ).flow.map { paging -> paging.map { it.toModel() } }

    fun observeRepo(id: Long): Flow<RepoModel?> =
        repoDao.observeById(id).map { it?.toModel() }


    suspend fun setBookmark(id: Long, bookmarked: Boolean) = repoDao.setBookmark(id, bookmarked)
}


private fun RepoEntity.toModel() = RepoModel(id, name, stars, isBookmarked)