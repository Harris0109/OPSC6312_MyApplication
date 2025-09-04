package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CreateBookActivity : AppCompatActivity() {

    private lateinit var bookHandler: BookHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_book)

        // Initialize Retrofit for localhost
        RetrofitClient.init("http://172.21.112.1:8080/") // emulator access
        val api =
            RetrofitClient.createService(ApiService::class.java)
        bookHandler = BookHandler(api)

        val inputTitle = findViewById<EditText>(R.id.inputTitle)
        val inputAuthor =
            findViewById<EditText>(R.id.inputAuthor)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val resultText = findViewById<TextView>(R.id.resultText)

        btnSubmit.setOnClickListener {
            val title = inputTitle.text.toString()
            val author = inputAuthor.text.toString()
            val book = Book(title, author)

            CoroutineScope(Dispatchers.IO).launch {
                val result = bookHandler.createBook(book)

                withContext(Dispatchers.Main) {
                    result.onSuccess {
                        resultText.text = "Created Book:${it.title} by ${it.author}"
                    }
                    result.onFailure { e ->
                        resultText.text = "Failed: ${e.message}"
                    }
                }
            }
        }
    }
}