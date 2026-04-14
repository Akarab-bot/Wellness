package com.example.mambaabel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
        var mInterstitialAd: InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        initialize the mobile app
        MobileAds.initialize(this)
        val adview = findViewById<AdView>(R.id.adview)
        val adrequest = AdRequest.Builder().build()
        adview.loadAd(adrequest)
//        call the load functiom
        loadInterstitialAd()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val healthy_recipe = findViewById<Button>(R.id.healthy_recipes)
        val nutrition = findViewById<Button>(R.id.nutrition_advice)
        val meditation = findViewById<Button>(R.id.meditation)
        val hydrationalert = findViewById<Button>(R.id.hydration_alert)
        val startExercise = findViewById<Button>(R.id.start_exercise)
        val dailyMotivation = findViewById<Button>(R.id.daily_motivation)
        val weeklyGoals = findViewById<Button>(R.id.weekly_goals)
        val checkProgress = findViewById<Button>(R.id.check_progress)
        healthy_recipe.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)
            showIntertistialAd()
        }
        nutrition.setOnClickListener {
            val intent = Intent(this, Nutrition::class.java)
            startActivity(intent)
        }
        meditation.setOnClickListener {
            val intent = Intent(this, Meditation::class.java)
            startActivity(intent)
        }
        hydrationalert.setOnClickListener {
            val intent = Intent(this, Hydrationalert::class.java)
            startActivity(intent)
        }
        startExercise.setOnClickListener {
            val intent = Intent(this, StartExercise::class.java)
            startActivity(intent)
        }
        dailyMotivation.setOnClickListener {
            val intent = Intent(this, DailyMotivation::class.java)
            startActivity(intent)

        }
        weeklyGoals.setOnClickListener {
            val intent = Intent(this, WeeklyGoals::class.java)
            startActivity(intent)
        }
        checkProgress.setOnClickListener {
            val intent = Intent(this, CheckProgress::class.java)
            startActivity(intent)
        }
    }
//        ca-app-pub-3940256099942544/1033173712
//        create a function
fun loadInterstitialAd(){
//    request Ad
    val adrequest= AdRequest.Builder().build()
    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
    adrequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                mInterstitialAd=null
            }
        })
}


//    create the show function
fun showIntertistialAd(){
    if(mInterstitialAd!=null){
        mInterstitialAd?.show(this)
    }
}
    }

