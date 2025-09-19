package com.example.playerscoreapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var counter1 =0
    var counter2 =0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var counterone = findViewById<TextView>(R.id.Zero1)
        var countertwo = findViewById<TextView>(R.id.Zero2)
        var plus1 = findViewById<Button>(R.id.playerA_plus)
        var minus1 = findViewById<Button>(R.id.playerA_sub)
        var plus2 = findViewById<Button>(R.id.playerA_plus1)
        var minus2 = findViewById<Button>(R.id.playerA_sub1)
        var reset = findViewById<Button>(R.id.reset_button)

        plus1.setOnClickListener(){
            counter1++
            counterone.text = counter1.toString()

        }
        minus1.setOnClickListener(){
            if (counter1>0) {
                counter1--
                counterone.text = counter1.toString()
            }

        }
        plus2.setOnClickListener(){
            counter2++
            countertwo.text = counter2.toString()

        }
        minus2.setOnClickListener(){
            if (counter2>0) {
                counter2--
                countertwo.text = counter2.toString()
            }

        }
        reset.setOnClickListener(){
            counter2 =0
            counter1 =0
            countertwo.text = counter2.toString()
            counterone.text = counter1.toString()

        }



        }
    }
