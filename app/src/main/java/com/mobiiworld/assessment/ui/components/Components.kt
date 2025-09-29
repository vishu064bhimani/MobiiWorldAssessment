package com.mobiiworld.assessment.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mobiiworld.assessment.R
import com.mobiiworld.assessment.data.model.RepoModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    title: String,
    showBackArrow: Boolean = false,
    onBackArrowPress: () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(), topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (showBackArrow) {
                            Image(
                                painter = painterResource(R.drawable.ic_back),
                                contentDescription = "Back arrow",
                                modifier = Modifier.clickable(onClick = onBackArrowPress),
                                colorFilter = ColorFilter.tint(color = Color.Black)
                            )
                            Spacer(Modifier.width(10.dp))
                        }
                        Text(
                            text = title, style = TextStyle(
                                color = Color.Black,
                                fontSize = 25.sp, fontWeight = Bold
                            )
                        )
                    }
                }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.skyBlue), titleContentColor = Color.White
                )
            )
        }) { innerPadding ->
        content(innerPadding)
    }
}

@Composable
fun CenterLoading() {
    Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
}

@Composable
fun RepoRow(
    repo: RepoModel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick, modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 5.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.skyBlue))
    ) {
        Row(
            Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        repo.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.width(8.dp))
                    AnimatedVisibility(
                        visible = repo.isBookmarked,
                        enter = fadeIn(animationSpec = spring(stiffness = Spring.StiffnessLow)),
                        exit = fadeOut()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Bookmarked",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "⭐ ${repo.stars}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Black
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color.Black
            )
        }
    }
}

@Composable
fun RepoDetails(
    name: String,
    stars: Int,
    bookmarked: Boolean,
    onToggle: () -> Unit
) {
    var visible = remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible.value = true }

    val buttonScale = animateFloatAsState(
        targetValue = if (bookmarked) 1.1f else 1f,
        label = "bookmarkScale"
    )

    val cardElevation by animateDpAsState(
        targetValue = if (bookmarked) 12.dp else 6.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "cardElevation"
    )

    val base = colorResource(id = R.color.skyBlue)
    val accent = base.copy(alpha = 1f).compositeOver(Color(0x33000000)) // subtle deepening
    val containerColor by animateColorAsState(
        targetValue = if (bookmarked) accent else base,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "cardColor"
    )

    val animatedStars by animateIntAsState(
        targetValue = stars,
        animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
        label = "starsCount"
    )

    val pulse = remember { Animatable(1f) }
    LaunchedEffect(bookmarked) {
        if (bookmarked) {
            pulse.snapTo(1f)
            pulse.animateTo(
                1.05f,
                animationSpec = tween(180, easing = LinearOutSlowInEasing)
            )
            pulse.animateTo(
                1f,
                animationSpec = tween(180, easing = FastOutLinearInEasing)
            )
        }
    }

    AnimatedVisibility(
        visible = visible.value,
        enter = slideInVertically(initialOffsetY = { it / 3 }) + fadeIn(),
        exit = fadeOut()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.cardElevation(defaultElevation = cardElevation),
            colors = CardDefaults.cardColors(containerColor = containerColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .animateContentSize(), // animate layout changes smoothly
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = Bold,
                    color = Color.Black
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.graphicsLayer {
                        scaleX = pulse.value
                        scaleY = pulse.value
                    }
                ) {
                    Text(
                        text = "⭐ $animatedStars",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Black
                    )
                }

                GradientButton(
                    text = if (bookmarked) "Remove Bookmark" else "Add to Bookmarks",
                    onClick = onToggle,
                    modifier = Modifier.scale(buttonScale.value).padding(start = 10.dp, bottom = 10.dp)
                )
            }
        }
    }
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(40.dp)
            .fillMaxWidth(fraction = 0.55f)
            .clip(RoundedCornerShape(50))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF2196F3),
                        Color(0xFF673AB7)
                    )
                )
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun CenterError(
    message: String? = null,
    throwable: Throwable? = null,
    onRetry: (() -> Unit)? = null
) {
    val errorMsg = message ?: throwable?.localizedMessage ?: "Unknown error"

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Oops: $errorMsg")

        if (onRetry != null) {
            Spacer(Modifier.height(8.dp))
            Button(onClick = onRetry) { Text("Retry") }
        }
    }
}