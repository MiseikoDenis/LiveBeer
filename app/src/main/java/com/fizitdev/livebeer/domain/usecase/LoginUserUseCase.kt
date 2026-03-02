package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(phone: String): Boolean {
        val savedPhone = accountRepository.getUserPhone() ?: return false
        if (savedPhone != phone) {
            return false
        }
        val todayEpochDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        accountRepository.setLastLogin(todayEpochDay, isGuest = false)
        return true
    }
}
