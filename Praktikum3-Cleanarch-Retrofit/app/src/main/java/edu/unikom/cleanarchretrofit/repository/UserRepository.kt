package edu.unikom.cleanarchretrofit.repository

import edu.unikom.cleanarchretrofit.network.ApiService
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: ApiService
) {
    //menggunakan coroutine
    suspend fun getUsers(page: String) = apiService.getListUsers(page) //3. UserRepository ini bilang: Aku butuh ApiService nih! (balik lagi ke file AppModule)
}
