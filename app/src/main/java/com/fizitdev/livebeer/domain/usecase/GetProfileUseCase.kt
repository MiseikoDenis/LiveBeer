package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.model.ProfileData
import com.fizitdev.livebeer.domain.repository.AccountRepository
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(): ProfileData? {
        val phone = accountRepository.getUserPhone() ?: return null
        val name = accountRepository.getUserName().orEmpty()
        val birthEpochDay = accountRepository.getUserBirthEpochDay() ?: return null
        val smsEnabled = accountRepository.getSmsNotificationsEnabled()
        val loyaltyCode = accountRepository.getUserLoyaltyCode()
        return ProfileData(
            phone = phone,
            name = name,
            birthEpochDay = birthEpochDay,
            smsNotificationsEnabled = smsEnabled,
            loyaltyCode = loyaltyCode
        )
    }
}
