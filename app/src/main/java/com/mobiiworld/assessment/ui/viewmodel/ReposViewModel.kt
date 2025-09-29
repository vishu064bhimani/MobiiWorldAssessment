package com.mobiiworld.assessment.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.mobiiworld.assessment.data.model.RepoModel
import com.mobiiworld.assessment.data.repository.RepoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


@HiltViewModel
class ReposViewModel @Inject constructor(
    repository: RepoRepository
) : ViewModel() {
    val repos: Flow<PagingData<RepoModel>> = repository.pagedRepos().cachedIn(viewModelScope)
}