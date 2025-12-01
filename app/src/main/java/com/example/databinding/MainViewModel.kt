package com.example.databinding

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

class MainViewModel(application: Application) : AndroidViewModel(application) {

    // Данные для UI
    val cityNameInput = MutableLiveData<String>("Irkutsk") // Город по умолчанию
    val temperature = MutableLiveData<String>("")
    val description = MutableLiveData<String>("")
    val windSpeed = MutableLiveData<String>("")
    val windDirection = MutableLiveData<Float>(0f) // Угол поворота стрелки
    val iconUrl = MutableLiveData<String>("") // Ссылка на картинку облачности
    val statusMessage = MutableLiveData<String>("Введите город и нажмите кнопку")

    // Получаем API ключ из ресурсов (через контекст Application)
    private val apiKey = getApplication<Application>().getString(R.string.openweathermap_api_key)

    fun onGetWeatherClick() {
        val city = cityNameInput.value?.trim()
        if (city.isNullOrEmpty()) {
            statusMessage.value = "Пожалуйста, введите название города"
            return
        }

        statusMessage.value = "Загрузка..."

        // Запускаем корутину
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val urlString = "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$apiKey&units=metric&lang=ru"

                // Выполняем запрос (как в вашем примере, но безопаснее)
                val response = URL(urlString).readText()

                // Парсим JSON
                val jsonObject = JSONObject(response)

                // Извлекаем данные
                val main = jsonObject.getJSONObject("main")
                val temp = main.getDouble("temp")

                val weatherArray = jsonObject.getJSONArray("weather")
                val weatherItem = weatherArray.getJSONObject(0)
                val desc = weatherItem.getString("description")
                val iconCode = weatherItem.getString("icon")

                val wind = jsonObject.getJSONObject("wind")
                val speed = wind.getDouble("speed")
                val deg = wind.optDouble("deg", 0.0).toFloat()

                // Обновляем UI в главном потоке
                withContext(Dispatchers.Main) {
                    temperature.value = "${String.format("%.1f", temp)}°C"
                    description.value = desc.replaceFirstChar { it.uppercase() }
                    windSpeed.value = "$speed м/с"
                    windDirection.value = deg // Направление ветра для поворота картинки

                    // Формируем URL картинки погоды
                    iconUrl.value = "https://openweathermap.org/img/wn/$iconCode@2x.png"

                    statusMessage.value = "Данные обновлены для: $city"
                }

            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Ошибка: Не удалось найти город или нет интернета"
                    // Очищаем данные при ошибке
                    temperature.value = "--"
                    iconUrl.value = ""
                }
            }
        }
    }
}