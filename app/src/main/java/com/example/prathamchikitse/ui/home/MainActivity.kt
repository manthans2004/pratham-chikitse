package com.example.prathamchikitse.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.prathamchikitse.R
import com.example.prathamchikitse.data.repository.EmergencyRepository
import com.example.prathamchikitse.ui.hospital.HospitalActivity
import com.example.prathamchikitse.ui.steps.StepsActivity

class MainActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: EmergencyAdapter
    private lateinit var emergencies: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recycler = findViewById(R.id.recyclerEmergencies)
        val searchBox = findViewById<EditText>(R.id.searchBox)
        val btnHospital = findViewById<Button>(R.id.btnHospital)

        // Load all emergencies
        emergencies = EmergencyRepository().getAllEmergencies(this)

        // Setup RecyclerView
        recycler.layoutManager = GridLayoutManager(this, 2)
        adapter = EmergencyAdapter(emergencies) { type ->
            openSteps(type)
        }
        recycler.adapter = adapter

        // Search functionality (FIXED)
        searchBox.addTextChangedListener(object : android.text.TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                adapter.filter(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Hospital Button
        btnHospital.setOnClickListener {
            startActivity(Intent(this, HospitalActivity::class.java))
        }
    }

    private fun openSteps(type: String) {
        val intent = Intent(this, StepsActivity::class.java)
        intent.putExtra("TYPE", type)
        startActivity(intent)
    }
}