package com.example.temperatureconverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTemp = findViewById<EditText>(R.id.editTemp)
        val btnCtoF = findViewById<Button>(R.id.btnCtoF)
        val btnFtoC = findViewById<Button>(R.id.btnFtoC)
        val result = findViewById<TextView>(R.id.textResult)

        btnCtoF.setOnClickListener {
            val c = inputTemp.text.toString().toDouble()
            val f = (c * 9 / 5) + 32
            result.text = f.toString()
        }

        btnFtoC.setOnClickListener {
            val f = inputTemp.text.toString().toDouble()
            val c = (f - 32) * 5 / 9
            result.text = c.toString()
        }
    }
}
