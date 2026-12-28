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

        // All 7 languages
        val languages = mapOf(
            R.id.englishButton to "en",
            R.id.teluguButton to "te",
            R.id.hindiButton to "hi",
            R.id.tamilButton to "ta",
            R.id.kannadaButton to "kn",
            R.id.malayalamButton to "ml",
            R.id.marathiButton to "mr"
        )
        for ((id, code) in languages) {
            findViewById<TextView>(id).setOnClickListener { changeLanguage(code) }
        }

        findViewById<Button>(R.id.startButton).setOnClickListener {
            Toast.makeText(this, getString(R.string.success_message), Toast.LENGTH_SHORT).show()
        }
    }

    private fun changeLanguage(language: String) {
        val locale = LocaleListCompat.forLanguageTags(language)
        AppCompatDelegate.setApplicationLocales(locale)
    }
}
