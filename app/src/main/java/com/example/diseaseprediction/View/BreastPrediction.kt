package com.example.diseaseprediction.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.diseaseprediction.ViewModel.BreastState
import com.example.diseaseprediction.ViewModel.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BreastPrediction(viewModel: MyViewModel, nav: NavController) {
    val prediction by viewModel.breastPredictionResult.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(prediction != null) {
        when (prediction) {
            is BreastState.Error -> {
                listState.animateScrollToItem(index = 9999)
            }

            else -> {}
        }
    }

    Scaffold(

        topBar = {
            //Heading of the app
            CenterAlignedTopAppBar(
                modifier = Modifier.clip(
                    shape = RoundedCornerShape(
                        bottomEnd = 20.dp,
                        bottomStart = 20.dp
                    )
                ),
                title = {
                    Text(
                        "Breast Prediction",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { viewModel.resetBreastData(); nav.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Go to home page"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        //Content of the app
        content = {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .padding(it)
                    .padding(top = 5.dp)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                verticalArrangement = Arrangement.spacedBy(30.dp)
            ) {
                //Collecting data
                //mean radius
                item {
                    // =========================
                    // Radius Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Radius",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean radius slider
                            Text(
                                "Mean radius",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.radius_mean,
                                { viewModel.updateRadiusMean(it) },
                                6f,
                                30f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst radius slider
                            Text(
                                "Worst radius",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.radius_worst,
                                { viewModel.updateRadiusWorst(it) },
                                7f,
                                36f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Radius error slider
                            Text(
                                "Error radius",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.radius_err,
                                { viewModel.updateRadiusErr(it) },
                                0.1f,
                                2.5f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Texture Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Texture",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean texture slider
                            Text(
                                "Mean texture",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.texture_mean,
                                { viewModel.updateTextureMean(it) },
                                9f,
                                40f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst texture slider
                            Text(
                                "Worst texture",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.texture_worst,
                                { viewModel.updateTextureWorst(it) },
                                12f,
                                50f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Texture error slider
                            Text(
                                "Error texture",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.texture_err,
                                { viewModel.updateTextureErr(it) },
                                0.4f,
                                4.5f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Perimeter Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Perimeter",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean perimeter slider
                            Text(
                                "Mean perimeter",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.perimeter_mean,
                                { viewModel.updatePerimeterMean(it) },
                                40f,
                                190f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst perimeter slider
                            Text(
                                "Worst perimeter",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.perimeter_worst,
                                { viewModel.updatePerimeterWorst(it) },
                                50f,
                                250f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Perimeter error slider
                            Text(
                                "Error perimeter",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.perimeter_err,
                                { viewModel.updatePerimeterErr(it) },
                                0.7f,
                                22f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Area Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Area",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean area slider
                            Text(
                                "Mean area",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.area_mean,
                                { viewModel.updateAreaMean(it) },
                                140f,
                                2500f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst area slider
                            Text(
                                "Worst area",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.area_worst,
                                { viewModel.updateAreaWorst(it) },
                                200f,
                                4300f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Area error slider
                            Text(
                                "Error area",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.area_err,
                                { viewModel.updateAreaErr(it) },
                                6f,
                                550f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Smoothness Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Smoothness",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean smoothness slider
                            Text(
                                "Mean smoothness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.smoothness_mean,
                                { viewModel.updateSmoothnessMean(it) },
                                0.05f,
                                0.17f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst smoothness slider
                            Text(
                                "Worst smoothness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.smoothness_worst,
                                { viewModel.updateSmoothnessWorst(it) },
                                0.07f,
                                0.23f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Smoothness error slider
                            Text(
                                "Error smoothness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.smoothness_err,
                                { viewModel.updateSmoothnessErr(it) },
                                0.002f,
                                0.03f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Compactness Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Compactness",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean compactness slider
                            Text(
                                "Mean compactness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.compactness_mean,
                                { viewModel.updateCompactnessMean(it) },
                                0.02f,
                                0.35f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst compactness slider
                            Text(
                                "Worst compactness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.compactness_worst,
                                { viewModel.updateCompactnessWorst(it) },
                                0.03f,
                                1.05f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Compactness error slider
                            Text(
                                "Error compactness",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.compactness_err,
                                { viewModel.updateCompactnessErr(it) },
                                0.002f,
                                0.14f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Concavity Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Concavity",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean concavity slider
                            Text(
                                "Mean concavity",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concavity_mean,
                                { viewModel.updateConcavityMean(it) },
                                0f,
                                0.43f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst concavity slider
                            Text(
                                "Worst concavity",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concavity_worst,
                                { viewModel.updateConcavityWorst(it) },
                                0f,
                                1.25f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Concavity error slider
                            Text(
                                "Error concavity",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concavity_err,
                                { viewModel.updateConcavityErr(it) },
                                0f,
                                0.40f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Concave Points Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Concave Points",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean concave points slider
                            Text(
                                "Mean concave points",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concave_points_mean,
                                { viewModel.updateConcavePointsMean(it) },
                                0f,
                                0.20f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst concave points slider
                            Text(
                                "Worst concave points",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concave_points_worst,
                                { viewModel.updateConcavePointsWorst(it) },
                                0f,
                                0.30f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Concave points error slider
                            Text(
                                "Error concave points",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.concave_points_err,
                                { viewModel.updateConcavePointsErr(it) },
                                0f,
                                0.05f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Symmetry Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Symmetry",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean symmetry slider
                            Text(
                                "Mean symmetry",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.symmetry_mean,
                                { viewModel.updateSymmetryMean(it) },
                                0.10f,
                                0.30f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst symmetry slider
                            Text(
                                "Worst symmetry",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.symmetry_worst,
                                { viewModel.updateSymmetryWorst(it) },
                                0.15f,
                                0.65f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Symmetry error slider
                            Text(
                                "Error symmetry",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.symmetry_err,
                                { viewModel.updateSymmetryErr(it) },
                                0.007f,
                                0.08f
                            )
                        }
                    }
                }
                item {
                    // =========================
                    // Fractal Dimension Features Card
                    // =========================
                    Card(
                        modifier = Modifier.padding(horizontal = 10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // Card title
                            Text(
                                "Fractal Dimension",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleLarge
                            )

                            // Mean fractal dimension slider
                            Text(
                                "Mean fractal dimension",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.fractal_dimension_mean,
                                { viewModel.updateFractalDimensionMean(it) },
                                0.05f,
                                0.10f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Worst fractal dimension slider
                            Text(
                                "Worst fractal dimension",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.fractal_dimension_worst,
                                { viewModel.updateFractalDimensionWorst(it) },
                                0.06f,
                                0.21f
                            )

                            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))

                            // Fractal dimension error slider
                            Text(
                                "Error fractal dimension",
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            MakeSliders(
                                viewModel.fractal_dimension_err,
                                { viewModel.updateFractalDimensionErr(it) },
                                0.0005f,
                                0.03f
                            )
                        }
                    }
                }

                //All Sliders end
//                ----------------------------------------------------------------------------------------------------------------------

//                    Prediction button
                item {
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp),
                        onClick = { viewModel.openAlertDialog(); viewModel.UploadBreastPredictionData() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        enabled = prediction != BreastState.Loading
                    ) {
                        if (prediction is BreastState.Loading) {
                            CircularProgressIndicator()
                        } else {
                            Text(
                                "Predict",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    //UI ends
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
                    //Result shown in Alert Dialog
                    //Prediction Result
                    when (val check = prediction) {
                        //If data came successfully
                        is BreastState.BreastResult -> {
                            //When predict button pressed, unlocked the AlertDialog and Result came in and alert dialog shown
                            if (viewModel.breastAlertDialog) {
                                AlertDialog(
                                    onDismissRequest = { viewModel.breastAlertDialog },
                                    title = {
                                        Text(
                                            "Result",
                                            style = MaterialTheme.typography.displaySmall
                                        )
                                    },
                                    text = {
                                        Column() {
                                            Text(
                                                "Result: ${check.breastResult.result}",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                "Status: ${check.breastResult.prediction}",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                "Chances: ${check.breastResult.chances}%",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                    },
                                    confirmButton = {
                                        TextButton(onClick = { viewModel.openAlertDialog() }) {
                                            Text("Ok")
                                        }
                                    },
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    titleContentColor = MaterialTheme.colorScheme.secondary,
                                )
                            }
                        }

                        is BreastState.Error -> {
                            Text(check.error, color = MaterialTheme.colorScheme.error)
                        }

                        else -> {}
                    }
                }   //item ends
            }   //LazyColumn ends
        }   //content ends
    )
}

@Composable
fun MakeSliders(
    value: Float,
    onValueChange: (Float) -> Unit,
    startRange: Float,
    endRange: Float,
) {
    Slider(
        modifier = Modifier.padding(horizontal = 10.dp),
        value = value,
        onValueChange = { onValueChange(it) },
        valueRange = startRange..endRange
    )
    Text(String.format("%.2f", value))
}