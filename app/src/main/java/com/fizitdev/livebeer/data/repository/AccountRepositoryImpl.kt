package com.fizitdev.livebeer.data.repository

import android.content.Context
import android.content.Context.MODE_PRIVATE
import androidx.core.content.edit
import com.fizitdev.livebeer.domain.repository.AccountRepository
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    context: Context
) : AccountRepository {

    private val prefs = context.getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

    override suspend fun getLastLoginEpochDay(): Long? {
        if (!prefs.contains(KEY_LAST_LOGIN_EPOCH_DAY)) {
            return null
        }
        return prefs.getLong(KEY_LAST_LOGIN_EPOCH_DAY, 0L)
    }

    override suspend fun setLastLogin(epochDay: Long, isGuest: Boolean) {
        prefs.edit {
            putLong(KEY_LAST_LOGIN_EPOCH_DAY, epochDay)
                .putBoolean(KEY_LAST_LOGIN_IS_GUEST, isGuest)
        }
    }

    override suspend fun clearLastLogin() {
        prefs.edit {
            remove(KEY_LAST_LOGIN_EPOCH_DAY)
                .remove(KEY_LAST_LOGIN_IS_GUEST)
        }
    }

    override suspend fun saveUser(phone: String, name: String, birthEpochDay: Long) {
        prefs.edit {
            putString(KEY_USER_PHONE, phone)
                .putString(KEY_USER_NAME, name)
                .putLong(KEY_USER_BIRTH_EPOCH_DAY, birthEpochDay)
        }
    }

    override suspend fun getUserPhone(): String? {
        return prefs.getString(KEY_USER_PHONE, null)
    }

    override suspend fun getLastLoginIsGuest(): Boolean? {
        if (!prefs.contains(KEY_LAST_LOGIN_IS_GUEST)) {
            return null
        }
        return prefs.getBoolean(KEY_LAST_LOGIN_IS_GUEST, false)
    }

    override suspend fun getUserName(): String? {
        return prefs.getString(KEY_USER_NAME, null)
    }

    override suspend fun getUserBirthEpochDay(): Long? {
        if (!prefs.contains(KEY_USER_BIRTH_EPOCH_DAY)) {
            return null
        }
        return prefs.getLong(KEY_USER_BIRTH_EPOCH_DAY, 0L)
    }

    override suspend fun deleteUser() {
        prefs.edit {
            remove(KEY_USER_PHONE)
                .remove(KEY_USER_NAME)
                .remove(KEY_USER_BIRTH_EPOCH_DAY)
                .remove(KEY_SMS_NOTIFICATIONS_ENABLED)
                .remove(KEY_USER_LOYALTY_CODE)
        }
    }

    override suspend fun getSmsNotificationsEnabled(): Boolean {
        return prefs.getBoolean(KEY_SMS_NOTIFICATIONS_ENABLED, false)
    }

    override suspend fun setSmsNotificationsEnabled(enabled: Boolean) {
        prefs.edit {
            putBoolean(KEY_SMS_NOTIFICATIONS_ENABLED, enabled)
        }
    }

    override suspend fun setUserLoyaltyCode(code: String) {
        prefs.edit {
            putString(KEY_USER_LOYALTY_CODE, code)
        }
    }

    override suspend fun getUserLoyaltyCode(): String? {
        return prefs.getString(KEY_USER_LOYALTY_CODE, null)
    }

    private companion object {
        const val PREFS_NAME = "account_prefs"
        const val KEY_LAST_LOGIN_EPOCH_DAY = "last_login_epoch_day"
        const val KEY_LAST_LOGIN_IS_GUEST = "last_login_is_guest"
        const val KEY_USER_PHONE = "user_phone"
        const val KEY_USER_NAME = "user_name"
        const val KEY_USER_BIRTH_EPOCH_DAY = "user_birth_epoch_day"
        const val KEY_SMS_NOTIFICATIONS_ENABLED = "sms_notifications_enabled"
        const val KEY_USER_LOYALTY_CODE = "user_loyalty_code"
    }
}
