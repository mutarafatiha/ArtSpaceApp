package edu.mutiarafatiha.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    // State to track the current art piece index
    var currentArtIndex by remember { mutableStateOf(0) }

    // List of artwork data
    val artworks = listOf(
        ArtworkData(
            imageResId = R.drawable.muti,
            title = "HAMID ABDUL AZIZ",
            artist = "Fotografer A",
            year = "2022"
        ),
        ArtworkData(
            imageResId = R.drawable.unikom1,
            title = "GEDUNG UNIKOM 1",
            artist = "Fotografer B",
            year = "2023"
        ),
        ArtworkData(
            imageResId = R.drawable.unikom2,
            title = "GEDUNG UNIKOM 2",
            artist = "Fotografer C",
            year = "2024"
        )
    )

    // Function to navigate to the previous artwork
    fun navigateToPrevious() {
        if (currentArtIndex > 0) {
            currentArtIndex--
        } else {
            currentArtIndex = artworks.size - 1
        }
    }

    // Function to navigate to the next artwork
    fun navigateToNext() {
        if (currentArtIndex < artworks.size - 1) {
            currentArtIndex++
        } else {
            currentArtIndex = 0
        }
    }

    // Main content
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Art display area
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            // Artwork with shadow and border
            Box(
                modifier = Modifier
                    .shadow(8.dp)
                    .background(Color.White)
                    .border(2.dp, Color.LightGray)
                    .padding(24.dp)
            ) {
                Image(
                    painter = painterResource(id = artworks[currentArtIndex].imageResId),
                    contentDescription = artworks[currentArtIndex].title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(300.dp)
                )
            }
        }

        // Artwork information
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth()
                .background(Color(0xFFF5F5F5))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = artworks[currentArtIndex].title,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${artworks[currentArtIndex].artist} (${artworks[currentArtIndex].year})",
                fontSize = 16.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )
        }

        // Navigation buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Previous button
            Button(
                onClick = { navigateToPrevious() },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                Text(text = "Previous")
            }

            // Next button
            Button(
                onClick = { navigateToNext() },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
            ) {
                Text(text = "Next")
            }
        }
    }
}

// Data class to hold artwork information
data class ArtworkData(
    val imageResId: Int,
    val title: String,
    val artist: String,
    val year: String
)

@Preview(showBackground = true)
@Composable
fun PreviewArtSpaceApp() {
    MaterialTheme {
        ArtSpaceApp()
    }
}