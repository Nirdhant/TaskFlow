package com.example.taskflow

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : AppCompatActivity() {

    private val splashDelayMs = 1500L
    private val handler = Handler(Looper.getMainLooper())
    private val hideSplashRunnable = Runnable { hideSplash() }

    private lateinit var splashView: View
    private lateinit var mainContainer: View

    override fun onCreate(savedInstanceState: Bundle?) {
        // Optional: if you use a LaunchTheme (see step 5), keep it here and then set your normal theme
        // setTheme(R.style.AppTheme)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        window.statusBarColor = Color.TRANSPARENT
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_STABLE)

        val isDarkTheme = when (AppCompatDelegate.getDefaultNightMode()) {
            AppCompatDelegate.MODE_NIGHT_YES -> true
            AppCompatDelegate.MODE_NIGHT_NO -> false
            else -> {
                // Follow system setting
                val currentNightMode = resources.configuration.uiMode and
                        android.content.res.Configuration.UI_MODE_NIGHT_MASK
                currentNightMode == android.content.res.Configuration.UI_MODE_NIGHT_YES
            }
        }
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = !isDarkTheme


        splashView = findViewById(R.id.splash_container)
        mainContainer = findViewById(R.id.main_container)

        // If activity is created for the first time then show the splash
        if (savedInstanceState == null) {
            mainContainer.alpha = 0f
            mainContainer.visibility = View.VISIBLE
            splashView.visibility = View.VISIBLE
            handler.postDelayed(hideSplashRunnable, splashDelayMs)
        } else {
            // activity recreated rotation etc then directly show main UI
            splashView.visibility = View.GONE
            mainContainer.visibility = View.VISIBLE
            mainContainer.alpha = 1f
        }
    }

    private fun hideSplash() {
        splashView.animate()
            .alpha(0f)
            .setDuration(250)
            .withEndAction {
                splashView.visibility = View.GONE
            }
            .start()
        // fade in main
        mainContainer.animate()
            .alpha(1f)
            .setDuration(250)
            .start()
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(hideSplashRunnable)
    }
}
