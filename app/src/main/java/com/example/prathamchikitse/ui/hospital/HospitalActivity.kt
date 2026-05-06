package com.example.prathamchikitse.ui.hospital

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.prathamchikitse.R

class HospitalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospital)

        val hospitals = """
            🏥 City Hospital - 2.5 km
            🏥 Apollo Clinic - 3.1 km
            🏥 Government Hospital - 1.8 km
        """.trimIndent()

        findViewById<TextView>(R.id.textHospitals).text = hospitals
    }
}