package com.example.diseaseprediction.View

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.diseaseprediction.ViewModel.BrainState
import com.example.diseaseprediction.ViewModel.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrainTumorPrediction(viewModel: MyViewModel, nav: NavController) {

    val selectedImageUri = viewModel.selectedImageUri
    val context = LocalContext.current
    val brainResult by viewModel.brainResult.collectAsStateWithLifecycle()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        viewModel.setImage(uri)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                modifier = Modifier.clip(
                    shape = RoundedCornerShape(
                        bottomEnd = 20.dp,
                        bottomStart = 20.dp
                    )
                ),
                title = { Text("Brain Tumor", fontSize = 30.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    //When navigating back, cancel any running coroutine and clear the image holder and reset the output
                    IconButton(onClick = { viewModel.resetBrainInputs(); nav.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Go back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // Image preview
                if (selectedImageUri != null) {
                    Image(
//                        alignment = Alignment.Center,
                        contentScale = ContentScale.Fit,
                        painter = rememberAsyncImagePainter(selectedImageUri),
                        contentDescription = "Selected Scan",
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .padding(vertical = 10.dp)
                    )
                } else {
                    Text(
                        text = "Select an image to begin",
                        modifier = Modifier.padding(vertical = 120.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                // Image selection Button
                Button(
                    onClick = { launcher.launch("image/*") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                ) {
                    Text("Select Image", fontSize = 20.sp)
                }

                // Predict Button
                Button(
                    onClick = {
                        viewModel.updateBrainAlertDialog(); viewModel.predictBrainTumor(context)
                    },
//                    enabled = selectedImageUri != null,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Text("Predict")
                }

                // Show Prediction Result
                when (val flag = brainResult) {
                    is BrainState.Loading -> {
                        CircularProgressIndicator()
                    }
//UI ends
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
                    //Result shown in Alert Dialog

                    is BrainState.BrainResult -> {
                        if (viewModel.brainAlertDialog) {
                            AlertDialog(
                                title = {
                                    Text(
                                        "Brain Prediction",
                                        style = MaterialTheme.typography.displaySmall
                                    )
                                },
                                text = {
                                    Column() {
                                        Text(
                                            "Result: ${flag.brainResult.result}",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            "Chances: ${flag.brainResult.chances}%",
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                },
                                onDismissRequest = { viewModel.updateBrainAlertDialog() },
                                confirmButton = {
                                    TextButton(onClick = { viewModel.updateBrainAlertDialog() }) {
                                        Text("Ok")
                                    }
                                },
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.secondary,
                            )
                        }
                    }

                    is BrainState.Error -> {
                        Text(flag.error)
                    }

                    else -> {}
                }
            }

        }
    )
}
