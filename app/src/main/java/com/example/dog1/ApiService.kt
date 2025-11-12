package com.example.dog1



import retrofit2.http.GET

interface ApiService {

    @GET("breeds/image/random/10")
    suspend fun getDogImages(): DogResponse

}
