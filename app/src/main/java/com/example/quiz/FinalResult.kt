package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class FinalResult : AppCompatActivity() {
    private lateinit var FinalText: TextView
    private lateinit var backToMenu : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_final_result)

        FinalText = findViewById(R.id.finalResult)
        backToMenu = findViewById(R.id.backBtn)
        val score = intent.getIntExtra("Score",0)
        val playerName = intent.getStringExtra("Name")
        FinalText.text = "Congrats ${playerName}!!! Your Final Score is ${score}"

        backToMenu.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}