package com.example.market.di

import android.content.Context
import android.net.Uri.Builder
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.example.market.Utils.Constants.BASE_URL
import com.example.market.api.API
import com.example.market.api.AuthInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(
        @ApplicationContext context: Context,
        authInterceptor: AuthInterceptor
    ): OkHttpClient {

        return OkHttpClient.Builder()
            // ✅ TIMEOUTS (FIX FOR RENDER COLD START)
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .callTimeout(90, TimeUnit.SECONDS)

            // ✅ Retry if connection fails
            .retryOnConnectionFailure(true)

            // ✅ Auth Header
            .addInterceptor(authInterceptor)

            // ✅ Chucker for debugging
            .addInterceptor(
                ChuckerInterceptor.Builder(context)
                    .collector(ChuckerCollector(context))
                    .maxContentLength(250_000L)
                    .alwaysReadResponseBody(true)
                    .build()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofitBuilder(okHttpClient: OkHttpClient): Retrofit.Builder {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
    }

    @Provides
    @Singleton
    fun provideAPI(retrofitBuilder: Retrofit.Builder): API {
        return retrofitBuilder
            .build()
            .create(API::class.java)
    }
}

//
//
//@Module
//@InstallIn(SingletonComponent::class)
//class NetworkModule {
//
//
//
//
//    @Provides
//    @Singleton
//    fun provideOkHttpClient(@ApplicationContext context: Context, authInterceptor: AuthInterceptor): OkHttpClient {
//        return OkHttpClient.Builder()
//            .addInterceptor(authInterceptor)
//            .addInterceptor(
//
//                ChuckerInterceptor.Builder(context)
//                    .collector(ChuckerCollector(context))
//                    .maxContentLength(250_000L)
//                    .alwaysReadResponseBody(true)
//                    .build()
//
//
//            )
//            .build()
//
//    }
//
//
//    @Singleton
//    @Provides
//    fun providesRetrofitBuilder(okHttpClient: OkHttpClient): Retrofit.Builder{
//        return Retrofit.Builder()
//            .addConverterFactory(GsonConverterFactory.create())
//            .client(okHttpClient)
//            .baseUrl(BASE_URL)
//
//    }
////    @Singleton
////    @Provides
////    fun provideUserAPI(retrofitBuilder: Retrofit.Builder): UserAPI{
////        return retrofitBuilder.build()
////            .create(UserAPI::class.java)
////
////
////    }
//
//    @Singleton
//    @Provides
//    fun provideNoteAPI(retrofitBuilder: Retrofit.Builder, okHttpClient: OkHttpClient):API{
//        return retrofitBuilder
//            .client(okHttpClient)
//            .build().create(API::class.java)
//    }
//}