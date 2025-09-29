package com.mobiiworld.assessment.ui.screens

import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.mobiiworld.assessment.R
import com.mobiiworld.assessment.ui.components.AppScaffold
import com.mobiiworld.assessment.ui.components.CenterError
import com.mobiiworld.assessment.ui.components.CenterLoading
import com.mobiiworld.assessment.ui.components.RepoDetails
import com.mobiiworld.assessment.ui.viewmodel.RepoDetailsViewModel
import com.mobiiworld.assessment.util.UiState

@Composable
fun DetailsScreen(navController: NavController, id: Long?,vm: RepoDetailsViewModel = hiltViewModel()) {
    val state = vm.state.collectAsStateWithLifecycle()
    AppScaffold(title = stringResource(R.string.detailsScreenTitle), showBackArrow = true, onBackArrowPress = {navController.popBackStack()}) {
        Box(Modifier.fillMaxSize().padding(it)) {
            when (val s = state.value) {
                UiState.Loading -> CenterLoading()
                is UiState.Error -> CenterError(message = s.message)
                is UiState.Data -> RepoDetails(s.value.name, s.value.stars, s.value.isBookmarked,
                    onToggle = vm::toggleBookmark)
                UiState.Idle -> {}
            }
        }
    }
}
