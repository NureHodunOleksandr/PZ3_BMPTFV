package com.example.pz3vmp.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.example.pz3vmp.R

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.openDifferenceButton).setOnClickListener {
            open(DifferenceCalculatorActivity::class.java)
        }
        findViewById<Button>(R.id.openGuessButton).setOnClickListener {
            open(GuessNumberActivity::class.java)
        }
        findViewById<Button>(R.id.openAdvancedCalculatorButton).setOnClickListener {
            open(AdvancedCalculatorActivity::class.java)
        }
        findViewById<Button>(R.id.openRomanCalculatorButton).setOnClickListener {
            open(RomanCalculatorActivity::class.java)
        }
    }

    private fun open(activityClass: Class<out Activity>) {
        startActivity(Intent(this, activityClass))
    }
}
