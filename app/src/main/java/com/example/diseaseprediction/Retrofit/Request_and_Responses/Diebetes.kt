package com.example.diseaseprediction.Retrofit.Request_and_Responses

//Request
//    "age": 65,
//    "bmi": 32.5,
//    "hb": 8.1,
//    "glucose": 250,
//    "gender": 1,
//    "smoke": 1,
//    "hyper": 1
//}

data class DiabetesRequest(
    val age: Float = 0f,
    val bmi: Float = 0f,
    val hbAc: Float = 0f,
    val glucose: Float = 0f,
    val smoke: Int = 0,
    val hypertension: Int = 0,
    val heart: Int = 0
)


//Response body
//{
//    "prediction": 1,
//    "probability": 0.9740442403754758
//}

data class DiabetesResponse(
    val prediction: Int,
    val probability: Float
)