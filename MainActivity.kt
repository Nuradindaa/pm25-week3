package com.example.tugas2 // Sesuaikan dengan nama package Anda

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        val etName = findViewById<EditText>(R.id.etName)
        val btnSayHello = findViewById<Button>(R.id.btnSayHello)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        tvResult.text = ""

        btnSayHello.setOnClickListener {
            val name = etName.text.toString()

            if (name.isNotEmpty()) {
                tvResult.text = "Hello, $name"
            } else {
                tvResult.text = "Please enter a name"
            }
        }
    }
}
