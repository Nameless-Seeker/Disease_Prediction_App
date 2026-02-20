package com.example.diseaseprediction.View

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.diseaseprediction.R
import com.example.diseaseprediction.ViewModel.DiabetesState
import com.example.diseaseprediction.ViewModel.MyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiabetesPrediction(viewModel: MyViewModel, nav: NavController) {
    val listState = rememberLazyListState()

    val toast = LocalContext.current
    val focus = LocalFocusManager.current
    val result by viewModel.diabetesResult.collectAsState()

    LaunchedEffect(result) {
        if (result != null) {
            when (val flag = result) {
                is DiabetesState.DiabetesResult, is DiabetesState.Error -> {
                    listState.animateScrollToItem(index = 9999)
                }

                else -> {
                }
            }
        }
    }

    Scaffold(

        topBar = {
            //Heading of the app
            CenterAlignedTopAppBar(
                modifier = Modifier.clip(
                    RoundedCornerShape(
                        bottomStart = 25.dp,
                        bottomEnd = 25.dp
                    )
                ),
                title = {
                    Text(
                        "Diabetes Risk Prediction",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { viewModel.cancelDiebetesInputs(); nav.popBackStack() }) {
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
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LazyColumn(state = listState) {
                    item {
                        //Drop Down Smoking History
                        CardDiabetes(
                            title = "Smoking History",
                            content = "Select Smoking History",
                            options = listOf(
                                "Never",
                                "Former",
                                "Current",
                                "Not Current",
                                "Ever",
                                "No Info"
                            ),
                            expanded = viewModel.dropDownSmoke,
                            selectedText = viewModel.dropDownTextSmoke,
                            onExpandToggle = { viewModel.changeDropDownSmoke() },
                            onOptionSelect = { viewModel.changeDropDownTextSmoke(it) }
                        )

                        //Age
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp)
                                .padding(vertical = 30.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                            )
                        ) {
                            //Column having the whole of health parameters
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 10.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(20.dp)
                            ) {
                                //Column of Age only
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        "Health Parameters",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                        Image(
                                            painter = painterResource(R.drawable.age),
                                            modifier = Modifier.size(20.dp),
                                            contentDescription = null
                                        )

                                        Text(
                                            "Age",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }

                                    OutlinedTextField(
                                        modifier = Modifier.fillMaxWidth(),
                                        placeholder = {
                                            Text(
                                                "Age",
                                                style = MaterialTheme.typography.labelLarge
                                            )
                                        },
                                        value = viewModel.age,
                                        onValueChange = { text ->
                                            viewModel.updateAge(text)
                                        },
                                        keyboardOptions = KeyboardOptions(
                                            keyboardType = KeyboardType.Number,
                                            imeAction = ImeAction.Done
                                        ),
                                        keyboardActions = KeyboardActions(onDone = { focus.clearFocus() }),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                            unfocusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,

                                            focusedTextColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                            unfocusedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,

                                            unfocusedBorderColor = MaterialTheme.colorScheme.secondary,
                                            focusedBorderColor = MaterialTheme.colorScheme.scrim,

                                            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            focusedPlaceholderColor = MaterialTheme.colorScheme.primary,

                                            cursorColor = MaterialTheme.colorScheme.primary,
                                        )
                                    )
                                }


                                //Hypertension
                                //Radio buttons
                                Column() {
                                    Row() {
                                        Image(
                                            painter = painterResource(R.drawable.hypertension),
                                            modifier = Modifier.size(30.dp),
                                            contentDescription = null
                                        )

                                        Text(
                                            "HyperTension",
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }

                                    //Radio button for hypertension
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(
                                            selected = viewModel.hyperYes,
                                            onClick = { focus.clearFocus(); viewModel.hyperYes() },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = MaterialTheme.colorScheme.primary,
                                                unselectedColor = MaterialTheme.colorScheme.scrim
                                            )
                                        )
                                        Text(
                                            "Yes",
                                            color = if (viewModel.hyperYes) MaterialTheme.colorScheme.tertiary else Color.Gray
                                        )

                                        RadioButton(
                                            selected = viewModel.hyperNo,
                                            onClick = { focus.clearFocus(); viewModel.hyperNo() },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = MaterialTheme.colorScheme.primary,
                                                unselectedColor = MaterialTheme.colorScheme.scrim
                                            )
                                        )
                                        Text(
                                            "No",
                                            color = if (viewModel.hyperNo) MaterialTheme.colorScheme.tertiary else Color.Gray
                                        )
                                    }
                                }

                                //Radio button for heart disease
                                Column() {
                                    Row() {
                                        Image(
                                            painter = painterResource(R.drawable.heart),
                                            modifier = Modifier.size(30.dp),
                                            contentDescription = null
                                        )

                                        Text(
                                            "Heart Disease",
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(
                                            selected = viewModel.heartYes,
                                            onClick = { focus.clearFocus(); viewModel.heartYes() },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = MaterialTheme.colorScheme.primary,
                                                unselectedColor = MaterialTheme.colorScheme.scrim
                                            )
                                        )
                                        Text(
                                            "Yes",
                                            color = if (viewModel.heartYes) MaterialTheme.colorScheme.tertiary else Color.Gray
                                        )

                                        RadioButton(
                                            selected = viewModel.heartNo,
                                            onClick = { focus.clearFocus(); viewModel.heartNo() },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = MaterialTheme.colorScheme.primary,
                                                unselectedColor = MaterialTheme.colorScheme.scrim
                                            )
                                        )
                                        Text(
                                            "No",
                                            color = if (viewModel.heartNo) MaterialTheme.colorScheme.tertiary else Color.Gray
                                        )
                                    }
                                }

                                //Slider
                                //BMI
                                Custom(
                                    imgUrl = R.drawable.bmi,
                                    viewModel,
                                    text = "BMI",
                                    value = viewModel.sliderValue,
                                    onValueChange = { viewModel.updateSliderValue(it) },
                                    start = 10f,
                                    end = 60f,
                                    steps = 500
                                )

                                //HbA1c Level
                                Custom(
                                    imgUrl = R.drawable.hba1c,
                                    viewModel,
                                    text = "HbA1c Level",
                                    value = viewModel.sliderValueHB,
                                    onValueChange = { viewModel.updateSliderValueHB(it) },
                                    start = 3f,
                                    end = 15f,
                                    steps = 90
                                )

                                //Blood glucose Level
                                Custom(
                                    imgUrl = R.drawable.glucose,
                                    viewModel,
                                    text = "Blood Glucose Level",
                                    value = viewModel.sliderValueBG,
                                    onValueChange = { viewModel.updateSliderValueBG(it) },
                                    start = 50f,
                                    end = 400f,
                                    steps = 350
                                )
                            }
                        }

                        //Prediction button
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Button(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                onClick = { viewModel.changeAlertDialog(); viewModel.predictDiabetes(); focus.clearFocus(); },   //Predict
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                enabled = result !is DiabetesState.Loading
                            ) {
                                if (result is DiabetesState.Loading) {
                                    CircularProgressIndicator()
                                } else {
                                    Text(
                                        "Predict",
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
//UI ends
//-----------------------------------------------------------------------------------------------------------------------------------------------------------------------
                        //Result shown in Alert Dialog

//                        Showing the prediction in an alertdialog
                        when (val flag = result) {
                            is DiabetesState.DiabetesResult -> {
                                val haveDiabetes =
                                    if (flag.diaResult.prediction == 1) "You have Diabetes" else "You do not have Diabetes"
                                val diaPercentage = flag.diaResult.probability

                                //Alert Dialog for showing the result
                                if (viewModel.alertDialog) {
                                    AlertDialog(
                                        onDismissRequest = { viewModel.changeAlertDialog() },
                                        title = {
                                            Text(
                                                "Result",
                                                style = MaterialTheme.typography.displaySmall
                                            )
                                        },
                                        text = { resultTexts(haveDiabetes, diaPercentage) },
                                        confirmButton = {
                                            TextButton(onClick = { viewModel.changeAlertDialog() }) {
                                                Text(
                                                    "Ok",
                                                    style = MaterialTheme.typography.bodyLarge
                                                )
                                            }
                                        },
                                        dismissButton = {},
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        titleContentColor = MaterialTheme.colorScheme.secondary,
                                    )
                                }
                            }

                            is DiabetesState.Error -> {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        flag.error, color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }

                            else -> {}
                        }
                    }
                }
            }
        },

        )
}

@Composable
fun resultTexts(haveDiabetes: String, diaPercentage: Float) {
    Column() {
        //Converting to readable percentage value
        val actualPer = (diaPercentage * 100).toInt().toString()

        Text(
            haveDiabetes,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            "Chances: $actualPer%",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun CardDiabetes(
    title: String,
    content: String,
    options: List<String>,
    expanded: Boolean,
    selectedText: String,
    onExpandToggle: () -> Unit,
    onOptionSelect: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 10.dp, vertical = 5.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            contentColor = MaterialTheme.colorScheme.surface,
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
//            Text(content,style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)

            // Button to open dropdown
            OutlinedButton(
                onClick = { onExpandToggle() },
                modifier = Modifier
                    .fillMaxWidth(),
                border = BorderStroke(width = 2.dp, color = MaterialTheme.colorScheme.scrim),
                contentPadding = PaddingValues(horizontal = 10.dp),
                shape = RoundedCornerShape(20),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(selectedText)
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Open DropDown"
                    )
                }
            }

            DropdownMenu(
                modifier = Modifier
//                    .width(200.dp)
                    .heightIn(max = 200.dp),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                expanded = expanded,
                onDismissRequest = { onExpandToggle() },
                shape = RoundedCornerShape(20)
            ) {
                options.forEach {
                    DropdownMenuItem(
                        onClick = {
                            onOptionSelect(it)
                            onExpandToggle()
                        },
                        text = {
                            Text(
                                it,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Custom(
    imgUrl: Int,
    viewModel: MyViewModel,
    text: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    start: Float,
    end: Float,
    steps: Int
) {
    Row() {
        Text(text, color = MaterialTheme.colorScheme.secondary)

        Text(
            String.format("%.2f", value),
            modifier = Modifier.padding(start = 5.dp),
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(
            if (imgUrl != R.drawable.bmi) {
                Modifier.size(0.dp)
            } else Modifier.size(10.dp)
        )

        Image(
            painter = painterResource(imgUrl),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            alignment = Alignment.Center,
            modifier = if (imgUrl != R.drawable.bmi) {
                Modifier.size(30.dp)
            } else Modifier.size(20.dp)
        )
    }

    AgeSlider(
        viewModel,
        value,
        onValueChange = {
            onValueChange(it)
        },
        start,
        end,
        steps
    )
}

@Composable
fun AgeSlider(
    viewModel: MyViewModel,
    value: Float,
    onValueChange: (Float) -> Unit,
    start: Float,
    end: Float,
    steps: Int
) {
    // State to hold the slider value

//    Text("Age: ${viewModel.sliderValue.toInt()}")
    Row(modifier = Modifier.padding(horizontal = 10.dp)) {
        Slider(
            value = value,
            onValueChange = { onValueChange(it) },
            valueRange = start..end, // min 0, max 100
            steps = steps, // optional, 100 steps between min and max,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTickColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTickColor = MaterialTheme.colorScheme.tertiary,
                inactiveTrackColor = MaterialTheme.colorScheme.tertiary
            )
        )
    }
}
