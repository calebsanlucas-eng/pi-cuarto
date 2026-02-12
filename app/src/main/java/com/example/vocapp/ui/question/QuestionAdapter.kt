package com.example.vocapp.ui.question

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.vocapp.R
import com.example.vocapp.data.model.Question

class QuestionAdapter(
    private val questions: List<Question>
) : RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder>() {

    // Lista para guardar las respuestas localmente
    private val userAnswers = mutableMapOf<Int, String>()

    inner class QuestionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtQuestion: TextView = view.findViewById(R.id.txtQuestion)
        val btnYes: Button = view.findViewById(R.id.btnYes)
        val btnNo: Button = view.findViewById(R.id.btnNo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuestionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_question, parent, false)
        return QuestionViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuestionViewHolder, position: Int) {
        val question = questions[position]
        holder.txtQuestion.text = question.text

        holder.btnYes.setOnClickListener {
            saveAnswerLocal(question.id, "SI", holder)
        }

        holder.btnNo.setOnClickListener {
            saveAnswerLocal(question.id, "NO", holder)
        }
    }

    override fun getItemCount(): Int = questions.size

    // CAMBIO: Ahora guardamos localmente en lugar de usar ApiClient (Retrofit)
    private fun saveAnswerLocal(questionId: Int, value: String, holder: QuestionViewHolder) {
        userAnswers[questionId] = value

        Toast.makeText(
            holder.itemView.context,
            "Respuesta '$value' guardada localmente",
            Toast.LENGTH_SHORT
        ).show()

        // Opcional: Deshabilitar botones después de responder
        holder.btnYes.isEnabled = false
        holder.btnNo.isEnabled = false
    }

    // Función para obtener todas las respuestas al final
    fun getAnswers(): Map<Int, String> = userAnswers
}