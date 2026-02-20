package com.example.diseaseprediction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.diseaseprediction.Repository.NetworkRepository
import com.example.diseaseprediction.View.BreastPrediction
import com.example.diseaseprediction.View.BrainTumorPrediction
import com.example.diseaseprediction.View.DiabetesPrediction
import com.example.diseaseprediction.View.HeartDiseasePrediction
import com.example.diseaseprediction.View.HomePage
import com.example.diseaseprediction.ViewModel.MyViewModel
import com.example.diseaseprediction.ui.theme.DiseasePredictionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val networkRepo = NetworkRepository()

        val viewModel: MyViewModel by viewModels { ViewModelCopyFactory(networkRepo) }
        setContent {
            DiseasePredictionTheme(darkTheme = viewModel.mode) {
                    Greeting(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun Greeting(viewModel: MyViewModel) {
    val nav = rememberNavController()

    NavHost(navController = nav,startDestination = "homepage"){
        composable(route = "homepage"){
            HomePage(viewModel, nav)
        }

        composable(route = "BreastPrediction") {
            BreastPrediction(viewModel, nav)
        }

        composable(route = "BrainTumorPrediction") {
            BrainTumorPrediction(viewModel, nav)
        }

        composable(route = "HeartDiseasePrediction") {
            HeartDiseasePrediction(viewModel, nav)
        }

        composable(route = "DiabetesPrediction"){
            DiabetesPrediction(viewModel, nav)
        }
    }
}

class ViewModelCopyFactory(private val networkRepo: NetworkRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MyViewModel(networkRepo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}