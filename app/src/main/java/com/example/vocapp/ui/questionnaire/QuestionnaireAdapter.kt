package com.example.vocapp.ui.questionnaire

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.vocapp.R
import com.example.vocapp.data.model.Questionnaire
import com.example.vocapp.ui.question.QuestionsActivity

class QuestionnaireAdapter(
    private val list: List<Questionnaire>
) : RecyclerView.Adapter<QuestionnaireAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        val txtQuestionnaireTitle: TextView = view.findViewById(R.id.txtQuestionnaireTitle)
        val txtQuestionnaireDescription: TextView = view.findViewById(R.id.txtQuestionnaireDescription)
        val btnStartQuestionnaire: Button = view.findViewById(R.id.btnStartQuestionnaire)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_questionnaire, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        if (item.id.toLong() == 1L) {
            holder.txtTitle.text = "TEMPERAMENTO"
        } else {
            holder.txtTitle.text = "VOCACIONAL"
        }

        holder.txtQuestionnaireTitle.text = item.title
        holder.txtQuestionnaireDescription.text = item.description

        holder.btnStartQuestionnaire.setOnClickListener {
            val intent = Intent(holder.itemView.context, QuestionsActivity::class.java)
            intent.putExtra("EXTRA_ID", item.id)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = list.size
}