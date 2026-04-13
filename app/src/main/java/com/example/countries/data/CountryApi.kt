package com.example.countries.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import kotlin.jvm.java

interface CountryApi {
    @GET("v3.1/lang/french")
    suspend fun getCountries(): List<Country>
    companion object{
        fun create(): CountryApi {
            return Retrofit.Builder()
                .baseUrl("https://restcountries.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CountryApi::class.java)

        }
    }

}