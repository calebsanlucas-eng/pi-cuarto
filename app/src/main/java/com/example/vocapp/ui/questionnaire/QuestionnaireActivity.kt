package com.example.vocapp.ui.questionnaire

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.vocapp.R
import com.example.vocapp.data.model.Questionnaire
import com.example.vocapp.data.remote.ApiClient
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback


class QuestionnaireActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_questionnaire)

        val recycler = findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)

        ApiClient.retrofit.getQuestionnaires()
            .enqueue(object : Callback<List<Questionnaire>> {
                override fun onResponse(
                    call: Call<List<Questionnaire>>,
                    response: Response<List<Questionnaire>>
                ) {
                    recycler.adapter =
                        QuestionnaireAdapter(response.body()!!)
                }

                override fun onFailure(call: Call<List<Questionnaire>>, t: Throwable) {
                    Toast.makeText(this@QuestionnaireActivity,
                        "Error al cargar", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
