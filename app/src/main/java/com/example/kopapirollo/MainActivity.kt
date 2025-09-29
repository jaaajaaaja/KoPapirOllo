package com.example.kopapirollo

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.random.Random
import android.view.Gravity
import android.view.ViewGroup.LayoutParams


class MainActivity : Activity() {

    private var playerWins = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
            gravity = Gravity.CENTER
            layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT)
        }

        val resultText = TextView(this).apply {
            textSize = 20f
            text = "Válassz egy gombot!"
        }


        val winCounter = TextView(this).apply {
            textSize = 18f
            text = "Győzelmeid: $playerWins"
        }


        val rockButton = Button(this).apply { text = "Kő" }
        val paperButton = Button(this).apply { text = "Papír" }
        val scissorsButton = Button(this).apply { text = "Olló" }


        layout.apply {
            addView(resultText)
            addView(winCounter)
            addView(rockButton)
            addView(paperButton)
            addView(scissorsButton)
        }


        setContentView(layout)


        rockButton.setOnClickListener { playGame("Kő", resultText, winCounter, layout) }
        paperButton.setOnClickListener { playGame("Papír", resultText, winCounter, layout) }
        scissorsButton.setOnClickListener { playGame("Olló", resultText, winCounter, layout) }
    }

    private fun playGame(playerChoice: String, resultText: TextView, winCounter: TextView, layout: LinearLayout) {
        val choices = listOf("Kő", "Papír", "Olló")
        val computerChoice = choices[Random.nextInt(choices.size)]

        val result = when {
            playerChoice == computerChoice -> {
                layout.setBackgroundColor(Color.LTGRAY)
                "Döntetlen!"
            }
            (playerChoice == "Kő" && computerChoice == "Olló") ||
                    (playerChoice == "Papír" && computerChoice == "Kő") ||
                    (playerChoice == "Olló" && computerChoice == "Papír") -> {
                playerWins++
                layout.setBackgroundColor(Color.GREEN)
                "Nyertél!"
            }
            else -> {
                layout.setBackgroundColor(Color.RED)
                "Vesztettél!"
            }
        }

        resultText.text = "Te választottál: $playerChoice\nGép választott: $computerChoice\nEredmény: $result"
        winCounter.text = "Győzelmeid: $playerWins"
    }
}