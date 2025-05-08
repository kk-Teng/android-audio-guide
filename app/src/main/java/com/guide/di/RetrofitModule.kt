package com.guide.di

import com.guide.BuildConfig
import com.guide.data.local.AuthorizationManager
import com.guide.data.remote.IAudioContentService
import com.guide.data.remote.IUserService
import com.guide.data.remote.inspector.AuthorizationInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RetrofitModule {

    @Provides
    @Singleton
    fun providesAuthorizationInterceptor(
        authorizationManager: AuthorizationManager
    ) = AuthorizationInterceptor(authorizationManager)


    @Provides
    @Singleton
    fun providesRetrofit(
        authorizationInterceptor: AuthorizationInterceptor
    ): Retrofit {
        val client = OkHttpClient.Builder()
            .addInterceptor(authorizationInterceptor)
            .build()
        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providesAudioGuideService(
        retrofit: Retrofit
    ): IAudioContentService {
        return retrofit.create(IAudioContentService::class.java)
    }

    @Provides
    @Singleton
    fun providesUserService(
        retrofit: Retrofit
    ): IUserService = retrofit.create(IUserService::class.java)


}