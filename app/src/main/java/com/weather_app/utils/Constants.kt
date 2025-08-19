package com.weather_app.utils

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class Constants {

    companion object {
        // 🌡️ Convert Fahrenheit to Celsius
        fun fahrenheitToCelsius(fahrenheit: Double): Int {
            val celsius = (fahrenheit - 32) * 5.0 / 9.0
            return Math.round(celsius).toInt()
        }

        // 📅 Convert Unix timestamp (seconds) to readable date
        fun toDateString(
            timestamp: Long,
            pattern: String = "dd MMM yyyy, HH:mm:ss",
            timeZone: TimeZone = TimeZone.getDefault()
        ): String {
            val date = Date(timestamp * 1000) // convert seconds -> milliseconds
            val formatter = SimpleDateFormat(pattern, Locale.getDefault())
            formatter.timeZone = timeZone
            val finalData = formatter.format(date)
            Log.i("Readable Time: ", " -- $finalData")
            return finalData
        }

        // 📅 Convert Unix timestamp (seconds) to readable date
        fun toDateString2(
            timestamp: Long,
            pattern: String = "EEEE, MMMM dd",
            timeZone: TimeZone = TimeZone.getDefault()
        ): String {
            val date = Date(timestamp * 1000) // convert seconds -> milliseconds
            val formatter = SimpleDateFormat(pattern, Locale.getDefault())
            formatter.timeZone = timeZone
            val finalData = formatter.format(date)
            Log.i("Readable Time: ", " -- $finalData")
            return finalData
        }
    }
}