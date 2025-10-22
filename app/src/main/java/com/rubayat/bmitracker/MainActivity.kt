package com.rubayat.bmitracker

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rubayat.bmitracker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    private var selectedGender: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var meter = 0.3048

        binding.male.setOnClickListener {
            if (selectedGender != "male") {
                selectedGender = "male"
                binding.male.alpha = 1f      // selected → full opacity
                binding.female.alpha = 0.5f
            }

        }
        binding.female.setOnClickListener {
            if (selectedGender != "female") {
                selectedGender = "female"
                binding.female.alpha = 1f
                binding.male.alpha = 0.5f
            }
        }

                binding.calculatebtn.setOnClickListener {

                    var height = binding.heightEt.text.toString().trim().toDouble() * meter
                    var weight = binding.weightEt.text.toString().trim().toDouble()

                    if (height != null && weight != null) {

                        var bmiResult = weight / (height * height).toDouble()


                        val bmitype = when {
                            bmiResult in 1.00..18.4 -> "Under Weight"
                            bmiResult in 18.5..25.4 -> "Perfect Weight"
                            bmiResult in 25.5..30.00 -> "Over Weight"
                            else -> "Invalid Input"
                        }
                        var intent = Intent(this@MainActivity, result_Activity::class.java)
                        intent.putExtra("Bmi_Score", bmiResult)
                        intent.putExtra("Bmi_Type", bmitype)
                        startActivity(intent)

                    }
                }

            }
        }
