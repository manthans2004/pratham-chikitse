package com.example.prathamchikitse.ui.steps

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.prathamchikitse.R
import com.example.prathamchikitse.data.model.StepModel
import com.example.prathamchikitse.data.repository.EmergencyRepository
import java.util.Locale

class StepsActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private var isTtsReady = false
    private var isKannada = false

    private lateinit var steps: List<StepModel>
    private lateinit var adapter: StepsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_steps)

        val type = intent.getStringExtra("TYPE") ?: ""

        steps = EmergencyRepository().getSteps(this, type)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        adapter = StepsAdapter(steps, isKannada, type)
        viewPager.adapter = adapter

        tts = TextToSpeech(this, this)

        val btnSpeak = findViewById<Button>(R.id.btnSpeak)
        val btnToggle = findViewById<Button>(R.id.btnToggleLang)

        btnSpeak.setOnClickListener {
            speakSteps()
        }

        btnToggle.setOnClickListener {
            isKannada = !isKannada
            adapter.toggleLanguage(isKannada)

            btnToggle.text = if (isKannada)
                "Switch to English"
            else
                "Switch to Kannada"

            updateTtsLanguage()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsReady = true
            updateTtsLanguage()
        } else {
            Log.e("TTS", "Init failed")
        }
    }

    private fun updateTtsLanguage() {
        val result = if (isKannada) {
            tts.setLanguage(Locale("kn", "IN"))
        } else {
            tts.setLanguage(Locale.ENGLISH)
        }

        isTtsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED

        if (!isTtsReady) {
            Log.e("TTS", "Language not supported")
        }
    }

    private fun speakSteps() {
        if (!isTtsReady) return

        val text = steps.joinToString(". ") {
            if (isKannada) {
                "${it.step_kn}. ಮಾಡಿ: ${it.do_kn}. ಮಾಡಬೇಡಿ: ${it.dont_kn}"
            } else {
                "${it.step_en}. Do: ${it.do_en}. Don't: ${it.dont_en}"
            }
        }

        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "STEP_AUDIO")
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
    }
}