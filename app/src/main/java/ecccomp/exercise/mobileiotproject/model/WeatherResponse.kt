package ecccomp.exercise.mobileiotproject.model

data class WeatherResponse(
    val weather: List<WeatherDetail>,
    val main: Main,
    val name: String,
)

data class WeatherDetail(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)

data class Main(
    val temp: Double,
    val feels_like: Double,
    val temp_min: Double,
    val temp_max: Double,
    val pressure: Int,
    val humidity: Int
)