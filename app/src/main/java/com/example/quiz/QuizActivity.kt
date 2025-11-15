package com.example.quiz

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.quiz.model.Question
import com.example.quiz.utils.Constants


class QuizActivity : AppCompatActivity() {
    private lateinit var logo: ImageView
    private lateinit var  option1 : TextView
    private lateinit var  option2 : TextView
    private lateinit var  option3 : TextView
    private lateinit var  option4 : TextView
    private lateinit var submitOrNext: Button
    private lateinit var questionList : MutableList<Question>
    private var currentPosition = 1
    private var selected = 0
    private var isLocked = false;
    private var userScore = 0
    private var playerName = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        playerName = intent.getStringExtra("Name") ?: "player"

        //initialize components
        logo = findViewById(R.id.Logo)
        option1 = findViewById(R.id.option1)
        option2 = findViewById(R.id.option2)
        option3 = findViewById(R.id.option3)
        option4 = findViewById(R.id.option4)
        submitOrNext = findViewById(R.id.submitOrNext)
        questionList = Constants.getQuestions()

        //set a question
        setQuestions()

        option1.setOnClickListener {
            if(isSubmit() && !isLocked){
                selected = 1
                selectAnswer(selected)
            }
        }
        option2.setOnClickListener {
            if(isSubmit() && !isLocked){
                selected = 2
                selectAnswer(selected)

            }
        }
        option3.setOnClickListener {
            if(isSubmit() && !isLocked){
                selected = 3
                selectAnswer(selected)

            }
        }
        option4.setOnClickListener {
            if(isSubmit() && !isLocked){
                selected = 4
                selectAnswer(selected)

            }
        }

        submitOrNext.setOnClickListener {
            val currentQuestion = questionList[currentPosition - 1]
           if(isSubmit()){
               if(selected == 0){
                   Toast.makeText(this@QuizActivity,"Please choose your answer", Toast.LENGTH_SHORT).show()
                   return@setOnClickListener
               }
               else if (selected == currentQuestion.correctAnswer){
                   checkCorrectAnswer(currentQuestion.correctAnswer)
                   isLocked = true
                   userScore++
               }else{
                   checkWrongAnswer(selected)
                   isLocked = true
               }
               submitOrNext.text = "Next"
           }
           else  goNextQuestion()

        }
    }
    private fun setQuestions(){
        val myQuestion = questionList[currentPosition - 1]
        logo.setImageResource(myQuestion.clubImg)
        option1.setText(myQuestion.firstAnswer)
        option2.setText(myQuestion.secondAnswer)
        option3.setText(myQuestion.thirdAnswer)
        option4.setText(myQuestion.fourthAnswer)
    }
    private fun selectAnswer(select : Int){
        when (select) {
            1 -> {
                option1.setTextColor(getColor(R.color.selected))
                option2.setTextColor(getColor(R.color.textColor))
                option3.setTextColor(getColor(R.color.textColor))
                option4.setTextColor(getColor(R.color.textColor))
            }
            2 -> {
                option2.setTextColor(getColor(R.color.selected))
                option1.setTextColor(getColor(R.color.textColor))
                option3.setTextColor(getColor(R.color.textColor))
                option4.setTextColor(getColor(R.color.textColor))
            }
            3 -> {
                option3.setTextColor(getColor(R.color.selected))
                option1.setTextColor(getColor(R.color.textColor))
                option2.setTextColor(getColor(R.color.textColor))
                option4.setTextColor(getColor(R.color.textColor))
            }
            4 -> {
                option4.setTextColor(getColor(R.color.selected))
                option1.setTextColor(getColor(R.color.textColor))
                option2.setTextColor(getColor(R.color.textColor))
                option3.setTextColor(getColor(R.color.textColor))
            }
        }
    }
    private fun checkCorrectAnswer(condition: Int){
        when(condition){
            1 -> option1.setBackgroundColor(0xFF43A047.toInt())
            2 -> option2.setBackgroundColor(0xFF43A047.toInt())
            3 -> option3.setBackgroundColor(0xFF43A047.toInt())
            4 -> option4.setBackgroundColor(0xFF43A047.toInt())
        }

    }
    private fun checkWrongAnswer(condition: Int){
        when(condition){
            1 -> option1.setBackgroundColor(0xFFE53935.toInt())
            2 -> option2.setBackgroundColor(0xFFE53935.toInt())
            3 -> option3.setBackgroundColor(0xFFE53935.toInt())
            4 -> option4.setBackgroundColor(0xFFE53935.toInt())
        }
    }
    private fun goNextQuestion(){
        currentPosition++
        if (currentPosition > questionList.size) {
            val intent = Intent(this, FinalResult::class.java)

            intent.putExtra("Score",userScore)
            intent.putExtra("Name",playerName)
            startActivity(intent)
//            finish()
            return
        }

        selected = 0
        isLocked = false
        resetOptions()
        setQuestions()
        submitOrNext.text = "Submit"
    }
    private fun resetOptions() {
        option1.setTextColor(getColor(R.color.textColor))
        option2.setTextColor(getColor(R.color.textColor))
        option3.setTextColor(getColor(R.color.textColor))
        option4.setTextColor(getColor(R.color.textColor))

        option1.setBackgroundColor(Color.TRANSPARENT)
        option2.setBackgroundColor(Color.TRANSPARENT)
        option3.setBackgroundColor(Color.TRANSPARENT)
        option4.setBackgroundColor(Color.TRANSPARENT)
    }
    private fun isSubmit(): Boolean {
        return submitOrNext.text.toString().equals("submit", ignoreCase = true)
    }

}