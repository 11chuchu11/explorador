package com.practica.explorador_este_si.data.retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private lateinit var instance: Retrofit
    fun  getInstance(): Retrofit {

        if (!::instance.isInitialized){
            instance = Retrofit.Builder()
                .baseUrl("https://rickandmortyapi.com/api/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        return instance
    }
}