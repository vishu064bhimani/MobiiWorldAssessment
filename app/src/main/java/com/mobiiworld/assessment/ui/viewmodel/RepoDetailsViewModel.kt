package com.mobiiworld.assessment.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobiiworld.assessment.data.model.RepoModel
import com.mobiiworld.assessment.data.repository.RepoRepository
import com.mobiiworld.assessment.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class RepoDetailsViewModel @Inject constructor(
    private val repo: RepoRepository,
    savedState: SavedStateHandle
) : ViewModel() {

    val repoId: Long = checkNotNull(savedState["id"])
    private val _state = MutableStateFlow<UiState<RepoModel>>(UiState.Loading)
    val state: StateFlow<UiState<RepoModel>> = _state

    init {
        viewModelScope.launch {
            repo.observeRepo(repoId).collectLatest { model ->
                if (model == null) _state.value = UiState.Error("Not found")
                else _state.value = UiState.Data(model)
            }
        }
    }

    fun toggleBookmark() = viewModelScope.launch {
        val curr = (state.value as? UiState.Data)?.value ?: return@launch
        repo.setBookmark(curr.id, !curr.isBookmarked)
    }
}