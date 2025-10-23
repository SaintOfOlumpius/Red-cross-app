package com.example.redcrossfoundation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val coralColor = Color(0xFFFF8A80)
    val lightGray = Color(0xFFF5F5F5)
    val categories = listOf("All", "Drives", "Volunteers", "Donors")
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Top Bar with Profile
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Small circular profile image
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(lightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = coralColor,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Good Day",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "John Doe",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Total Contributions Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = coralColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Total Contributions",
                    fontSize = 16.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "R1,250.00",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search...", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon",
                    tint = Color.Gray
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = lightGray,
                unfocusedBorderColor = lightGray,
                focusedContainerColor = lightGray,
                unfocusedContainerColor = lightGray
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Category Buttons
        Text(
            text = "Categories",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = {
                        Text(
                            text = category,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    },
                    shape = CircleShape,
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = coralColor,
                        selectedLabelColor = Color.White,
                        containerColor = lightGray,
                        labelColor = Color.Black
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Top Drives Section
        Text(
            text = "Top Drives",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Horizontal Scrollable Drive Cards with Arrows
        TopDrivesCarousel(
            navController = navController,
            coralColor = coralColor
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

// Data class for Drive items
data class DriveItem(
    val title: String,
    val subtitle: String,
    val raised: String,
    val goal: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopDrivesCarousel(
    navController: NavController,
    coralColor: Color
) {
    val drives = remember {
        listOf(
            DriveItem(
                title = "Alex Home Relief",
                subtitle = "Relief Network",
                raised = "R45,000",
                goal = "R70,000"
            ),
            DriveItem(
                title = "Community Food Bank",
                subtitle = "Hunger Relief",
                raised = "R30,000",
                goal = "R50,000"
            ),
            DriveItem(
                title = "Medical Equipment Drive",
                subtitle = "Healthcare Support",
                raised = "R60,000",
                goal = "R100,000"
            ),
            DriveItem(
                title = "Education Support Program",
                subtitle = "Youth Development",
                raised = "R25,000",
                goal = "R40,000"
            ),
            DriveItem(
                title = "Clean Water Initiative",
                subtitle = "Community Health",
                raised = "R55,000",
                goal = "R80,000"
            )
        )
    }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Check if we can scroll left or right
    val canScrollLeft by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 0
        }
    }

    val canScrollRight by remember {
        derivedStateOf {
            listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index != drives.lastIndex
        }
    }

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        // LazyRow for horizontal scrolling
        LazyRow(
            state = listState,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 48.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(drives.size) { index ->
                DriveCard(
                    drive = drives[index],
                    coralColor = coralColor,
                    onClick = { navController.navigate("donors") }
                )
            }
        }

        // Left Arrow Button
        if (canScrollLeft) {
            IconButton(
                onClick = {
                    coroutineScope.launch {
                        val targetIndex = (listState.firstVisibleItemIndex - 1).coerceAtLeast(0)
                        listState.animateScrollToItem(targetIndex)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.9f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Previous",
                    tint = coralColor
                )
            }
        }

        // Right Arrow Button
        if (canScrollRight) {
            IconButton(
                onClick = {
                    coroutineScope.launch {
                        val targetIndex = (listState.firstVisibleItemIndex + 1).coerceAtMost(drives.lastIndex)
                        listState.animateScrollToItem(targetIndex)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.9f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = "Next",
                    tint = coralColor
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriveCard(
    drive: DriveItem,
    coralColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(150.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = drive.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = drive.subtitle,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Column {
                Text(
                    text = "${drive.raised} raised of ${drive.goal} goal",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = {
                        // Calculate progress percentage
                        val raisedValue = drive.raised.replace("R", "").replace(",", "").toFloatOrNull() ?: 0f
                        val goalValue = drive.goal.replace("R", "").replace(",", "").toFloatOrNull() ?: 1f
                        (raisedValue / goalValue).coerceIn(0f, 1f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = coralColor,
                    trackColor = Color(0xFFF5F5F5),
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                )
            }
        }
    }
}

