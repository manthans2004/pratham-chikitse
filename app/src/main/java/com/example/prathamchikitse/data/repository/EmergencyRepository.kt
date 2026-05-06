package com.example.prathamchikitse.data.repository

import android.content.Context
import com.example.prathamchikitse.data.model.StepModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class EmergencyRepository {

    private fun loadJson(context: Context): Map<String, List<StepModel>> {
        val inputStream = context.resources.openRawResource(
            context.resources.getIdentifier("emergency_data", "raw", context.packageName)
        )

        val json = inputStream.bufferedReader().use { it.readText() }

        val mapType = object : TypeToken<Map<String, List<StepModel>>>() {}.type

        return Gson().fromJson(json, mapType)
    }

    fun getSteps(context: Context, type: String): List<StepModel> {
        return loadJson(context)[type] ?: emptyList()
    }

    fun getAllEmergencies(context: Context): List<String> {
        return loadJson(context).keys.toList()
    }
}