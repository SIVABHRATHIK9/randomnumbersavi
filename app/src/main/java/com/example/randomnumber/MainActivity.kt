package com.example.randomnumber   // keep your own package name if different

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var minInput: EditText
    private lateinit var maxInput: EditText
    private lateinit var resultText: TextView
    private lateinit var generateBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        minInput = findViewById(R.id.minInput)
        maxInput = findViewById(R.id.maxInput)
        resultText = findViewById(R.id.resultText)
        generateBtn = findViewById(R.id.generateBtn)

        generateBtn.setOnClickListener {
            generateRandomNumber()
        }
    }

    private fun generateRandomNumber() {

        val minStr = minInput.text.toString()
        val maxStr = maxInput.text.toString()

        if (minStr.isEmpty() || maxStr.isEmpty()) {
            Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val min = minStr.toInt()
        val max = maxStr.toInt()

        if (min >= max) {
            Toast.makeText(this, "Max must be greater than Min", Toast.LENGTH_SHORT).show()
            return
        }

        val randomNumber = Random.nextInt(min, max + 1)

        resultText.text = "Result: $randomNumber"
    }
}