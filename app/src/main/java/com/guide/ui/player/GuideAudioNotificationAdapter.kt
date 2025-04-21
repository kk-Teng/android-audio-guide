package com.guide.ui.player

import android.app.PendingIntent
import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.util.Log
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.PlayerNotificationManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.guide.R

// 处理前台service被点击， 前台service内容： 标题，内容介绍，图片

@UnstableApi
class GuideAudioNotificationAdapter(
    private val context: Context,
    private val pendingIntent: PendingIntent
) : PlayerNotificationManager.MediaDescriptionAdapter {


    override fun getCurrentContentTitle(player: Player): CharSequence {
        return player.mediaMetadata.displayTitle ?: "content title"
    }

    override fun createCurrentContentIntent(player: Player): PendingIntent? {
        return pendingIntent
    }

    override fun getCurrentContentText(player: Player): CharSequence? {
        return player.mediaMetadata.displayTitle ?: "content text"
    }

    override fun getCurrentLargeIcon(
        player: Player,
        callback: PlayerNotificationManager.BitmapCallback
    ): Bitmap? {
        Log.d("testing", "getCurrentLargeIcon: ${player.mediaMetadata.artworkUri}")
        Glide.with(context)
            .asBitmap()
            .placeholder(R.drawable.avatar)
            .load(player.mediaMetadata.artworkUri)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .centerCrop()
            .into(
                object : CustomTarget<Bitmap>() {
                    override fun onResourceReady(
                        resource: Bitmap,
                        transition: Transition<in Bitmap>?
                    ) {
                        Log.d("testing", "onResourceReady: ${player.mediaMetadata.artworkUri}")
                        callback.onBitmap(resource)
                    }

                    override fun onLoadCleared(placeholder: Drawable?) = Unit
                }
            )
        return null
    }

}