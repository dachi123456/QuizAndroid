package com.example.quiz.utils

import com.example.quiz.R
import com.example.quiz.model.Question

object Constants {

    fun getQuestions(): MutableList<Question> {
        val questions = mutableListOf<Question>()

        questions.add(
            Question(
                id = 1,
                question = "Which club logo do you see?",
                firstAnswer = "Barcelona",
                secondAnswer = "Benfica",
                thirdAnswer = "Dinamo",
                fourthAnswer = "Real Madrid",
                correctAnswer = 4,
                clubName = "Real Madrid",
                clubImg = R.drawable.real
            )
        )

        questions.add(
            Question(
                id = 2,
                question = "Which club logo do you see?",
                firstAnswer = "Real Madrid",
                secondAnswer = "Chelsea",
                thirdAnswer = "Barcelona",
                fourthAnswer = "Juventus",
                correctAnswer = 3,
                clubName = "Barcelona",
                clubImg = R.drawable.barcelona
            )
        )

        questions.add(
            Question(
                id = 3,
                question = "Which club logo do you see?",
                firstAnswer = "Bayern Munich",
                secondAnswer = "Roma",
                thirdAnswer = "Inter Milan",
                fourthAnswer = "Galatasaray",
                correctAnswer = 1,
                clubName = "Bayern Munich",
                clubImg = R.drawable.bayern
            )
        )

        questions.add(
            Question(
                id = 4,
                question = "Which club logo do you see?",
                firstAnswer = "Club Brugge",
                secondAnswer = "Juventus",
                thirdAnswer = "Inter Milan",
                fourthAnswer = "Getafe",
                correctAnswer = 1,
                clubName = "Club Brugge",
                clubImg = R.drawable.bruge
            )
        )

        questions.add(
            Question(
                id = 5,
                question = "Which club logo do you see?",
                firstAnswer = "Chelsea",
                secondAnswer = "Barcelona",
                thirdAnswer = "Real Madrid",
                fourthAnswer = "Roma",
                correctAnswer = 1,
                clubName = "Chelsea",
                clubImg = R.drawable.chelsea
            )
        )

        questions.add(
            Question(
                id = 6,
                question = "Which club logo do you see?",
                firstAnswer = "Getafe",
                secondAnswer = "Benfica",
                thirdAnswer = "Galatasaray",
                fourthAnswer = "Inter Milan",
                correctAnswer = 3,
                clubName = "Galatasaray",
                clubImg = R.drawable.galatasaray
            )
        )

        questions.add(
            Question(
                id = 7,
                question = "Which club logo do you see?",
                firstAnswer = "Getafe",
                secondAnswer = "Dinamo",
                thirdAnswer = "Roma",
                fourthAnswer = "Bayern Munich",
                correctAnswer = 1,
                clubName = "Getafe",
                clubImg = R.drawable.getafe
            )
        )

        questions.add(
            Question(
                id = 8,
                question = "Which club logo do you see?",
                firstAnswer = "Inter Milan",
                secondAnswer = "Chelsea",
                thirdAnswer = "Juventus",
                fourthAnswer = "Barcelona",
                correctAnswer = 1,
                clubName = "Inter Milan",
                clubImg = R.drawable.inter
            )
        )

        questions.add(
            Question(
                id = 9,
                question = "Which club logo do you see?",
                firstAnswer = "Real Madrid",
                secondAnswer = "Juventus",
                thirdAnswer = "Bayern Munich",
                fourthAnswer = "Club Brugge",
                correctAnswer = 2,
                clubName = "Juventus",
                clubImg = R.drawable.juve
            )
        )

        questions.add(
            Question(
                id = 10,
                question = "Which club logo do you see?",
                firstAnswer = "Roma",
                secondAnswer = "Benfica",
                thirdAnswer = "Chelsea",
                fourthAnswer = "Inter Milan",
                correctAnswer = 1,
                clubName = "Roma",
                clubImg = R.drawable.roma
            )
        )

        return questions
    }
}
