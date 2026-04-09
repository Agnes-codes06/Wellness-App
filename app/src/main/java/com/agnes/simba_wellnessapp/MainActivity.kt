package com.agnes.simba_wellnessapp

import android.content.Intent

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.LoadAdError

class MainActivity : AppCompatActivity() {

//    variable to store the interstitial app
    private var mInterstitialAd: InterstitialAd?=null



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        mobile.initialize is preparing the app to load the ad/initialize google ad mob sdk

        MobileAds.initialize(this)

//        to find the adview id from layout
        val adView=findViewById<AdView>(R.id.adView)

//        to request the ad from admob which will be displayed in the app
        val adRequest= AdRequest.Builder().build()

//        this loads the ad(sends request to admob which then returns the ad to the app)
        adView.loadAd(adRequest)

//        call the function to load the ad from server
        loadInterstitialAd()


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
//            show your ad here
            showInterstitialAd()


        }


//        Nutrition intent

        val nutrition=findViewById<Button>(R.id.nutrition)

        nutrition.setOnClickListener {

            val nutritionIntent= Intent(applicationContext, NutritionAdvise::class.java)
            startActivity(nutritionIntent)
            showInterstitialAd()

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

//    function to load our ad from the server

    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    //Show Interstitial ad
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }

}