package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var inputName: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val startBtn : Button = findViewById(R.id.StartBtn)
        inputName = findViewById(R.id.etName)


        startBtn.setOnClickListener {

            val name = inputName.text.toString().trim()
            Log.d("dsd",name)
            if(name == ""){
                Toast.makeText(this,"Please Input Your Name", Toast.LENGTH_SHORT).show()
            }else {
                val intent = Intent(this@MainActivity, QuizActivity::class.java)
                    intent.putExtra("Name",name)
                    startActivity(intent)

            }

        }


    }
}