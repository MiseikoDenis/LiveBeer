package com.fizitdev.livebeer.domain.repository

interface AccountRepository {

    suspend fun getLastLoginEpochDay(): Long?

    suspend fun setLastLogin(epochDay: Long, isGuest: Boolean)

    suspend fun clearLastLogin()

    suspend fun saveUser(phone: String, name: String, birthEpochDay: Long)

    suspend fun getUserPhone(): String?

    suspend fun getLastLoginIsGuest(): Boolean?
}
