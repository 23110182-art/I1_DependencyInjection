package com.example.weatherapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    // Hilt tự động inject ViewModel này
    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvHilt = findViewById<TextView>(R.id.tvHiltResult)
        val tvManual = findViewById<TextView>(R.id.tvManualResult)

        // 1. Sử dụng Hilt DI
        // ViewModel và Repository đã được Hilt tự động kết nối
        tvHilt.text = viewModel.getWeatherData()

        // 2. Demo Manual DI (Khởi tạo thủ công)
        // Đây là cách làm truyền thống: bạn phải tự tạo engine -> tự truyền vào repository
        val manualEngine = WeatherEngine("MANUAL_KEY_456")
        val manualRepository = WeatherRepository(manualEngine)
        
        tvManual.text = manualRepository.getWeather() + " (Khởi tạo bằng tay)"
    }
}