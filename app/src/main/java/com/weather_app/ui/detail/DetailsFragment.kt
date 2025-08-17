package com.weather_app.ui.detail

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.weather_app.R
import com.weather_app.databinding.FragmentDetailsBinding


class DetailsFragment : Fragment() {
    
    private lateinit var binding: FragmentDetailsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
        displayWeatherDetails()
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun displayWeatherDetails() {
        // TODO: Get weather data from arguments and display detailed information
        // For now, showing placeholder data
        binding.tvCityDetails.text = "City Name"
        binding.tvTemperatureDetails.text = "25°C"
        binding.tvHumidity.text = "Humidity: 60%"
        
        // TODO: Add more weather details like:
        // - Wind speed and direction
        // - Pressure
        // - Visibility
        // - Sunrise/Sunset times
        // - Weather description
    }
}