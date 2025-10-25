package edu.unikom.cleanarchretrofit.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.unikom.cleanarchretrofit.network.ApiService
import edu.unikom.cleanarchretrofit.repository.UserRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        val loggingInterceptor = HttpLoggingInterceptor()
            .setLevel(HttpLoggingInterceptor.Level.BODY)

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        return Retrofit.Builder()
            .baseUrl("https://reqres.in/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideApiRepository(apiService: ApiService): UserRepository =
        UserRepository(apiService) //2. Hilt! tolong kasih aku UserRepository ya! (langsung lihat file UserRepository)

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService { //tetap warna abu2 karena tidak dipanggil secara langsung
        return retrofit.create(ApiService::class.java) //4. Oke Hilt, kalau kamu butuh ApiService, bikinnya dari Retrofit ya! (yang fungsi paling atas, provideRetrofit)
    }
}