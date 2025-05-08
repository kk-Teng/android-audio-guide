package com.guide.di

import android.content.Context
import android.content.SharedPreferences
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C.AUDIO_CONTENT_TYPE_MUSIC
import androidx.media3.common.C.USAGE_MEDIA
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.datasource.cache.CacheDataSource
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.session.MediaSession
import com.guide.data.local.AuthorizationManager
import com.guide.ui.player.GuideAudioListener
import com.guide.ui.player.GuideAudioNotificationManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object OtherModule {

    @Singleton
    @Provides
    fun providesMediaAttributes(): AudioAttributes =
        AudioAttributes.Builder()
            .setContentType(AUDIO_CONTENT_TYPE_MUSIC)
            .setUsage(USAGE_MEDIA)
            .build()

    @OptIn(UnstableApi::class)
    @Singleton
    @Provides
    fun providesExoPlayer(
        @ApplicationContext context: Context,
        audioAttributes: AudioAttributes
    ): ExoPlayer {
        val databaseProvider = StandaloneDatabaseProvider(context)
        val cache = SimpleCache(
            context.cacheDir,
            LeastRecentlyUsedCacheEvictor(1024 * 1024 * 1024),
            databaseProvider
        )
        val cacheDataSourFactory = CacheDataSource.Factory()
            .setCache(cache)
            .setUpstreamDataSourceFactory(DefaultHttpDataSource.Factory())
        return ExoPlayer.Builder(context)
            .setAudioAttributes(audioAttributes, true)
            .setMediaSourceFactory(
                DefaultMediaSourceFactory(context).setDataSourceFactory(cacheDataSourFactory)
            )
            .build().also { it.repeatMode = Player.REPEAT_MODE_ALL }
    }

    @Singleton
    @Provides
    fun providesMediaSession(
        @ApplicationContext context: Context,
        player: ExoPlayer
    ): MediaSession {
        return MediaSession.Builder(context, player).build()
    }

    @Singleton
    @Provides
    fun providesNotificationManager(
        @ApplicationContext context: Context,
        player: ExoPlayer
    ): GuideAudioNotificationManager = GuideAudioNotificationManager(context, player)

    @Singleton
    @Provides
    fun providesAudioListener(
        exoPlayer: ExoPlayer
    ): GuideAudioListener = GuideAudioListener(exoPlayer)


    @Singleton
    @Provides
    fun providesSharedPreference(
        @ApplicationContext context: Context
    ) = context.getSharedPreferences("com.guide.MainActivity", Context.MODE_PRIVATE)

    @Singleton
    @Provides
    fun providesAuthorizationManager(
        sharedPreferences: SharedPreferences
    ) = AuthorizationManager(sharedPreferences)

}