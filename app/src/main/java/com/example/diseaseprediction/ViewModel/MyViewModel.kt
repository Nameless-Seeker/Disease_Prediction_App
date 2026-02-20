package com.example.diseaseprediction.ViewModel

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.diseaseprediction.Repository.NetworkRepository
import com.example.diseaseprediction.Retrofit.Request_and_Responses.BrainResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.BreastResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.DiabetesRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.DiabetesResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.HeartResponse
import com.example.diseaseprediction.Retrofit.RetrofitInstance
import com.example.diseaseprediction.ui.theme.uriToMultipart
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class MyViewModel(val networkRepo: NetworkRepository) : ViewModel() {
    private val choose by mutableStateOf("Choose...")


    //Dark and light mode switch
    var mode by mutableStateOf(true)

    fun changeMode() {
        mode = !mode
    }

    //Call the server with some dummy result to wake the server up as soon as the app starts
    init {
        dummyCall()
    }

    // ---------------- Brain Tumor ----------------
    var selectedImageUri by mutableStateOf<Uri?>(null)

    fun setImage(uri: Uri?) {
        selectedImageUri = uri
    }

    fun resetBrainInputs() {
        //Clear the image holder
        setImage(null)

        //Cancell the coroutine
        cancelBrainCoroutine()

        //Reset the input
        resetBrainOutput()
    }

    val _brainResult = MutableStateFlow<BrainState?>(null)
    val brainResult: StateFlow<BrainState?> = _brainResult

    var brainAlertDialog by mutableStateOf(false)

    fun updateBrainAlertDialog(){
        brainAlertDialog = !brainAlertDialog
    }

    fun resetBrainOutput() {
        _brainResult.value = null
    }

    var job: Job? = null

    fun cancelBrainCoroutine() {
        //Cancell coroutine
        job?.cancel()
        job = null
    }

    fun predictBrainTumor(context: Context) {
        if (selectedImageUri != null) {

            try {
                job = viewModelScope.launch {
                    cancelBrainCoroutine()
                    _brainResult.value = BrainState.Loading

                    Log.d("Brain", "Predicting")
                    val part = uriToMultipart(context, selectedImageUri!!)

                    if (isActive) {
                        _brainResult.value = networkRepo.BrainPrediction(part)
                    }
                    Log.d("Brain", "Prediction done")
                }
            } catch (e: CancellationException) {
                Log.d("Coroutine", "Cancelled")
            }
        } else {
            _brainResult.value = BrainState.Error("Select an image first, bitch")
        }
    }


    // ---------------- Diabetes ----------------
//----Slider BMI----
    var sliderValue by mutableFloatStateOf(10f) // Default: 0

    fun updateSliderValue(value: Float) {
        sliderValue = value
    }

    //----Slider BMI----
    var sliderValueHB by mutableFloatStateOf(3f) // Default: 0
        private set

    fun updateSliderValueHB(value: Float) {
        sliderValueHB = value
    }

    //----Slider Blood Glucose----
    var sliderValueBG by mutableFloatStateOf(50f) // Default: 0
        private set

    fun updateSliderValueBG(value: Float) {
        sliderValueBG = value
    }

    // ---- Smoking dropdown ----
    var dropDownTextSmoke by mutableStateOf(choose)
        private set

    var dropDownSmoke by mutableStateOf(false)
        private set

    fun changeDropDownTextSmoke(text: String) {
        dropDownTextSmoke = text
    }

    fun changeDropDownSmoke() {
        dropDownSmoke = !dropDownSmoke
    }

    // ---- Health Parameters ----
    var age by mutableStateOf("")
        private set

    fun updateAge(age: String) {
        if (age.isEmpty() || age.toIntOrNull() != null && age.length <= 3) {

            this.age = age
        }
    }

    //------Radio Buttons-------
//hbA1C
    var hyperYes by mutableStateOf(false)

    var hyperNo by mutableStateOf(true)

    fun hyperYes() {
        hyperYes = true
        hyperNo = false
    }

    fun hyperNo() {
        hyperNo = true
        hyperYes = false
    }

    //Heart
//Heart
    var heartYes by mutableStateOf(false)
    var heartNo by mutableStateOf(true)

    fun heartYes() {
        heartYes = true
        heartNo = false
    }

    fun heartNo() {
        heartNo = true
        heartYes = false
    }

    fun cancelDiebetesInputs() {
        //Radio Button
        hyperNo = true
        hyperYes = false

        //Age
        age = ""

        //Smoke
        dropDownSmoke = false
        dropDownTextSmoke = "Choose..."

        //Sliders
        //BMI
        sliderValue = 0f

        sliderValueBG = 0f

        sliderValueHB = 0f

        //Clear the answer
        clearDiabetesResult()

        //The coroutine cancellation
        cancelDiabetesCoroutine()
    }

    //Requirement for coroutine cancellation
    private var diabetesJob: Job? = null

    fun cancelDiabetesCoroutine() {
        Log.d("Coroutine", "Cancelled")
        diabetesJob?.cancel()
        diabetesJob = null
    }

    //Clear result state
    fun clearDiabetesResult() {
        //Clear any previous stored result
        _diabetesResult.value = null
    }

    //Predicting diabetes
    private var _diabetesResult = MutableStateFlow<DiabetesState?>(null)
    val diabetesResult = _diabetesResult

    fun predictDiabetes() {
        diabetesJob = viewModelScope.launch(Dispatchers.IO) {
            try {
                _diabetesResult.value = DiabetesState.Loading
                val AGE = age.toFloatOrNull() ?: 0f
                val BMI = sliderValue
                val HB = sliderValueHB
                val GLUCOSE = sliderValueBG
                val SMOKE = chooseSmoke()
                val HYPER = if (hyperYes) 1 else 0
                val HEART = if (heartYes) 1 else 0
                val diabetesReady = DiabetesRequest(AGE, BMI, HB, GLUCOSE, SMOKE, HYPER, HEART)

                //Making sure that the coroutine is active
                if (isActive) {
                Log.d("DIE","Requet sent")
                    //Making the call
                    _diabetesResult.value = networkRepo.DiabetesPredicton(diabetesReady)
                }
            } catch (_: Exception) {
                Log.d("Coroutine", "Cancelled")
            }
        }
    }

    //AlertDialog open and close
    var alertDialog by mutableStateOf(false)

    fun changeAlertDialog() {
        alertDialog = !alertDialog
    }

    //Initial call you wake up the server
    fun dummyCall() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                Log.d("SRIJAN", "Dummy Server Call")
                RetrofitInstance.api.getDiabetesData(DiabetesRequest())
            } catch (e: Exception) {
            }
        }
    }

    fun chooseSmoke(): Int {
        val finalChoice = when (dropDownTextSmoke) {
            "Never" -> {
                0
            }

            "Current" -> {
                1
            }

            "Not Current" -> {
                4
            }

            "Former" -> {
                2
            }

            "Choose..." -> {
                5
            }

            "Ever" -> {
                3
            }

            "No Info" -> {
                5
            }

            else -> {
                0
            }
        }
        return finalChoice
    }


    //--------------------------Breast Prediction-------------------------------------
// ===== RADIUS =====
    var radius_mean by mutableFloatStateOf(6f)
        private set
    var radius_err by mutableFloatStateOf(0.1f)
        private set
    var radius_worst by mutableFloatStateOf(7f)
        private set

    // ===== TEXTURE =====
    var texture_mean by mutableFloatStateOf(9f)
        private set
    var texture_err by mutableFloatStateOf(0.4f)
        private set
    var texture_worst by mutableFloatStateOf(12f)
        private set

    // ===== PERIMETER =====
    var perimeter_mean by mutableFloatStateOf(40f)
        private set
    var perimeter_err by mutableFloatStateOf(0.7f)
        private set
    var perimeter_worst by mutableFloatStateOf(50f)
        private set

    // ===== AREA =====
    var area_mean by mutableFloatStateOf(140f)
        private set
    var area_err by mutableFloatStateOf(6f)
        private set
    var area_worst by mutableFloatStateOf(200f)
        private set

    // ===== SMOOTHNESS =====
    var smoothness_mean by mutableFloatStateOf(0.05f)
        private set
    var smoothness_err by mutableFloatStateOf(0.002f)
        private set
    var smoothness_worst by mutableFloatStateOf(0.07f)
        private set

    // ===== COMPACTNESS =====
    var compactness_mean by mutableFloatStateOf(0.02f)
        private set
    var compactness_err by mutableFloatStateOf(0.002f)
        private set
    var compactness_worst by mutableFloatStateOf(0.03f)
        private set

    // ===== CONCAVITY =====
    var concavity_mean by mutableFloatStateOf(0f)
        private set
    var concavity_err by mutableFloatStateOf(0f)
        private set
    var concavity_worst by mutableFloatStateOf(0f)
        private set

    // ===== CONCAVE POINTS =====
    var concave_points_mean by mutableFloatStateOf(0f)
        private set
    var concave_points_err by mutableFloatStateOf(0f)
        private set
    var concave_points_worst by mutableFloatStateOf(0f)
        private set

    // ===== SYMMETRY =====
    var symmetry_mean by mutableFloatStateOf(0.10f)
        private set
    var symmetry_err by mutableFloatStateOf(0.007f)
        private set
    var symmetry_worst by mutableFloatStateOf(0.15f)
        private set

    // ===== FRACTAL DIMENSION =====
    var fractal_dimension_mean by mutableFloatStateOf(0.05f)
        private set
    var fractal_dimension_err by mutableFloatStateOf(0.0005f)
        private set
    var fractal_dimension_worst by mutableFloatStateOf(0.06f)
        private set

    // ===== RADIUS =====
    fun updateRadiusMean(v: Float) {
        radius_mean = v
    }

    fun updateRadiusErr(v: Float) {
        radius_err = v
    }

    fun updateRadiusWorst(v: Float) {
        radius_worst = v
    }

    // ===== TEXTURE =====
    fun updateTextureMean(v: Float) {
        texture_mean = v
    }

    fun updateTextureErr(v: Float) {
        texture_err = v
    }

    fun updateTextureWorst(v: Float) {
        texture_worst = v
    }

    // ===== PERIMETER =====
    fun updatePerimeterMean(v: Float) {
        perimeter_mean = v
    }

    fun updatePerimeterErr(v: Float) {
        perimeter_err = v
    }

    fun updatePerimeterWorst(v: Float) {
        perimeter_worst = v
    }

    // ===== AREA =====
    fun updateAreaMean(v: Float) {
        area_mean = v
    }

    fun updateAreaErr(v: Float) {
        area_err = v
    }

    fun updateAreaWorst(v: Float) {
        area_worst = v
    }

    // ===== SMOOTHNESS =====
    fun updateSmoothnessMean(v: Float) {
        smoothness_mean = v
    }

    fun updateSmoothnessErr(v: Float) {
        smoothness_err = v
    }

    fun updateSmoothnessWorst(v: Float) {
        smoothness_worst = v
    }

    // ===== COMPACTNESS =====
    fun updateCompactnessMean(v: Float) {
        compactness_mean = v
    }

    fun updateCompactnessErr(v: Float) {
        compactness_err = v
    }

    fun updateCompactnessWorst(v: Float) {
        compactness_worst = v
    }

    // ===== CONCAVITY =====
    fun updateConcavityMean(v: Float) {
        concavity_mean = v
    }

    fun updateConcavityErr(v: Float) {
        concavity_err = v
    }

    fun updateConcavityWorst(v: Float) {
        concavity_worst = v
    }

    // ===== CONCAVE POINTS =====
    fun updateConcavePointsMean(v: Float) {
        concave_points_mean = v
    }

    fun updateConcavePointsErr(v: Float) {
        concave_points_err = v
    }

    fun updateConcavePointsWorst(v: Float) {
        concave_points_worst = v
    }

    // ===== SYMMETRY =====
    fun updateSymmetryMean(v: Float) {
        symmetry_mean = v
    }

    fun updateSymmetryErr(v: Float) {
        symmetry_err = v
    }

    fun updateSymmetryWorst(v: Float) {
        symmetry_worst = v
    }

    // ===== FRACTAL DIMENSION =====
    fun updateFractalDimensionMean(v: Float) {
        fractal_dimension_mean = v
    }

    fun updateFractalDimensionErr(v: Float) {
        fractal_dimension_err = v
    }

    fun updateFractalDimensionWorst(v: Float) {
        fractal_dimension_worst = v
    }

    val _breastPrediction = MutableStateFlow<BreastState?>(null)
    val breastPredictionResult = _breastPrediction

    var breastAlertDialog by mutableStateOf(false)

    fun openAlertDialog() {
        breastAlertDialog = !breastAlertDialog
    }

    fun resetBreastData() {

        // ===== RADIUS =====
        updateRadiusMean(6f)
        updateRadiusWorst(7f)
        updateRadiusErr(0.1f)

        // ===== TEXTURE =====
        updateTextureMean(9f)
        updateTextureWorst(12f)
        updateTextureErr(0.4f)

        // ===== PERIMETER =====
        updatePerimeterMean(40f)
        updatePerimeterWorst(50f)
        updatePerimeterErr(0.7f)

        // ===== AREA =====
        updateAreaMean(140f)
        updateAreaWorst(200f)
        updateAreaErr(6f)

        // ===== SMOOTHNESS =====
        updateSmoothnessMean(0.05f)
        updateSmoothnessWorst(0.07f)
        updateSmoothnessErr(0.002f)

        // ===== COMPACTNESS =====
        updateCompactnessMean(0.02f)
        updateCompactnessWorst(0.03f)
        updateCompactnessErr(0.002f)

        // ===== CONCAVITY =====
        updateConcavityMean(0f)
        updateConcavityWorst(0f)
        updateConcavityErr(0f)

        // ===== CONCAVE POINTS =====
        updateConcavePointsMean(0f)
        updateConcavePointsWorst(0f)
        updateConcavePointsErr(0f)

        // ===== SYMMETRY =====
        updateSymmetryMean(0.10f)
        updateSymmetryWorst(0.15f)
        updateSymmetryErr(0.007f)

        // ===== FRACTAL DIMENSION =====
        updateFractalDimensionMean(0.05f)
        updateFractalDimensionWorst(0.06f)
        updateFractalDimensionErr(0.0005f)

        //Clear result
        clearBreastResult()

        //Breast Job cancel
        BreastJobCancel()
    }

    fun clearBreastResult() {
        //Clear any previous stored result
        _breastPrediction.value = null
    }

    //Storing the Job for launch
    var breastJob: Job? = null


    fun BreastJobCancel() {
        Log.d("Breast", "Canceled")
        breastJob?.cancel()
        breastJob = null
    }

    fun UploadBreastPredictionData() {
        try {
            breastJob = viewModelScope.launch(Dispatchers.IO) {
                _breastPrediction.value = BreastState.Loading
                val requestData: List<Float> = listOf(
                    // ===== MEAN =====
                    radius_mean,
                    texture_mean,
                    perimeter_mean,
                    area_mean,
                    smoothness_mean,
                    compactness_mean,
                    concavity_mean,
                    concave_points_mean,
                    symmetry_mean,
                    fractal_dimension_mean,

                    // ===== ERROR =====
                    radius_err,
                    texture_err,
                    perimeter_err,
                    area_err,
                    smoothness_err,
                    compactness_err,
                    concavity_err,
                    concave_points_err,
                    symmetry_err,
                    fractal_dimension_err,

                    // ===== WORST =====
                    radius_worst,
                    texture_worst,
                    perimeter_worst,
                    area_worst,
                    smoothness_worst,
                    compactness_worst,
                    concavity_worst,
                    concave_points_worst,
                    symmetry_worst,
                    fractal_dimension_worst
                )

                //Making the network call
                val result = networkRepo.BreastPrediction(requestData)

                if (isActive) {
                    _breastPrediction.value = result
                }
            }
        } catch (e: CancellationException) {
            Log.d("Breast", "Cancelled")
        }
    }

    //    --------------------------------------------------------------------------------------------------------------------------------------------------------------
//    Heart Disease
// 1️⃣ AGE
    var heartAge by mutableStateOf("")
        private set

    fun onAgeChange(value: String) {
        if (value.length <= 3 && value.all { it.isDigit() }) {
            heartAge = value
        }
    }

    // 2️⃣ RESTING BLOOD PRESSURE
    var restingBp by mutableStateOf("")
        private set

    fun onRestingBpChange(value: String) {
        if (value.length <= 3 && value.all { it.isDigit() }) {
            restingBp = value
        }
    }

    // 3️⃣ CHOLESTEROL
    var cholesterol by mutableStateOf("")
        private set

    fun onCholesterolChange(value: String) {
        if (value.length <= 3 && value.all { it.isDigit() }) {
            cholesterol = value
        }
    }

    //GENDER
    var genderDropDown by mutableStateOf(false)

    var genderDropDownText by mutableStateOf(choose)

    var heartGender by mutableStateOf(0)

    fun updateGender(gender: Int) {
        heartGender = gender
        genderDropDownText = if (heartGender == 0) "Male" else "Female"
    }

    fun genderDismissRequest() {
        genderDropDown = !genderDropDown
    }

    //CHEST
    var chestDropDown by mutableStateOf(false)

    var chestDropDownText by mutableStateOf(choose)

    var chestPain by mutableStateOf(0)

    fun updateChestPain(pain: Int) {
        chestPain = pain
        Log.d("Checking", chestPain.toString())
        chestDropDownText = when (chestPain) {
            0 -> "Typical angina"
            1 -> "Atypical angina"
            2 -> "Non-anginal pain"
            3 -> "Asymptomatic"
            else -> "No data"
        }
    }

    fun chestDismissRequest() {
        chestDropDown = !chestDropDown
    }

    //Fasting(Switch)
    var fasting by mutableStateOf(false)

    fun updateFasting() {
        fasting = !fasting
    }

    //ECG(Drop down)
    var ecgDropDown by mutableStateOf(false)

    var ecgDropDownText by mutableStateOf(choose)

    var ECG by mutableStateOf(0)

    fun updateECG(ecg: Int) {
        ECG = ecg
        ecgDropDownText = when (ECG) {
            0 -> "Normal"
            1 -> "ST-T wave abnormality"
            2 -> "Left ventricular hypertrophy"
            else -> "No data"
        }
    }

    fun ecgDismissRequest() {
        ecgDropDown = !ecgDropDown
    }

    //    (Max Heart Rate Achieved)(Slider)
    var thalach by mutableStateOf(71f)

    fun updateHeartRate(value: Float) {
        thalach = value
    }

    //    Angina(Switch)
    var Angina by mutableStateOf(false)

    fun updateAngina() {
        Angina = !Angina
    }

    //    Depression
    var depression by mutableStateOf(0f)

    fun updateDepression(value: Float) {
        depression = value
    }

    //  Slope
    var slopeDropDown by mutableStateOf(false)

    var slopeDropDownText by mutableStateOf(choose)

    var slope by mutableStateOf(0)

    fun updateSlope(ecg: Int) {
        slope = ecg

        slopeDropDownText = when (slope) {
            0 -> "Upsloping"
            1 -> "Flat"
            else -> "Downsloping"
        }
    }

    fun slopDismissRequest() {
        slopeDropDown = !slopeDropDown
    }

    //  Fluoroscopy
    var fluoroscopyDropDown by mutableStateOf(false)

    var fluoroscopyDropDownText by mutableStateOf(choose)

    var fluoroscopy by mutableStateOf(0)

    fun updateFluoroscopy(ecg: Int) {
        fluoroscopy = ecg
        fluoroscopyDropDownText = when (fluoroscopy) {
            0 -> "Level 1"
            1 -> "Level 2"
            else -> "Level 3"
        }
    }

    fun fluoroscopyDismissRequest() {
        fluoroscopyDropDown = !fluoroscopyDropDown
    }

    //  THAL
    var thalDropDown by mutableStateOf(false)

    var thalDropDownText by mutableStateOf(choose)

    var thal by mutableStateOf(0)

    fun updatethal(ecg: Int) {
        thal = ecg
        thalDropDownText = when (thal) {
            0 -> "Normal"
            1 -> "Fixed defect"
            else -> "Reversible defect"
        }
    }

    fun thalDismissRequest() {
        thalDropDown = !thalDropDown
    }

//    Predicting Heart disease

    //Resting input parameters for heart disease prediction
    fun resetHeartInputs() {
        heartAge = ""

        genderDropDownText = choose
        heartGender = 0

        chestDropDownText = choose
        chestPain = 0

        restingBp = ""

        cholesterol = ""

        fasting = false

        ecgDropDownText = choose
        ECG = 0

        updateHeartRate(71f)

        Angina = false

        updateDepression(0f)

        slopeDropDownText = choose
        slope = 0

        fluoroscopy = 0
        fluoroscopyDropDownText = choose

        thalDropDownText = choose
        thal = 0

        //Clearing the heart result
        clearHeartResult()

        //Cancelling any ongoing coroutine
        cancelHeartPredictionRequest()
    }

    val _heartResult = MutableStateFlow<HeartState?>(null)
    val heartResult: StateFlow<HeartState?> = _heartResult

    fun clearHeartResult() {
        _heartResult.value = null
    }

    //Coroutine cancellation
    var heartJob: Job? = null

    fun cancelHeartPredictionRequest() {
        heartJob?.cancel()
        heartJob = null

        _heartResult.value = null
    }

    //Alert Dialog to show the result
    var heartAlert by mutableStateOf(false)

    fun openHeartAlert() {
        heartAlert = !heartAlert
    }

    //Upload Heart data  and get result
    fun HeartPrediction() {
        heartJob = viewModelScope.launch(Dispatchers.IO) {
            _heartResult.value = HeartState.Loading

            try {
                //Transforming the inputs to float
                val age = heartAge.toFloatOrNull() ?: 0f
                val bp = restingBp.toFloatOrNull() ?: 0f
                val cholesterol = cholesterol.toFloatOrNull() ?: 0f
                val fasting = if (fasting) 1f else 0f
                val angina = if (Angina) 1f else 0f
                val listOfInputs: List<Float> = listOf(
                    age,
                    heartGender.toFloat(),
                    chestPain.toFloat(),
                    bp,
                    cholesterol,
                    fasting,
                    ECG.toFloat(),
                    thalach,
                    angina,
                    depression,
                    slope.toFloat(),
                    fluoroscopy.toFloat(),
                    thal.toFloat()
                )

                //The prediction
                val result = networkRepo.HeartPrediction(listOfInputs)

                //If coroutine is active
                if (isActive) {
                    _heartResult.value = result
                }
            } catch (e: CancellationException) {

            }
        }
    }
}

sealed interface BreastState {
    object Loading : BreastState
    data class BreastResult(val breastResult: BreastResponse) : BreastState
    data class Error(val error: String) : BreastState
}

sealed interface DiabetesState {
    object Loading : DiabetesState
    data class DiabetesResult(val diaResult: DiabetesResponse) : DiabetesState
    data class Error(val error: String) : DiabetesState
}

sealed interface HeartState {
    object Loading : HeartState
    data class HeartResult(val heartResult: HeartResponse) : HeartState
    data class Error(val error: String) : HeartState
}

sealed interface BrainState {
    object Loading : BrainState
    data class BrainResult(val brainResult: BrainResponse) : BrainState
    data class Error(val error: String) : BrainState
}