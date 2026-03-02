package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(
        name: String,
        birthEpochDay: Long,
        smsNotificationsEnabled: Boolean
    ) {
        val phone = accountRepository.getUserPhone() ?: return
        accountRepository.saveUser(
            phone = phone,
            name = name,
            birthEpochDay = birthEpochDay
        )
        accountRepository.setSmsNotificationsEnabled(smsNotificationsEnabled)
    }
}
