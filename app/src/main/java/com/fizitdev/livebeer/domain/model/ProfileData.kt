package com.fizitdev.livebeer.domain.model

data class ProfileData(
    val phone: String,
    val name: String,
    val birthEpochDay: Long,
    val smsNotificationsEnabled: Boolean,
    val loyaltyCode: String?
)
