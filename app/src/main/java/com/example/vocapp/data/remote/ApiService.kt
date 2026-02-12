package com.example.vocapp.data.remote

import com.example.vocapp.data.model.*
import retrofit2.Call
import retrofit2.http.*

interface VocAppApi {

    @GET("questionnaires")
    fun getQuestionnaires(): Call<List<Questionnaire>>

    @GET("questionnaires/{id}/questions")
    fun getQuestions(@Path("id") questionnaireId: Long): Call<List<Question>>

    @POST("questions/{id}/answers")
    fun sendAnswer(
        @Path("id") questionId: Int,
        @Body answer: Answer
    ): Call<Answer>

    @POST("api/guardar-resultado")
    fun saveFinalResult(@Body body: ResultBody): Call<Void>
}
