package com.example.diseaseprediction.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.diseaseprediction.ViewModel.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomePage(viewModel: MyViewModel, nav: NavController) {
    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(
                modifier = Modifier.clip(
                    RoundedCornerShape(
                        bottomEnd = 25.dp,
                        bottomStart = 25.dp
                    )
                ),
                title = {
                    Text(
                        "DISEASE PREDICTION",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.changeMode() }) {
                        val mode =
                            if (viewModel.mode) Icons.Default.LightMode else Icons.Default.DarkMode

                        Icon(imageVector = mode, contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        content = {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LazyColumn() {
                    item {
                        Card(
                            text = "Breast Prediction",
                            click = { viewModel.clearBreastResult(); nav.navigate(route = "BreastPrediction") })

                        Card(text = "Brain Tumor", click = { nav.navigate(route = "BrainTumorPrediction") })
//
                        Card(
                            text = "Heart Disease",
                            click = { viewModel.clearHeartResult(); nav.navigate("HeartDiseasePrediction") })
//
                        Card(
                            text = "Diabetes",
                            click = { viewModel.clearDiabetesResult(); nav.navigate(route = "DiabetesPrediction") })
                    }
                }
            }
        }
    )
}

@Composable
fun Card(text: String, click: () -> Unit) {
    ElevatedCard(
        onClick = { click() },
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(horizontal = 10.dp)
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            contentColor = MaterialTheme.colorScheme.onPrimary,
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF00796B)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text, style = MaterialTheme.typography.titleLarge)
        }
    }
}