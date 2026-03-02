package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(
        phone: String,
        name: String,
        birthEpochDay: Long
    ) {
        accountRepository.saveUser(phone, name, birthEpochDay)
        val todayEpochDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        accountRepository.setLastLogin(todayEpochDay, isGuest = false)
    }
}
