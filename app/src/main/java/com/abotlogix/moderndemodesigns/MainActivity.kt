package com.abotlogix.moderndemodesigns

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.abotlogix.droidprep.screen.HotelBookingHomeScreen
import com.abotlogix.droidprep.screen.HotelDetailsScreen
import com.abotlogix.moderndemodesigns.hotelbookingscreens.OnboardingScreen
import com.abotlogix.moderndemodesigns.ui.theme.ModernDemoDesigns

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModernDemoDesigns {
                //change navigation as needed
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "onboarding"){
                    composable("onboarding"){
                        OnboardingScreen(onGetStarted = {
                            //navigate to next screen
                            navController.navigate("home")
                        })
                    }
                    composable("home"){
                        HotelBookingHomeScreen(onClick = {
                            //navigate to next screen
                            navController.navigate("details")
                        })
                    }
                    composable("details"){
                        HotelDetailsScreen(onBackPress ={
                            navController.navigate("onboarding")
                        })
                    }
                }

            }
        }
    }
}
@Composable
fun ShowToast() {
    val context = LocalContext.current // This gives you the context in composable
    Toast.makeText(context, "Back Pressed", Toast.LENGTH_LONG).show()
}
