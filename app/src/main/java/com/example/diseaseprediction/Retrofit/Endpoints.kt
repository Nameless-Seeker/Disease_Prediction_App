package com.example.diseaseprediction.Retrofit

import com.example.diseaseprediction.Retrofit.Request_and_Responses.BrainResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.BreastRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.BreastResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.DiabetesRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.DiabetesResponse
import com.example.diseaseprediction.Retrofit.Request_and_Responses.HeartRequest
import com.example.diseaseprediction.Retrofit.Request_and_Responses.HeartResponse
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface Endpoints {
    //Preeict diabetes
    @POST("DiebetesPrediction")
    suspend fun getDiabetesData(@Body req: DiabetesRequest): DiabetesResponse

    //Predict breast cancer
    @POST("BreastPrediction")
    suspend fun getBreastCancerData(@Body req: BreastRequest): BreastResponse

    //Predict heart cancer
    @POST("HeartPrediction")
    suspend fun getHeartDiseaseData(@Body req: HeartRequest): HeartResponse

    @Multipart
    @POST("BrainPrediction")
    suspend fun uploadBrainImage(
        @Part file: MultipartBody.Part
    ): BrainResponse
}