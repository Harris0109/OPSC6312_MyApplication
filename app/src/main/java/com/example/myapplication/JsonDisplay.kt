package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class JsonDisplay : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_json_display)

        val textView = findViewById<TextView>(R.id.txtOutput)
        val jsonString = intent.getStringExtra("post_json")
        textView.text = jsonString ?: "No JSON data received"
    }
}

