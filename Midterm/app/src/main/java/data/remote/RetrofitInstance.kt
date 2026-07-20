package data.remote

import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType


object RetrofitInstance {

    private val json = Json {
        ignoreUnknownKeys = true
    }


    private val retrofit = Retrofit.Builder()
        .baseUrl(
            "https://www.themealdb.com/api/json/v1/1/"
        )
        .addConverterFactory(
            json.asConverterFactory(
                "application/json".toMediaType()
            )
        )
        .build()


    val mealApi: MealApi =
        retrofit.create(MealApi::class.java)
}