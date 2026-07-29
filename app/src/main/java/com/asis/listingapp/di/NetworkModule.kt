package com.asis.listingapp.di

import com.asis.listingapp.data.remote.RickAndMortyApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import android.content.Context
import com.asis.listingapp.data.remote.RetryInterceptor
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.Cache
import java.io.File


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule{

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor{
        return HttpLoggingInterceptor().apply {
            level= HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        retryInterceptor: RetryInterceptor,   // yeni parametre
        cache: Cache                          // yeni parametre
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .cache(cache)                       // ← HTTP cache'i etkinlestir (otomatik calisir)
            .addInterceptor(retryInterceptor)   // ← once 429 retry
            .addInterceptor(loggingInterceptor) // ← sonra logla
            .build()
    }


    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
    ):Retrofit{
        return Retrofit.Builder()
            .baseUrl(RickAndMortyApi.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideRickAndMortyApi(
        retrofit:Retrofit
    ): RickAndMortyApi{
        return retrofit.create(RickAndMortyApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCache(
        @ApplicationContext context: Context
    ): Cache {
        val cacheSize = 10L * 1024 * 1024                    // 10 MB (10 * 1024 * 1024 byte)
        val cacheDir = File(context.cacheDir, "http_cache")  // .../cache/http_cache klasoru
        return Cache(cacheDir, cacheSize)
    }

    @Provides
    @Singleton
    fun provideRetryInterceptor(): RetryInterceptor {
        return RetryInterceptor()
    }
}