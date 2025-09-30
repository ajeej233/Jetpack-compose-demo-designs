package com.abotlogix.droidprep.screen

import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.abotlogix.moderndemodesigns.ui.theme.PrimaryTeal
import com.abotlogix.moderndemodesigns.ui.theme.RatingGold
import com.abotlogix.moderndemodesigns.ui.theme.ScreenBackground
import com.abotlogix.moderndemodesigns.ui.theme.SecondaryGrayLight


@Composable
fun HotelDetailsScreen(onBackPress:()-> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize().padding(paddingValues)
                .background(ScreenBackground)
        ) {
            // Z=1: Background image (lowest)
            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .align(Alignment.TopCenter)
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80",
                    contentDescription = "Swiss Hotel exterior with pool area",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                )
            }

            // Z=2: Top overlay buttons (above image)
            TopActionButtons(onBackPress)

            // Z=3: Scrollable teal card content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // This spacer creates the overlap - image height minus card overlap
                Spacer(modifier = Modifier.height(280.dp)) // 340dp image - 60dp overlap = 280dp spacer

                // Teal info card that overlaps the image
                HotelInfoCard()

                // Spacer to push content above the fixed white bottom area
                Spacer(modifier = Modifier.height(40.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth() // Take up the full width of the parent
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween // Space between, keeping buttons fixed size
                ) {
                    // Bookmark button with fixed size
                    Card(
                        modifier = Modifier
                            .width(56.dp) // Fixed width for the Bookmark button
                            .height(44.dp), // Fixed height for the Bookmark button
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp),
                        border = CardDefaults.outlinedCardBorder(true)
                    ) {
                        IconButton(
                            onClick = { /* Handle bookmark */ },
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark",
                                modifier = Modifier.size(20.dp),
                                tint = PrimaryTeal
                            )
                        }
                    }

                    // Book now button with fixed size
                    Card(
                        modifier = Modifier
                            .width(240.dp) // Fixed width for the Book Now button
                            .height(56.dp), // Fixed height for the Book Now button
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = PrimaryTeal),
                        elevation = CardDefaults.cardElevation(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable { /* Handle booking */ },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Book now",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

            }

            // Z=4: Fixed white bottom area (highest - sits above everything)
//        WhiteBottomArea()
        }
    }
}

@Composable
private fun TopActionButtons(onBackPress: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Back button
        FloatingActionButton(
            onClick = { onBackPress()/* Handle back navigation */ },
            modifier = Modifier
                .width(50.dp)
                .height(35.dp)
                .padding(start = 16.dp),
            containerColor = Color.White,
            elevation = FloatingActionButtonDefaults.elevation(6.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier.size(25.dp),
                tint = PrimaryTeal
            )
        }

        // Menu button
        FloatingActionButton(
            onClick = { /* Handle menu action */ },
            modifier = Modifier
                .width(50.dp)
                .height(35.dp)
                .padding(end = 16.dp),
            containerColor = Color.White,
            elevation = FloatingActionButtonDefaults.elevation(6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.MoreHoriz,
                contentDescription = "Menu",
                modifier = Modifier.size(20.dp),
                tint = PrimaryTeal
            )
        }
    }
}

@Composable
private fun HotelInfoCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp),
        shape = RoundedCornerShape(50.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryTeal),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 30.dp)
        ) {
            // Hotel title row with floating action
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = "Swiss Hotel",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "21B Baker Street, London, England",
                        fontSize = 12.sp,
                        color = SecondaryGrayLight
                    )
                }

                // Floating circular action button
                FloatingActionButton(
                    onClick = { /* Handle share */ },
                    modifier = Modifier
                        .size(44.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = (-8).dp, y = 22.dp),
                    containerColor = Color.White,
                    elevation = FloatingActionButtonDefaults.elevation(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share",
                        modifier = Modifier.size(20.dp),
                        tint = PrimaryTeal
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            // Rating row
            RatingRow()

            Spacer(modifier = Modifier.height(12.dp))
            
            // Description
            DescriptionSection()

            Spacer(modifier = Modifier.height(12.dp))
            
            // Room thumbnails
            RoomThumbnails()

            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}

@Composable
private fun RatingRow() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(5) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = RatingGold
            )
        }

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = "4.8",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = "(2,431 reviews)",
            fontSize = 12.sp,
            color = SecondaryGrayLight
        )
    }
}

@Composable
private fun DescriptionSection() {
    Column {
        Text(
            text = "Description",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Experience luxury at its finest at Swiss Hotel. Our premium accommodations feature stunning city views, world-class amenities, and exceptional service. Enjoy our state-of-the-art fitness center, exquisite dining options, and relaxing spa facilities.",
            fontSize = 14.sp,
            color = SecondaryGrayLight,
            lineHeight = 20.sp,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = "Read more",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White,
            modifier = Modifier
                .clickable { /* Handle read more */ }
                .padding(top = 4.dp)
        )
    }
}

@Composable
private fun RoomThumbnails() {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState())
    ) {
        val roomUrls = listOf(
            "https://images.unsplash.com/photo-1611892440504-42a792e24d32?ixlib=rb-4.0.3&w=400",
            "https://images.unsplash.com/photo-1582719471384-894fbb16e074?ixlib=rb-4.0.3&w=400",
            "https://images.unsplash.com/photo-1566665797739-1674de7a421a?ixlib=rb-4.0.3&w=400"
        )
        
        roomUrls.forEachIndexed { index, url ->
            RoomThumbnail(url)
            if (index < roomUrls.size - 1) Spacer(modifier = Modifier.width(8.dp))
        }

        Spacer(modifier = Modifier.width(8.dp))
        MoreRoomsTile()
    }
}

@Composable
private fun RoomThumbnail(url: String) {
    Card(
        modifier = Modifier.size(64.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        AsyncImage(
            model = url,
            contentDescription = "Hotel room",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun MoreRoomsTile() {
    Card(
        modifier = Modifier.size(64.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "+5",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
private fun WhiteBottomArea() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
,        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Bookmark button
            Card(
                modifier = Modifier
                    .width(56.dp)
                    .height(44.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp),
                border = CardDefaults.outlinedCardBorder(true)
            ) {
                IconButton(
                    onClick = { /* Handle bookmark */ },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        modifier = Modifier.size(20.dp),
                        tint = PrimaryTeal
                    )
                }
            }

            // Book now button
            Card(
                modifier = Modifier
                    .width(220.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = PrimaryTeal),
                elevation = CardDefaults.cardElevation(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { /* Handle booking */ },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Book now",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.width(56.dp))
        }
    }
}