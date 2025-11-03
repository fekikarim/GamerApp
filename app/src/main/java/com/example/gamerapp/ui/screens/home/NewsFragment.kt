package com.example.gamerapp.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamerapp.R
import com.example.gamerapp.ui.theme.Primary
import com.example.gamerapp.ui.theme.Secondary
import com.example.gamerapp.ui.theme.White
import kotlinx.coroutines.launch

data class NewsItem(
    val id: Int,
    val title: String,
    val description: String,
    val imageRes: Int,
    val featured: Boolean = false
)

@Composable
fun NewsFragment() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val newsList = remember {
        listOf(
            NewsItem(
                id = 1,
                title = "Top 10 Gaming News of the day",
                description = "Here's the latest news from the gaming and e-sports world.",
                imageRes = R.drawable.gt_news,
                featured = true
            ),
            NewsItem(
                id = 2,
                title = "Shadow of the Tomb Raider Definitive Edition",
                description = "Experience Lara Croft's defining moment as she becomes the Tomb Raider.",
                imageRes = R.drawable.tr_news
            ),
            NewsItem(
                id = 3,
                title = "God of War Ragnarok",
                description = "Kratos returns with new adventures in Norse mythology.",
                imageRes = R.drawable.gow_news
            ),
            NewsItem(
                id = 4,
                title = "GTA 6 Latest Updates",
                description = "Latest updates on the most anticipated game of the decade.",
                imageRes = R.drawable.gta6_news
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(newsList) { news ->
                NewsCard(
                    news = news,
                    onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("Coming soon")
                        }
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter),
            snackbar = { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = Secondary,
                    contentColor = White
                )
            }
        )
    }
}

@Composable
fun NewsCard(
    news: NewsItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (news.featured) 300.dp else 280.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // News Image
            Image(
                painter = painterResource(id = news.imageRes),
                contentDescription = news.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (news.featured) 180.dp else 160.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                contentScale = ContentScale.Crop
            )

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = news.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = news.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    maxLines = 2
                )

                if (news.featured) {
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = onClick,
                        colors = ButtonDefaults.textButtonColors(contentColor = Primary)
                    ) {
                        Text("Show More")
                    }
                }
            }
        }
    }
}