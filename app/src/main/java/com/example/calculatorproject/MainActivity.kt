package com.example.calculatorproject

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

       //Input fields
        val firstBox = findViewById<EditText>(R.id.inputOne)
        val secondBox = findViewById<EditText>(R.id.inputTwo)

        //Result text
        val answerView = findViewById<TextView>(R.id.resultText)

        //Adding Click actions for buttonn
        setupButton(R.id.addBtn, "+", firstBox, secondBox, answerView)
        setupButton(R.id.subBtn, "-", firstBox, secondBox, answerView)
        setupButton(R.id.mulBtn, "*", firstBox, secondBox, answerView)
        setupButton(R.id.divBtn, "/", firstBox, secondBox, answerView)
    }

    // This will Set click listening for all buttons
    private fun setupButton(
        buttonId: Int,
        sign: String,
        box1: EditText,
        box2: EditText,
        output: TextView
    ) {
        findViewById<Button>(buttonId).setOnClickListener {
            performCalculation(sign, box1, box2, output)
        }
    }

    // This will perform calcultion
    private fun performCalculation(
        sign: String,
        box1: EditText,
        box2: EditText,
        output: TextView
    ) {
        val n1 = box1.text.toString()
        val n2 = box2.text.toString()

        //If the input is empty, It shows message
        if (n1.isBlank() || n2.isBlank()) {
            showToast("Enter both numbers")
            return
        }

        try {
            val a = n1.toDouble()
            val b = n2.toDouble()

            //This will calculate the results for output
            val result = when (sign) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> if (b == 0.0) {
                    showToast("Cannot divide by zero")
                    return
                } else a / b
                else -> 0.0
            }

            //This will displayy the result
            output.text = "Result: $result"

        } catch (e: Exception) {
            showToast("Invalid number format")
        }
    }

    // This will show message
    private fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
