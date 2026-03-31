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

        // 1. Menghubungkan variabel dengan elemen UI di XML
        val etName = findViewById<EditText>(R.id.etName)
        val btnSayHello = findViewById<Button>(R.id.btnSayHello)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        tvResult.text = ""

        // 2. Memberikan aksi ketika tombol diklik
        btnSayHello.setOnClickListener {
            // Mengambil teks dari EditText
            val name = etName.text.toString()

            // Mengecek apakah input tidak kosong
            if (name.isNotEmpty()) {
                // Menampilkan pesan sesuai format tugas
                tvResult.text = "Hello, $name"
            } else {
                // Opsional: Pesan jika input kosong
                tvResult.text = "Please enter a name"
            }
        }
    }
}