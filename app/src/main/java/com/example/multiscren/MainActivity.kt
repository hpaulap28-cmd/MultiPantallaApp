package com.example.multiscren

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val locale = Locale(getLanguage(newBase))
        val config = Configuration()
        config.setLocale(locale)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botones para cambiar idioma
        findViewById<Button>(R.id.btnSpanish).setOnClickListener {
            saveLanguage("")
            recreate()
        }

        findViewById<Button>(R.id.btnEnglish).setOnClickListener {
            saveLanguage("en")
            recreate()
        }

        findViewById<Button>(R.id.btnFrench).setOnClickListener {
            saveLanguage("fr")
            recreate()
        }

        findViewById<Button>(R.id.btnGerman).setOnClickListener {
            saveLanguage("de")
            recreate()
        }
    }

    private fun saveLanguage(language: String) {
        val sharedPref = getSharedPreferences("app_prefs", MODE_PRIVATE)
        sharedPref.edit().putString("language", language).apply()
    }

    private fun getLanguage(context: Context): String {
        val sharedPref = context.getSharedPreferences("app_prefs", MODE_PRIVATE)
        return sharedPref.getString("language", "") ?: ""
    }
}