package com.mobiiworld.assessment.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.mobiiworld.assessment.R
import com.mobiiworld.assessment.navigation.RepoScreens
import com.mobiiworld.assessment.ui.components.AppScaffold
import com.mobiiworld.assessment.ui.components.CenterError
import com.mobiiworld.assessment.ui.components.CenterLoading
import com.mobiiworld.assessment.ui.components.RepoRow
import com.mobiiworld.assessment.ui.viewmodel.ReposViewModel

@Composable
fun HomeScreen(navController: NavController, vm: ReposViewModel = hiltViewModel()) {

    val repos  = vm.repos.collectAsLazyPagingItems()
    AppScaffold(title = stringResource(R.string.homeTitle)) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding)
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(repos.itemCount,) { index ->
                    val repo = repos[index]

                    AnimatedVisibility(
                        visible = true,
                        enter = slideInVertically(
                            initialOffsetY = { it }
                        ) + fadeIn(),
                        exit = slideOutVertically() + fadeOut()
                    ) {
                        if (repo != null) RepoRow(repo, onClick = {
                            navController.navigate(RepoScreens.DetailsScreen.name + "/${repo.id}")
                        })
                    }
                }
                when (val s = repos.loadState.append) {
                    is LoadState.Loading -> item { FooterLoading() }
                    is LoadState.Error -> item { FooterError(s.error) { repos .retry() } }
                    else -> {}
                }
            }

            when (val s = repos .loadState.refresh) {
                is LoadState.Loading -> CenterLoading()
                is LoadState.Error -> CenterError(throwable = s.error, onRetry = { repos.retry() })
                else -> Unit
            }
        }
    }
}

@Composable
private fun FooterLoading() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(16.dp), Arrangement.Center
    ) { CircularProgressIndicator() }
}

@Composable
private fun FooterError(t: Throwable, onRetry: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Load more failed: ${t.localizedMessage ?: t}")
        TextButton(onClick = onRetry) { Text("Retry") }
    }
}