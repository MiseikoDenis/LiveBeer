package com.fizitdev.livebeer.data.repository

import android.content.Context
import com.fizitdev.livebeer.domain.repository.ContentRepository
import com.fizitdev.livebeer.R
import javax.inject.Inject

class ContentRepositoryImpl @Inject constructor(
    private val context: Context
) : ContentRepository {

    override fun getContent(key: String): String =
        context.getString(
            when (key) {
                "screen_home" -> R.string.screen_home
                "screen_info" -> R.string.screen_info
                "screen_shop" -> R.string.screen_shop
                "screen_profile" -> R.string.screen_profile
                else -> R.string.screen_home
            }
        )
}
