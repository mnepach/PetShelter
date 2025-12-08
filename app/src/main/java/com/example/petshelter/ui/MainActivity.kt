package com.example.petshelter.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.petshelter.data.Pet
import com.example.petshelter.ui.theme.PetShelterTheme
import com.example.petshelter.viewmodel.PetViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PetShelterTheme {
                PetShelterApp()
            }
        }
    }
}

@Composable
fun PetShelterApp() {
    val navController = rememberNavController()
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF2196F3).copy(alpha = 0.95f),
                contentColor = Color.White
            ) {
                NavigationBarItem(
                    icon = { Text("🐾", fontSize = 24.sp) },
                    label = { Text("Питомцы", fontSize = 12.sp) },
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.6f),
                        unselectedTextColor = Color.White.copy(alpha = 0.6f),
                        indicatorColor = Color(0xFF4CAF50)
                    )
                )
                NavigationBarItem(
                    icon = { Text("🏠", fontSize = 24.sp) },
                    label = { Text("О приюте", fontSize = 12.sp) },
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate("about") {
                            popUpTo("home")
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.6f),
                        unselectedTextColor = Color.White.copy(alpha = 0.6f),
                        indicatorColor = Color(0xFF4CAF50)
                    )
                )
                NavigationBarItem(
                    icon = { Text("❓", fontSize = 24.sp) },
                    label = { Text("Q&A", fontSize = 12.sp) },
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate("faq") {
                            popUpTo("home")
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.6f),
                        unselectedTextColor = Color.White.copy(alpha = 0.6f),
                        indicatorColor = Color(0xFF4CAF50)
                    )
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") {
                selectedTab = 0
                HomeScreen(navController = navController)
            }
            composable(
                route = "pet/{petId}",
                arguments = listOf(navArgument("petId") { type = NavType.IntType })
            ) { backStackEntry ->
                val petId = backStackEntry.arguments?.getInt("petId") ?: 0
                PetDetailScreen(
                    petId = petId,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("about") {
                selectedTab = 1
                AboutScreen()
            }
            composable("faq") {
                selectedTab = 2
                FAQScreen()
            }
        }
    }
}
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: PetViewModel = hiltViewModel()
) {
    val pets by viewModel.pets.collectAsState()
    val adoptionRequests by viewModel.adoptionRequests.collectAsState()

    val reservedPetIds = adoptionRequests.map { it.petId }.toSet()
    val availablePets = pets.filter { it.id !in reservedPetIds }
    val reservedPets = pets.filter { it.id in reservedPetIds }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),
                        Color(0xFFF1F8E9)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "🐾 Приют для животных",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2),
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Text(
                text = "Доступные питомцы",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF388E3C),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            availablePets.chunked(2).forEach { rowPets ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowPets.forEach { pet ->
                        PetCard(
                            pet = pet,
                            isReserved = false,
                            onClick = { navController.navigate("pet/${pet.id}") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowPets.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (reservedPets.isNotEmpty()) {
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "⏳ В ожидании звонка",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFFFFA726),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                reservedPets.chunked(2).forEach { rowPets ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowPets.forEach { pet ->
                            PetCard(
                                pet = pet,
                                isReserved = true,
                                onClick = { navController.navigate("pet/${pet.id}") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowPets.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun PetCard(
    pet: Pet,
    isReserved: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(240.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isReserved) Color(0xFFFFF9C4) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                Image(
                    painter = painterResource(id = pet.imageRes),
                    contentDescription = pet.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                if (isReserved) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .background(
                                Color(0xFFFFA726),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Забронирован",
                            fontSize = 10.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = pet.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1976D2)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${pet.age} ${getAgeWord(pet.age)}",
                    fontSize = 14.sp,
                    color = Color(0xFF66BB6A)
                )

                Text(
                    text = pet.breed,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

fun getAgeWord(age: Int): String {
    return when {
        age % 10 == 1 && age % 100 != 11 -> "год"
        age % 10 in 2..4 && age % 100 !in 12..14 -> "года"
        else -> "лет"
    }
}

@Composable
fun PetDetailScreen(
    petId: Int,
    onBack: () -> Unit,
    viewModel: PetViewModel = hiltViewModel()
) {
    val scope = rememberCoroutineScope()

    LaunchedEffect(petId) {
        viewModel.selectPet(petId)
    }

    val pet by viewModel.selectedPet.collectAsState()
    var showAdoptionDialog by remember { mutableStateOf(false) }
    var isReserved by remember { mutableStateOf(false) }

    LaunchedEffect(petId) {
        isReserved = viewModel.isPetReserved(petId)
    }

    pet?.let { currentPet ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFF1F8E9)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                ) {
                    Image(
                        painter = painterResource(id = currentPet.imageRes),
                        contentDescription = currentPet.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .padding(16.dp)
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.9f))
                    ) {
                        Text("←", fontSize = 24.sp, color = Color(0xFF1976D2))
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = currentPet.name,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1976D2)
                            )

                            Text(
                                text = "${currentPet.type} • ${currentPet.age} ${getAgeWord(currentPet.age)}",
                                fontSize = 16.sp,
                                color = Color(0xFF66BB6A),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        if (isReserved) {
                            Box(
                                modifier = Modifier
                                    .background(
                                        Color(0xFFFFA726),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = "⏳ Забронирован",
                                    fontSize = 14.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = currentPet.breed,
                        fontSize = 18.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "История",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF388E3C)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            text = currentPet.story,
                            fontSize = 16.sp,
                            color = Color.DarkGray,
                            lineHeight = 24.sp,
                            modifier = Modifier.padding(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            if (!isReserved) {
                                showAdoptionDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isReserved) Color.Gray else Color(0xFFFF5252),
                            disabledContainerColor = Color.Gray
                        ),
                        shape = RoundedCornerShape(16.dp),
                        enabled = !isReserved
                    ) {
                        Text(
                            text = if (isReserved) "Уже забронирован" else "❤️ Забрать питомца",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }

        if (showAdoptionDialog) {
            AdoptionDialog(
                petName = currentPet.name,
                onDismiss = { showAdoptionDialog = false },
                onSubmit = { userName, userPhone ->
                    scope.launch {
                        viewModel.submitAdoptionRequest(
                            petId = currentPet.id,
                            petName = currentPet.name,
                            userName = userName,
                            userPhone = userPhone
                        )
                        isReserved = true
                        showAdoptionDialog = false
                    }
                }
            )
        }
    }
}

@Composable
fun AdoptionDialog(
    petName: String,
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> Unit
) {
    var userName by remember { mutableStateOf("") }
    var userPhone by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Забрать $petName",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2)
            )
        },
        text = {
            Column {
                Text(
                    text = "Мы свяжемся с вами!",
                    fontSize = 16.sp,
                    color = Color(0xFF66BB6A),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                OutlinedTextField(
                    value = userName,
                    onValueChange = { userName = it },
                    label = { Text("Ваше имя") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = userPhone,
                    onValueChange = { userPhone = it },
                    label = { Text("Телефон") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (userName.isNotBlank() && userPhone.isNotBlank()) {
                        onSubmit(userName, userPhone)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50)
                ),
                enabled = userName.isNotBlank() && userPhone.isNotBlank()
            ) {
                Text("Отправить", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена", color = Color.Gray)
            }
        }
    )
}