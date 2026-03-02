package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.AccountRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {

    suspend operator fun invoke() {
        accountRepository.clearLastLogin()
    }
}
