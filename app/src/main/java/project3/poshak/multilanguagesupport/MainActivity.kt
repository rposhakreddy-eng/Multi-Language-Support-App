
package project3.poshak.multilanguagesupport

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Language selection buttons
        val english = findViewById<TextView>(R.id.englishButton)
        val telugu = findViewById<TextView>(R.id.teluguButton)
        val hindi = findViewById<TextView>(R.id.hindiButton)

        // Start button
        val startButton = findViewById<Button>(R.id.startButton)

        // English language
        english.setOnClickListener {
            changeLanguage("en")
        }

        // Telugu language
        telugu.setOnClickListener {
            changeLanguage("te")
        }

        // Hindi language
        hindi.setOnClickListener {
            changeLanguage("hi")
        }

        // Start button action
        startButton.setOnClickListener {
            Toast.makeText(
                this,
                getString(R.string.success_message),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun changeLanguage(language: String) {

        val locale = LocaleListCompat.forLanguageTags(language)

        AppCompatDelegate.setApplicationLocales(locale)

    }
}
