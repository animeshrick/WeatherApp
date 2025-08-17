package com.weather_app.ui.home

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.weather_app.ApiEndpoints
import com.weather_app.R
import com.weather_app.data.model.WeatherResponse
import com.weather_app.data.remote.ApiClient
import com.weather_app.databinding.FragmentHomeBinding
import com.weather_app.utils.Constants
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private var currentWeatherData: WeatherResponse? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()

        // Initially hide weather views
        hideWeatherViews()
    }

    private fun setupClickListeners() {
        binding.button.setOnClickListener {
            hideWeatherViews()
            val cityName = binding.etCityInput.text.toString().trim()
            if (cityName.isNotEmpty()) {
                fetchWeatherData(cityName)
            } else {
                Toast.makeText(context, "Please enter a city name", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnDetails.setOnClickListener {
            if (currentWeatherData != null) {
                findNavController().navigate(R.id.action_homeFragment_to_detailsFragment)
            } else {
                Toast.makeText(context, "Please fetch weather data first", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun hideWeatherViews() {
        binding.tvCity.visibility = View.GONE
        binding.tvTemperature.visibility = View.GONE
        binding.time.visibility = View.GONE
        binding.imageView.visibility = View.GONE
        binding.btnDetails.visibility = View.GONE
    }

    private fun showWeatherViews() {
        binding.tvCity.visibility = View.VISIBLE
        binding.tvTemperature.visibility = View.VISIBLE
        binding.time.visibility = View.VISIBLE
//        binding.imageView.visibility = View.VISIBLE
        binding.btnDetails.visibility = View.VISIBLE
    }

    private fun fetchWeatherData(cityName: String) {
        // Show loading state
        binding.button.isEnabled = false
        binding.button.text = "Loading..."

        // API Call
        ApiClient.apiInterface.getWeatherApiData(
            ApiEndpoints.WEATHER_BY_CITY.replace("%", cityName)
        ).enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {


                binding.button.isEnabled = true
                binding.button.text = getString(R.string.get_weather)

                Log.v("onResponse: ", response.body().toString())

                if (response.isSuccessful && response.body() != null) {
                    currentWeatherData = response.body()
                    displayWeatherData(response.body()!!)
                } else {
                    Toast.makeText(context, "Failed to fetch weather data", Toast.LENGTH_SHORT)
                        .show()
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                Log.e("onFailure: ", t.message.toString())

                binding.button.isEnabled = true
                binding.button.text = getString(R.string.get_weather)
                Toast.makeText(context, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun displayWeatherData(weatherData: WeatherResponse) {
        if (weatherData.main != null) {
            val tempInCelsius = Constants.fahrenheitToCelsius(weatherData.main.temp)
            binding.tvTemperature.text = "$tempInCelsius°C"
        } else {
            binding.tvTemperature.text = "N/A"
        }

        binding.tvCity.text = weatherData.name ?: "Unknown City"

        val time: String = Constants.toDateString(weatherData.dt.toLong())

        binding.time.text = time

        showWeatherViews()

        // TODO: Display weather icon based on weather condition
        // binding.imageView.setImageResource(getWeatherIcon(weatherData.weather.firstOrNull()?.icon))
    }
}