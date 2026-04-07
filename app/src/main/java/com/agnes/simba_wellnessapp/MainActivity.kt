package com.agnes.simba_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        finding ids using find view by id from layout
//        create a variable to store the button

        val recipe=findViewById<Button>(R.id.recipes)

//        set onclick listener

        recipe.setOnClickListener {

//            enable intent or navigation

            val recipeIntent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(recipeIntent)


        }


//        Nutrition intent

        val nutrition=findViewById<Button>(R.id.nutrition)

        nutrition.setOnClickListener {

            val nutritionIntent= Intent(applicationContext, NutritionAdvise::class.java)
            startActivity(nutritionIntent)

        }

//        Meditation

        val meditation=findViewById<Button>(R.id.meditation)

        meditation.setOnClickListener {

            val meditationIntent = Intent(applicationContext, Meditation::class.java)
            startActivity(meditationIntent)

        }

//            Hydration

            val hydration=findViewById<Button>(R.id.hydration)

            hydration.setOnClickListener {
                val hydrationIntent= Intent(applicationContext,HydrationAlert::class.java)
                startActivity(hydrationIntent)



            }

//        exercise

        val exercise=findViewById<Button>(R.id.exercise)
        exercise.setOnClickListener {
            val exerciseIntent= Intent(applicationContext, StartExercise ::class.java)
            startActivity(exerciseIntent)
        }


//        motivation

        val motivation=findViewById<Button>(R.id.motivation)
        motivation.setOnClickListener {

            val motivationIntent= Intent(applicationContext, DailyMotivation ::class.java)
            startActivity(motivationIntent)
        }

//            weekly goals
            val weekly=findViewById<Button>(R.id.goals)
            weekly.setOnClickListener {
                val weeklyIntent= Intent(applicationContext, WeeklyGoals ::class.java)
                startActivity(weeklyIntent)

            }


//            check progress

            val progress=findViewById<Button>(R.id.progress)
            progress.setOnClickListener {

                val progressIntent= Intent(applicationContext, CheckProgress ::class.java)
                startActivity(progressIntent)

            }














    }
}