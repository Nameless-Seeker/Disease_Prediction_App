package com.example.diseaseprediction.View

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.diseaseprediction.ViewModel.HeartState
import com.example.diseaseprediction.ViewModel.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeartDiseasePrediction(viewModel: MyViewModel, nav: NavController) {
    val heartResult by viewModel.heartResult.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    LaunchedEffect(heartResult != null) {
        when (heartResult) {
            is HeartState.Error -> {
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
                        "Heart Disease",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { viewModel.resetHeartInputs(); nav.popBackStack() }) {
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
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                item {
                    Card(modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            //Age
                            Text(
                                "Age",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            HeartTextField(viewModel.heartAge, { viewModel.onAgeChange(it) }, "Age")

                            //GENDER
                            Text(
                                "Gender",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            DropDown(
                                viewModel.genderDropDown,
                                { viewModel.genderDismissRequest() },
                                listOf("Male", "Female"),
                                { viewModel.updateGender(it) },
                                viewModel.genderDropDownText
                            )

                            //Chest Pain
                            Text(
                                "Chest Pain Type", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            DropDown(
                                viewModel.chestDropDown,
                                { viewModel.chestDismissRequest() },
                                listOf(
                                    "Typical angina",
                                    "Atypical angina",
                                    "Non-anginal pain",
                                    "Asymptomatic"
                                ),
                                { viewModel.updateChestPain(it) },
                                viewModel.chestDropDownText
                            )


                            //Resting BP
                            Text(
                                "Resting Blood Pressure",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            HeartTextField(
                                viewModel.restingBp,
                                { viewModel.onRestingBpChange(it) },
                                "Resting BP"
                            )

                            //Cholestrol
                            Text(
                                "Cholestrol",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            HeartTextField(
                                viewModel.cholesterol,
                                { viewModel.onCholesterolChange(it) }, "Cholesterol"
                            )

                            //Fasting Blood Sugar >120
                            Text(
                                "Fasting", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Switch(
                                checked = viewModel.fasting,
                                onCheckedChange = { viewModel.updateFasting() })

                            //ECG
                            Text(
                                "ECG",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            DropDown(
                                viewModel.ecgDropDown,
                                onDismissRequest = { viewModel.ecgDismissRequest() },
                                listOf(
                                    "Normal",
                                    "ST-T wave abnormality",
                                    "Left ventricular hypertrophy"
                                ),
                                { viewModel.updateECG(it) },
                                viewModel.ecgDropDownText
                            )

                            //(Max Heart Rate)
                            Text(
                                "Max Heart Rate", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            HeartSlider(
                                viewModel.thalach,
                                { viewModel.updateHeartRate(it) },
                                71f,
                                202f
                            )

                            //Angina
                            Text(
                                "Angina", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Switch(
                                checked = viewModel.Angina,
                                onCheckedChange = { viewModel.updateAngina() })

                            //ST Depression
                            Text(
                                "ST Depression", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            HeartSlider(
                                viewModel.depression,
                                { viewModel.updateDepression(it) },
                                0f,
                                6.2f
                            )

                            //Slope
                            Text(
                                "Slope", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            DropDown(
                                viewModel.slopeDropDown,
                                { viewModel.slopDismissRequest() },
                                listOf("Upsloping", "Flat", "Downsloping"),
                                updateThing = { viewModel.updateSlope(it) },
                                viewModel.slopeDropDownText
                            )

                            //Flouroscopy
                            Text(
                                "Flouroscopy", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            DropDown(
                                viewModel.fluoroscopyDropDown,
                                { viewModel.fluoroscopyDismissRequest() },
                                listOf("Level 1", "Level 2", "Level 3"),
                                { viewModel.updateFluoroscopy(it) },
                                viewModel.fluoroscopyDropDownText
                            )

                            //Thal
                            Text(
                                "Thalassemia", style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            DropDown(
                                viewModel.thalDropDown,
                                { viewModel.thalDismissRequest() },
                                listOf("Normal", "Fixed defect", "Reversible defect"),
                                { viewModel.updatethal(it) },
                                viewModel.thalDropDownText
                            )
                        }
                    }
                }

//                Input fields end

                //Button for prediction
                item {
                    Button(
                        onClick = { viewModel.openHeartAlert(); viewModel.HeartPrediction() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    ) {
                        if (heartResult == HeartState.Loading) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary)
                        } else {
                            Text(
                                "Predict", style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
//UI ends
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
                    //Result shown in Alert Dialog

                    when (val flag = heartResult) {
                        is HeartState.HeartResult -> {
                            if (viewModel.heartAlert) {
                                AlertDialog(
                                    title = {
                                        Text(
                                            "Result",
                                            style = MaterialTheme.typography.displaySmall
                                        )
                                    },
                                    text = {
                                        Column() {
                                            Text(
                                                "Result: ${flag.heartResult.status}",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                "Chances: ${flag.heartResult.chances}%",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                        }
                                    },
                                    onDismissRequest = { viewModel.openHeartAlert() },
                                    confirmButton = {
                                        TextButton(onClick = { viewModel.openHeartAlert() }) {
                                            Text("Ok")
                                        }
                                    },
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    titleContentColor = MaterialTheme.colorScheme.secondary,
                                )
                            }
                        }

                        is HeartState.Error -> {
                            Text(flag.error, color = MaterialTheme.colorScheme.error)
                        }

                        else -> {}
                    }
                }
            }
        }
    )
}

@Composable
fun HeartTextField(value: String, onValueChange: (String) -> Unit, placeholder: String) {
    val focus = LocalFocusManager.current

    TextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        value = value,
        onValueChange = { onValueChange(it) },
        placeholder = { Text(placeholder) },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
            unfocusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,

            focusedTextColor = MaterialTheme.colorScheme.onTertiaryContainer,
            unfocusedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,

//            unfocusedBorderColor = MaterialTheme.colorScheme.secondary,
//            focusedBorderColor = MaterialTheme.colorScheme.scrim,

            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedPlaceholderColor = MaterialTheme.colorScheme.primary,

            cursorColor = MaterialTheme.colorScheme.primary,
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(onDone = { focus.clearFocus() })
    )
}

@Composable
fun DropDown(
    value: Boolean,
    onDismissRequest: () -> Unit,
    listOfItems: List<String>,
    updateThing: (Int) -> Unit,
    showText: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
    ) {
        //Button which opens the dropdown
        OutlinedButton(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                onDismissRequest()
            },
            border = BorderStroke(width = 2.dp, color = MaterialTheme.colorScheme.scrim),
            shape = RoundedCornerShape(20),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            )
        ) {
            Text(showText)
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null
            )
        }

        //The drop down content
        DropdownMenu(
            expanded = value,
            onDismissRequest = { onDismissRequest() },
            shape = RoundedCornerShape(20),
            containerColor = MaterialTheme.colorScheme.primaryContainer,
        ) {

            listOfItems.forEachIndexed { index, sex ->
                DropdownMenuItem(onClick = {
                    updateThing(index); onDismissRequest()
                }, text = {
                    Text(
                        sex,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                })
            }
        }
    }
}

@Composable
fun HeartSlider(value: Float, onValueChange: (Float) -> Unit, start: Float, end: Float) {
    Slider(
        modifier = Modifier.padding(horizontal = 10.dp),
        value = value,
        onValueChange = { onValueChange(it) },
        valueRange = start..end
    )
}
