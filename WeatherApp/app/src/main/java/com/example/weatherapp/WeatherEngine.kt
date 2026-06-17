package com.example.weatherapp

class WeatherEngine(val apiKey: String) {
    fun getTemperature(): String = "28°C (Sử dụng API Key: $apiKey)"
}