package com.mobiiworld.assessment.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.mobiiworld.assessment.data.api.ApiService
import com.mobiiworld.assessment.data.db.AppDatabase
import com.mobiiworld.assessment.data.db.entity.RemoteKeys
import com.mobiiworld.assessment.data.db.entity.RepoEntity
import kotlinx.coroutines.flow.firstOrNull


private const val PER_PAGE = 20


@OptIn(ExperimentalPagingApi::class)
class ReposRemoteMediator(
    private val api: ApiService,
    private val db: AppDatabase,
) : RemoteMediator<Int, RepoEntity>() {

    override suspend fun load(
        loadType: LoadType, state: PagingState<Int, RepoEntity>
    ): MediatorResult = try {
        val remoteKeysDao = db.remoteKeysDao()
        val repoDao = db.repoDao()

        val nextPage = when (loadType) {
            LoadType.REFRESH -> 1
            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
            LoadType.APPEND -> remoteKeysDao.remoteKeys()?.nextPage ?: 1
        }

        val network = api.getOrgRepos( page = nextPage, perPage = PER_PAGE)

        val entities = network.map { dto ->
            val existing = db.repoDao().observeById(dto.id).firstOrNull()
            RepoEntity(
                id = dto.id,
                name = dto.name,
                stars = dto.stars,
                isBookmarked = existing?.isBookmarked ?: false
            )
        }

        val endReached = entities.isEmpty()

        db.withTransaction {
            if (loadType == LoadType.REFRESH) {
                db.repoDao().clearAll()
                remoteKeysDao.delete()
            }
            repoDao.upsertAll(entities)
            val newNext = if (endReached) null else (nextPage + 1)
            remoteKeysDao.insert(RemoteKeys(nextPage = newNext))
        }

        MediatorResult.Success(endOfPaginationReached = endReached)
    } catch (t: Throwable) {
        MediatorResult.Error(t)
    }
}