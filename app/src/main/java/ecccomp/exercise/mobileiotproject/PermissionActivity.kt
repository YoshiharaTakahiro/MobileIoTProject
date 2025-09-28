package ecccomp.exercise.mobileiotproject

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import ecccomp.exercise.mobileiotproject.api.WeatherApi
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PermissionActivity : AppCompatActivity() {

    private lateinit var getWeatherButton : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_permission)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 天気情報取得ボタン
        getWeatherButton = findViewById(R.id.getWeatherButton)
        getWeatherButton.setOnClickListener {
            fetchWeather(0.0, 0.0)
        }

    }

    private fun fetchWeather(lat: Double, lon: Double) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(WeatherApi::class.java)

        // コルーチンによる非同期処理でAPI呼び出し
        lifecycleScope.launch {
            try {
                // local.propertiesに「WEATHER_API_KEY=自身のAPIキー」を追加してください
                val API_KEY = getString(R.string.weather_api_key)

                Log.d("API_KEY", API_KEY)
                val weatherResponse = api.getWeather(lat, lon, API_KEY)
                Log.d("APIResponse", weatherResponse.toString())

            } catch (e: Exception) {
                Log.e("APIResponse", e.toString())
                Toast.makeText(this@PermissionActivity, "天気情報の取得に失敗しました", Toast.LENGTH_SHORT).show()
            }
        }
    }

}