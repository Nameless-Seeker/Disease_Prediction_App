package com.example.diseaseprediction.Retrofit.Request_and_Responses

data class BreastRequest(
    val types : List<Float>
)

data class BreastResponse(
    val result :String,
    val prediction : String,
    val chances : Int
)