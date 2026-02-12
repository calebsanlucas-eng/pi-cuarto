package com.example.vocapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.vocapp.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.vocapp.ui.about.AboutFragment
import com.example.vocapp.ui.questionnaire.QuestionnaireFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            // Configurar el Adaptador del ViewPager
            val adapter = MainPagerAdapter(this)
            binding.viewPager.adapter = adapter

            // Conectar TabLayout con ViewPager
            TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
                tab.text = when (position) {
                    0 -> "Cuestionario"
                    1 -> "Acerca De"
                    else -> "Perfil"
                }
            }.attach()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    class MainPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
        override fun getItemCount(): Int = 2

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> QuestionnaireFragment()
                1 -> AboutFragment() // Cambiado de Fragment() a AboutFragment()
                else -> QuestionnaireFragment()
            }
        }
    }
}