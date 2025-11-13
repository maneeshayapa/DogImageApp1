package com.example.dogimageapp1.network

import com.example.dogimageapp1.model.DogResponse
import retrofit2.http.GET

interface ApiService {
    @GET("breeds/image/random/10")
    suspend fun getDogImages(): DogResponse
}
