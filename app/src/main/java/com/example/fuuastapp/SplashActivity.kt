package com.example.fuuastapp

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Fade in animations
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val scaleIn = AnimationUtils.loadAnimation(this, R.anim.scale_in)

        // Logo animation
        findViewById<androidx.cardview.widget.CardView>(
            resources.getIdentifier("cardView", "id", packageName)
        )

        // Animate all views
        val rootView = window.decorView.rootView
        rootView.startAnimation(fadeIn)

        // Navigate to MainActivity after 2.5 seconds
        android.os.Handler(mainLooper).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
            finish()
        }, 2500)
    }
}