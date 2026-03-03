package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class ShouldSkipAuthUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke(): Boolean {
        val lastEpochDay = accountRepository.getLastLoginEpochDay() ?: return false
        val todayEpochDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        if (lastEpochDay != todayEpochDay) {
            return false
        }
        val isGuest = accountRepository.getLastLoginIsGuest() ?: false
        return !isGuest
    }
}
