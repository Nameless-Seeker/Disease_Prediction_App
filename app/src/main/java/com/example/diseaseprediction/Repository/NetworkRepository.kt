package com.example.diseaseprediction.Repository

import android.util.Log
import com.example.diseaseprediction.ViewModel.BrainState
import com.example.diseaseprediction.ViewModel.BreastState
import com.example.diseaseprediction.ViewModel.DiabetesState
import com.example.diseaseprediction.ViewModel.HeartState
import com.example.diseaseprediction.Retrofit.Request_and_Responses.BreastRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.DiabetesRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.HeartRequest
import com.example.diseaseprediction.Retrofit.RetrofitInstance
import okhttp3.MultipartBody
import java.net.SocketTimeoutException
import java.net.UnknownServiceException

class NetworkRepository() {
    //Counting ht number of failed retries
    private var miscarriage: Int = 0    //Number of retries on failed request
    private var breastRepeat: Int = 0   //Number of retries on failed request
    private var heartRepeat: Int = 0   //Number of retries on failed request
    private var brainRepeat: Int = 0   //Number of retries on failed request


    suspend fun BreastPrediction(input: List<Float>): BreastState {
        return try {
            //Getting the prediction
            val breastPrediction =
                RetrofitInstance.api.getBreastCancerData(BreastRequest(input))

            //Storing the response
            BreastState.BreastResult(breastPrediction)
        } catch (e: SocketTimeoutException) {
            if (breastRepeat > 5) {
                breastRepeat = 0
                BreastState.Error("Failed to predict result. Try after some time.")
            } else {
                breastRepeat++
                BreastPrediction(input)
            }
        } catch (e: Exception) {
            BreastState.Error("Something went Wrong")
        }
    }

    suspend fun DiabetesPredicton(diabetesInput: DiabetesRequest): DiabetesState {
        return try {
            val response = RetrofitInstance.api.getDiabetesData(diabetesInput)
            Log.d("DIE","Response came back")
            miscarriage = 0
            DiabetesState.DiabetesResult(response)
        } catch (e: UnknownServiceException) {
            DiabetesState.Error("Wrong Server")
        } catch (e: SocketTimeoutException) {
            if (miscarriage > 5) {
                miscarriage = 0
                DiabetesState.Error("Failed to predict result. Try after some time.")
            } else {
                miscarriage++
                DiabetesPredicton(diabetesInput)
            }
        } catch (e: Exception) {
            Log.d("DIE","Response did not came back")
            DiabetesState.Error("Something Wrong")
        }
    }

    suspend fun HeartPrediction(diabetesInput: List<Float>): HeartState {
        return try {

            val prediction = RetrofitInstance.api.getHeartDiseaseData(HeartRequest(diabetesInput))

            HeartState.HeartResult(prediction)
        } catch (e: UnknownServiceException) {
            HeartState.Error("Wrong Server")
        } catch (e: SocketTimeoutException) {
            if (heartRepeat > 5) {
                heartRepeat = 0
                HeartState.Error("Failed to predict result. Try after some time.")
            } else {
                heartRepeat++
                HeartPrediction(diabetesInput)
            }
        } catch (e: Exception) {
            HeartState.Error("Something Wrong")
        }
    }

    suspend fun BrainPrediction(part: MultipartBody.Part): BrainState {
        return try {
            val prediction = RetrofitInstance.api.uploadBrainImage(part)
            Log.d("Brain", "Prediction done")
            BrainState.BrainResult(brainResult = prediction)
        }
        catch (e: SocketTimeoutException){
            Log.d("Brain","Server is Down")
            if(brainRepeat > 5){
                brainRepeat = 0
                Log.d("Brain","Trying again")
                BrainState.Error("Failed to predict result. Try after some time.")
            }else{
                Log.d("Brain","Failed to predict result. Try after some time.")
                brainRepeat++
                BrainPrediction(part)
            }
        }
        catch (e: Exception) {
            BrainState.Error("Something went wrong")
        }
    }
}


