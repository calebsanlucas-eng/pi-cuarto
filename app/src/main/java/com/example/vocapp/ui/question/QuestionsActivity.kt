package com.example.vocapp.ui.question

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.vocapp.R
import com.example.vocapp.data.model.Question
import com.example.vocapp.data.model.Questionnaire
import com.example.vocapp.ui.result.ResultActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class QuestionsActivity : AppCompatActivity() {
    private lateinit var questions: List<Question>
    private var currentIdx = 0

    // Diccionario para guardar los puntos por tipo (Sanguíneo, Ingeniería, etc.)
    private val scores = mutableMapOf<String, Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_questions)

        val id = intent.getIntExtra("EXTRA_ID", -1)
        loadQuestions(id)

        // BUSCAR LOS BOTONES Y ASIGNARLES EL CLICK
        val btnYes = findViewById<Button>(R.id.btnYes)
        val btnNo = findViewById<Button>(R.id.btnNo)

        btnYes.setOnClickListener {
            processAnswer(true)
        }

        btnNo.setOnClickListener {
            processAnswer(false)
        }

        showNextQuestion()
    }

    private fun loadQuestions(id: Int) {
        val jsonString = assets.open("cuestionarios.json").bufferedReader().use { it.readText() }
        val listType = object : TypeToken<List<Questionnaire>>() {}.type
        val all = Gson().fromJson<List<Questionnaire>>(jsonString, listType)

        questions = all.find { it.id == id }?.questions ?: emptyList()
    }

    private fun processAnswer(isYes: Boolean) {
        if (isYes) {
            // Si responde SÍ, sumamos un punto al tipo de esa pregunta
            val type = questions[currentIdx].type
            scores[type] = scores.getOrDefault(type, 0) + 1
        }

        // Avanzar al siguiente índice y mostrar la pregunta
        currentIdx++
        showNextQuestion()
    }

    private fun showNextQuestion() {
        if (currentIdx < questions.size) {
            findViewById<TextView>(R.id.txtQuestion).text = questions[currentIdx].text
        } else {
            val winner = scores.maxByOrNull { it.value }?.key ?: "No determinado"

            // Obtener el ID del cuestionario actual para saber de qué tipo es
            val questionnaireId = intent.getIntExtra("EXTRA_ID", -1)

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("EXTRA_RESULT", winner)
            intent.putExtra("EXTRA_ID", questionnaireId) // Enviamos el ID del cuestionario
            startActivity(intent)
            finish()
        }
    }
}