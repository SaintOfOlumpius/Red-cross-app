package com.example.redcrossfoundation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.redcrossfoundation.ui.screens.DonationScreen
import com.example.redcrossfoundation.ui.screens.DonorsPage
import com.example.redcrossfoundation.ui.screens.HomeScreen
import com.example.redcrossfoundation.ui.screens.LoginScreen
import com.example.redcrossfoundation.ui.screens.SignUpScreen
import com.example.redcrossfoundation.ui.theme.RedCrossFoundationTheme
import com.example.redcrossfoundation.ui.viewmodel.CampaignViewModel
import com.example.redcrossfoundation.ui.viewmodel.CampaignViewModelFactory
import com.example.redcrossfoundation.ui.viewmodel.UserViewModel
import com.example.redcrossfoundation.ui.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RedCrossFoundationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val application = application as RedCrossApplication
                    val repository = application.repository
                    
                    val campaignViewModel: CampaignViewModel = viewModel(
                        factory = CampaignViewModelFactory(repository)
                    )
                    val userViewModel: UserViewModel = viewModel(
                        factory = UserViewModelFactory(repository)
                    )
                    
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "login") {
                        composable("login") { LoginScreen(navController) }
                        composable("signup") { SignUpScreen(navController) }
                        composable("home") { 
                            HomeScreen(
                                navController = navController,
                                campaignViewModel = campaignViewModel,
                                userViewModel = userViewModel
                            )
                        }
                        composable("donors/{campaignId}") { backStackEntry ->
                            val campaignId = backStackEntry.arguments?.getString("campaignId")?.toLongOrNull() ?: 1L
                            DonorsPage(
                                navController = navController,
                                campaignId = campaignId,
                                campaignViewModel = campaignViewModel
                            )
                        }
                        
                        composable("donate/{campaignId}") { backStackEntry ->
                            val campaignId = backStackEntry.arguments?.getString("campaignId")?.toLongOrNull() ?: 1L
                            DonationScreen(
                                navController = navController,
                                campaignId = campaignId,
                                campaignViewModel = campaignViewModel,
                                userViewModel = userViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}

