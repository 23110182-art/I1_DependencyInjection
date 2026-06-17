package com.example.weatherapp

import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val engine: WeatherEngine
) {
    fun getWeather(): String = "Thời tiết hiện tại: ${engine.getTemperature()}"
}