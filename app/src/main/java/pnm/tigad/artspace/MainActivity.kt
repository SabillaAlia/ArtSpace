package pnm.tigad.artspace

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pnm.tigad.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {

                ArtSpaceApp()
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ArtSpaceApp() {
    var currentArtIndex by remember { mutableStateOf(0) }

    val artList = listOf(
        ArtPiece(R.drawable.art_1, "Angsa anggun berlayar di sungai senja penuh pesona indah.", "Sabilla Alia", "2021"),
        ArtPiece(R.drawable.art_2, "Mentari senja perlahan tenggelam di ufuk laut, memancarkan cahaya keemasan tenang.", "Sabilla Alia", "2023"),
        ArtPiece(R.drawable.art_3, "Rusa-rusa berdiri anggun di tepi danau saat mentari terbenam indah.", "Sabilla Alia", "2022"),
        ArtPiece(R.drawable.art_4, "Cahaya mercusuar memancar hangat di tepi laut, menyapa senja berwarna emas nan tenang.", "Sabilla Alia", "2022"),
        ArtPiece(R.drawable.art_5, "Kupu-kupu menutupi mata seorang wanita, melambangkan kebebasan dan keindahan dalam imajinasi.", "Sabilla Alia", "2023")
    )

    val currentArt = artList[currentArtIndex]
    val configuration = LocalConfiguration.current

    // Ambil warna dari tema agar konsisten:
    val primaryColor = MaterialTheme.colorScheme.primary
    val primaryTextColor = Color.White
    val backgroundSamar = primaryColor.copy(alpha = 0.07f) // maroon samar di belakang kartu gambar

    // Layout utama: gunakan Box dengan background samar
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundSamar)
            .padding(16.dp)
    ) {
        if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp)
                ) {
                    AnimatedContent(
                        targetState = currentArt.imageRes,
                        transitionSpec = {
                            slideInHorizontally(initialOffsetX = { -300 }) + fadeIn(animationSpec = tween(600)) togetherWith
                                    slideOutHorizontally(targetOffsetX = { 300 }) + fadeOut(animationSpec = tween(600))
                        },
                        label = "art transition"
                    ) { image ->
                        Image(
                            painter = painterResource(id = image),
                            contentDescription = currentArt.title,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        )
                    }
                }

                // Kolom deskripsi & tombol
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    AnimatedContent(
                        targetState = currentArt,
                        transitionSpec = {
                            fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                        },
                        label = "description transition"
                    ) { art ->
                        // Card deskripsi: gunakan primaryColor
                        Card(
                            colors = CardDefaults.cardColors(containerColor = primaryColor),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = art.title,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    color = primaryTextColor
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "${art.artist}, ${art.year}",
                                    fontSize = 14.sp,
                                    color = primaryTextColor.copy(alpha = 0.9f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(
                            onClick = {
                                currentArtIndex =
                                    if (currentArtIndex == 0) artList.size - 1 else currentArtIndex - 1
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = primaryColor,
                                contentColor = primaryTextColor
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = "Previous")
                        }

                        Button(
                            onClick = {
                                currentArtIndex =
                                    if (currentArtIndex == artList.size - 1) 0 else currentArtIndex + 1
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = primaryColor,
                                contentColor = primaryTextColor
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = "Next")
                        }
                    }
                }
            }
        } else {
            // MODE PORTRAIT
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(8.dp)
                ) {
                    AnimatedContent(
                        targetState = currentArt.imageRes,
                        transitionSpec = {
                            slideInHorizontally(initialOffsetX = { 300 }) + fadeIn(animationSpec = tween(600)) togetherWith
                                    slideOutHorizontally(targetOffsetX = { -300 }) + fadeOut(animationSpec = tween(600))
                        },
                        label = "image transition"
                    ) { image ->
                        Image(
                            painter = painterResource(id = image),
                            contentDescription = currentArt.title,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                AnimatedContent(
                    targetState = currentArt,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(400)) togetherWith fadeOut(animationSpec = tween(400))
                    },
                    label = "desc transition"
                ) { art ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = primaryColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = art.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                color = primaryTextColor
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "${art.artist}, ${art.year}",
                                fontSize = 14.sp,
                                color = primaryTextColor.copy(alpha = 0.9f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            currentArtIndex =
                                if (currentArtIndex == 0) artList.size - 1 else currentArtIndex - 1
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primaryColor,
                            contentColor = primaryTextColor
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Previous")
                    }

                    Button(
                        onClick = {
                            currentArtIndex =
                                if (currentArtIndex == artList.size - 1) 0 else currentArtIndex + 1
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primaryColor,
                            contentColor = primaryTextColor
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Next")
                    }
                }
            }
        }
    }
}

data class ArtPiece(
    val imageRes: Int,
    val title: String,
    val artist: String,
    val year: String
)
