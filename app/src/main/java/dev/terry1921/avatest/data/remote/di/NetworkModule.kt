package dev.terry1921.avatest.data.remote.di

import android.app.Application
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.terry1921.avatest.data.dto.Values
import dev.terry1921.avatest.data.dto.ValuesAdapter
import dev.terry1921.avatest.data.remote.interceptor.MyInterceptor
import dev.terry1921.avatest.data.remote.service.ApiService
import okhttp3.Cache
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    val gson: Gson = GsonBuilder()
        .registerTypeAdapter(
            Values::class.java,
            ValuesAdapter()
        )
        .create()

    @Provides
    @Singleton
    fun provideOkHttp(app: Application): OkHttpClient {
        val cacheSize = (5 * 1024 * 1024).toLong()
        val cache = Cache(app.cacheDir, cacheSize)

        return OkHttpClient.Builder()
            .cache(cache)
            .addInterceptor(MyInterceptor(app.assets))
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl("https://example.com/")
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)

}