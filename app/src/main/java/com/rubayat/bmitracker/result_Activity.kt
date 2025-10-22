package com.rubayat.bmitracker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rubayat.bmitracker.databinding.ActivityResultBinding

class result_Activity : AppCompatActivity() {
    lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bmiScore = intent.getDoubleExtra("Bmi_Score",0.0)
        val bmitype = intent.getStringExtra("Bmi_Type")

        binding.bmiScore.text = "%.2f".format(bmiScore)
        binding.bmiType.text = "$bmitype"

    }
}