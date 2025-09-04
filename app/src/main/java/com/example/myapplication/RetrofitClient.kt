package com.example.myapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // private var retrofit: Retrofit = createRetrofit("https://jsonplaceholder.typicode.com/")
    private var retrofit: Retrofit? = null

    //    val api: ApiService
//        get() = retrofit.create(ApiService::class.java)
//
//    fun changeBaseUrl(baseUrl: String) {
//        retrofit = createRetrofit(baseUrl)
//    }
    fun init(baseUrl: String) {
        retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * Create a service of any type (ApiService, UserService,
    etc.)
     */
    fun <T> createService(serviceClass: Class<T>): T {
        checkNotNull(retrofit) {
            "RetrofitClient not initialized.Call init (baseUrl) first ." }
            return retrofit!!.create(serviceClass)
        }
    }