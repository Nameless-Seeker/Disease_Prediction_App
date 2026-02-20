package com.example.diseaseprediction.Retrofit.Request_and_Responses

data class HeartRequest(
    val heart_input: List<Float>
)

data class HeartResponse(
    val status: String,
    val chances: Int
)
