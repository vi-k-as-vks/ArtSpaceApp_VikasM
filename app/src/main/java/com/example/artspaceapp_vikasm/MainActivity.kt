package com.example.artspaceapp_vikasm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Artwork(
    val imageRes: Int,
    val character: String,
    val anime: String,
    val artist: String,
    val year: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceApp()
        }
    }
}

@Composable
fun ArtSpaceApp() {

    val artworks = listOf(
        Artwork(R.drawable.luffy1, "Monkey D. Luffy", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.zoro2, "Roronoa Zoro", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.nami3, "Nami", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.usopp4, "Usopp", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.sanji5, "Sanji", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.chopper6, "Tony Tony Chopper", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.robin7, "Nico Robin", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.franky8, "Franky", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.brook9, "Brook", "One Piece", "Eiichiro Oda", "1999"),
        Artwork(R.drawable.jinbei10, "Jinbei", "One Piece", "Eiichiro Oda", "1999")
    )

    var currentIndex by remember { mutableIntStateOf(0) }
    var favourites by remember { mutableStateOf(listOf<Int>()) }
    var currentScreen by remember { mutableStateOf("ART") }
    var selectedArtworkIndex by remember { mutableStateOf<Int?>(null) }

    when (currentScreen) {

        "ART" -> ArtScreen(
            artwork = artworks[currentIndex],
            isFav = favourites.contains(currentIndex),
            onNext = {
                currentIndex =
                    if (currentIndex == artworks.lastIndex) 0
                    else currentIndex + 1
            },
            onPrevious = {
                currentIndex =
                    if (currentIndex == 0) artworks.lastIndex
                    else currentIndex - 1
            },
            onToggleFav = {
                favourites =
                    if (favourites.contains(currentIndex))
                        favourites - currentIndex
                    else
                        favourites + currentIndex
            },
            onOpenFav = { currentScreen = "FAV" }
        )

        "FAV" -> FavouriteScreen(
            artworks = artworks,
            favourites = favourites,
            onBack = { currentScreen = "ART" },
            onItemClick = { index ->
                selectedArtworkIndex = index
                currentScreen = "DETAIL"
            }
        )

        "DETAIL" -> {
            selectedArtworkIndex?.let {
                ArtScreen(
                    artwork = artworks[it],
                    isFav = favourites.contains(it),
                    onNext = {},
                    onPrevious = {},
                    onToggleFav = {},
                    onOpenFav = { currentScreen = "FAV" },
                    showNavigation = false,
                    onBack = { currentScreen = "FAV" }
                )
            }
        }
    }
}

@Composable
fun ArtScreen(
    artwork: Artwork,
    isFav: Boolean,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onToggleFav: () -> Unit,
    onOpenFav: () -> Unit,
    showNavigation: Boolean = true,
    onBack: (() -> Unit)? = null
) {

    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }

            Text(
                "Art Space",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            TextButton(onClick = onOpenFav) {
                Text("Favourites")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(artwork.imageRes),
            contentDescription = artwork.character,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .align(Alignment.CenterHorizontally)
                .heightIn(max = screenHeight * 0.6f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            artwork.character,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            artwork.anime,
            fontSize = 18.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "${artwork.artist} (${artwork.year})",
                modifier = Modifier.weight(1f)
            )

            IconButton(onClick = onToggleFav) {
                Icon(
                    imageVector =
                        if (isFav) Icons.Filled.Favorite
                        else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favourite",
                    tint = if (isFav) Color.Red else Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        if (showNavigation) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(onClick = onPrevious) { Text("Previous") }
                Button(onClick = onNext) { Text("Next") }
            }
        }
    }
}

@Composable
fun FavouriteScreen(
    artworks: List<Artwork>,
    favourites: List<Int>,
    onBack: () -> Unit,
    onItemClick: (Int) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                "Favourites",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (favourites.isEmpty()) {
            Text("No favourites added yet.")
        } else {
            LazyColumn {
                items(favourites) { index ->
                    val artwork = artworks[index]

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onItemClick(index) }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(artwork.imageRes),
                            contentDescription = artwork.character,
                            modifier = Modifier.size(80.dp),
                            contentScale = ContentScale.Fit
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(artwork.character, fontWeight = FontWeight.Bold)
                            Text(artwork.anime)
                        }
                    }

                    HorizontalDivider()
                }
            }
        }
    }
}