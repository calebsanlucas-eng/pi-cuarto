package com.example.vocapp.ui.questionnaire

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.vocapp.data.model.Questionnaire
import com.example.vocapp.databinding.ActivityQuestionnaireBinding
// Importaciones necesarias para leer el JSON
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException

class QuestionnaireFragment : Fragment() {

    private var _binding: ActivityQuestionnaireBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = ActivityQuestionnaireBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())

        // Llama a la nueva función para cargar los datos locales
        cargarCuestionariosDesdeJson()
    }

    private fun cargarCuestionariosDesdeJson() {
        try {
            // 1. Abrir y leer el archivo JSON desde la carpeta 'assets'
            val jsonString: String = requireContext().assets.open("cuestionarios.json")
                .bufferedReader()
                .use { it.readText() }

            // 2. Definir el tipo de dato al que queremos convertir el JSON (una lista de Questionnaire)
            val listType = object : TypeToken<List<Questionnaire>>() {}.type

            // 3. Usar Gson para convertir el string JSON a una lista de objetos Kotlin
            val cuestionarios: List<Questionnaire> = Gson().fromJson(jsonString, listType)

            // 4. Asignar la lista al adaptador del RecyclerView
            binding.recycler.adapter = QuestionnaireAdapter(cuestionarios)

        } catch (ioException: IOException) {
            // Manejar el error si el archivo no se encuentra o no se puede leer
            ioException.printStackTrace()
            Toast.makeText(context, "Error al leer los datos locales.", Toast.LENGTH_SHORT).show()
            Log.e("JSON_ERROR", "No se pudo leer el archivo cuestionarios.json", ioException)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
