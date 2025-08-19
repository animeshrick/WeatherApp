import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WeatherResponse(
    val base: String?,
    val clouds: Clouds?,
    val cod: Int,
    val coord: Coord?,
    val dt: Int,
    val id: Int,
    val main: Main?,
    val name: String?,
    val sys: Sys?,
    val timezone: Int,
    val visibility: Int,
    val weather: List<Weather>?,
    val wind: Wind?
) : Parcelable

@Parcelize
data class Clouds(val all: Int) : Parcelable

@Parcelize
data class Coord(val lon: Double, val lat: Double) : Parcelable

@Parcelize
data class Main(val temp: Double, val pressure: Int, val humidity: Int) : Parcelable

@Parcelize
data class Sys(val country: String?, val sunrise: Int, val sunset: Int) : Parcelable

@Parcelize
data class Weather(val id: Int, val main: String?, val description: String?, val icon: String?) : Parcelable

@Parcelize
data class Wind(val speed: Double, val deg: Int) : Parcelable
