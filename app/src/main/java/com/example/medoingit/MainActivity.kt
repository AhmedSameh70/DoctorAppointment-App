package com.example.medoingit

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medoingit.model.DoctorModel
import com.example.medoingit.ui.DetailScreen
import com.example.medoingit.ui.MainScreen
import com.example.medoingit.ui.SplashScreen
import com.example.medoingit.ui.theme.MeDoingItTheme
import com.example.medoingit.viewmodel.MainViewmodel
import com.google.gson.Gson

class MainActivity : ComponentActivity() {
    private val viewModel= MainViewmodel()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "splash") {
                composable("splash") {
                    SplashScreen {
                        navController.navigate("main") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                }

                composable("main") {
                    MainScreen(
                        viewmodel = viewModel,
                        onDoctorClick = {doctor ->
                            val doctorJson = Uri.encode(Gson().toJson(doctor))
                            navController.navigate("detail/$doctorJson")
                        }
                    )
                }

                composable("detail/{doctorJson}") { backStackEntry ->
                    val doctorJson = backStackEntry.arguments?.getString("doctorJson")
                    val doctor = Gson().fromJson(Uri.decode(doctorJson), DoctorModel::class.java)
                    DetailScreen(
                        item = doctor,
                        onBackClick = {navController.popBackStack()}
                    )
                }
            }
        }

    }
}

