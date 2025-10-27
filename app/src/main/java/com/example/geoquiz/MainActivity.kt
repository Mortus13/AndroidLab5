package com.example.geoquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.geoquiz.ui.theme.GeoQuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeoQuizTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GeoQuiz(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Question(val text: String, val answer: Boolean)

@Composable
fun GeoQuiz(modifier: Modifier = Modifier) {
    val questions = listOf(
        Question("Canberra is the capital of Australia.", true),
        Question("The Pacific Ocean is larger than the Atlantic Ocean.", true),
        Question("The Suez Canal connects the Red Sea and the Indian Ocean.", false),
        Question("The source of the Nile River is in Egypt.", false),
        Question("The Amazon River is the longest river in the Americas.", true),
        Question("Lake Baikal is the world's oldest and deepest freshwater lake.", true)
    )

    var currentIndex by remember { mutableIntStateOf(0) }
    var isAnswered by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }

    val currentQuestion = questions[currentIndex]
    val totalQuestions = questions.size

    fun handleAnswer(userAnswer: Boolean) {
        if (userAnswer == currentQuestion.answer) {
            correctCount++
        }
        isAnswered = true
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (currentIndex < totalQuestions) {
            if (!isAnswered || currentIndex < totalQuestions - 1) {
                Text(
                    text = currentQuestion.text,
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                Text(
                    text = "Правильных ответов: $correctCount из $totalQuestions",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        if (!isAnswered && currentIndex < totalQuestions) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { handleAnswer(true) }) {
                    Text("True")
                }
                Button(onClick = { handleAnswer(false) }) {
                    Text("False")
                }
            }
        }

        if (isAnswered && currentIndex < totalQuestions - 1) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                currentIndex++
                isAnswered = false
            }) {
                Text("Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GeoQuizPreview() {
    GeoQuizTheme {
        GeoQuiz()
    }
}