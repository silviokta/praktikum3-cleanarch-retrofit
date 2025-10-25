package edu.unikom.cleanarchretrofit.network

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.unikom.cleanarchretrofit.model.ResponseUser
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    //Ambil list data keseluruhan
    @GET("/api/users")
    suspend fun getListUsers(@Query("page") page: String): ResponseUser
}