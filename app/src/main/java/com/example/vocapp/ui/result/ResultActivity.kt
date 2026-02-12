package com.example.vocapp.ui.result

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.vocapp.MainActivity
import com.example.vocapp.R
import com.example.vocapp.data.model.ResultBody
import com.example.vocapp.data.remote.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val result = intent.getStringExtra("EXTRA_RESULT") ?: ""
        val questionnaireId = intent.getLongExtra("EXTRA_ID", -1L)

        val txtLabel = findViewById<TextView>(R.id.txtLabel)
        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnFinish = findViewById<Button>(R.id.btnFinish)

        if (questionnaireId == 1L) {
            txtLabel.text = "Tu temperamento es:"
        } else {
            txtLabel.text = ""
        }

        txtResult.text = result

        btnFinish.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear back stack so user can't go back to results
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Dentro de onCreate de ResultActivity
        val body = ResultBody(
            nombre = "NombreDelUsuario", // Deberías pasarlo por Intent desde el inicio
            tipo = if (questionnaireId == 1L) "Temperamento" else "Vocacional",
            resultado = result
        )

        ApiClient.retrofit.saveFinalResult(body).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                Log.d("DB", "Resultado guardado en PostgreSQL")
            }
            override fun onFailure(call: Call<Void>, t: Throwable) {
                Log.e("DB", "Error al conectar con la API")
            }
        })
    }
}