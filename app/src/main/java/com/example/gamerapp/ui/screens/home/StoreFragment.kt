package com.example.gamerapp.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

data class StoreItem(
    val id: Int,
    val title: String,
    val platform: String,
    val price: String,
    val imageRes: Int
)

@Composable
fun StoreFragment() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val storeItems = remember {
        listOf(
            StoreItem(
                id = 1,
                title = "Red Dead Redemption 2",
                platform = "PS4 Games",
                price = "70.0 $",
                imageRes = R.drawable.reddead
            ),
            StoreItem(
                id = 2,
                title = "Grand Theft Auto V",
                platform = "PS4 Games",
                price = "30.0 $",
                imageRes = R.drawable.gtav
            ),
            StoreItem(
                id = 3,
                title = "Tomb Raider",
                platform = "PS4 Games",
                price = "90.0 $",
                imageRes = R.drawable.tr_news
            ),
            StoreItem(
                id = 4,
                title = "God of War",
                platform = "PS4 Games",
                price = "65.0 $",
                imageRes = R.drawable.gow
            ),
            StoreItem(
                id = 5,
                title = "Call of Duty",
                platform = "PS4 Games",
                price = "55.0 $",
                imageRes = R.drawable.cod
            ),
            StoreItem(
                id = 6,
                title = "FC 26",
                platform = "PS4 Games",
                price = "60.0 $",
                imageRes = R.drawable.fc26
            ),
            StoreItem(
                id = 7,
                title = "Fortnite",
                platform = "PS4 Games",
                price = "Free",
                imageRes = R.drawable.fortnite
            ),
            StoreItem(
                id = 8,
                title = "Forza Horizon",
                platform = "Xbox Games",
                price = "70.0 $",
                imageRes = R.drawable.forza
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(storeItems) { item ->
                GameStoreItemCard(
                    item = item,
                    onItemClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("Coming soon")
                        }
                    },
                    onFavoriteClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("Coming soon")
                        }
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Floating Action Button
        FloatingActionButton(
            onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("Coming soon")
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = Primary,
            contentColor = White
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add"
            )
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
fun GameStoreItemCard(
    item: StoreItem,
    onItemClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onItemClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Game Image
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Game Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Primary,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.platform,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.price,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Favorite Icon
            IconButton(
                onClick = {
                    isFavorite = !isFavorite
                    onFavoriteClick()
                }
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = Primary
                )
            }
        }
    }
}