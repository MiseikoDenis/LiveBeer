package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class SetGuestLoginUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke() {
        val todayEpochDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        accountRepository.setLastLogin(todayEpochDay, isGuest = true)
    }
}
