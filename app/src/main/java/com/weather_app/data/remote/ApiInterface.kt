package com.weather_app

import com.weather_app.ApiEndpoints.WEATHER_BY_CITY
import com.weather_app.data.model.WeatherResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Url
import retrofit2.http.Headers

interface ApiInterface {
    @Headers(
        "X-RapidAPI-Key: ${ApiEndpoints.API_KEY}",
        "X-RapidAPI-Host: open-weather13.p.rapidapi.com"
    )
    @GET
    fun getWeatherApiData(@Url url: String): Call<WeatherResponse>
}