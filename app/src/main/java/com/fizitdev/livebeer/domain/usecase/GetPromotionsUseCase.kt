package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.model.InfoItem
import com.fizitdev.livebeer.domain.repository.InfoRepository
import javax.inject.Inject

class GetPromotionsUseCase @Inject constructor(
    private val repository: InfoRepository
) {

    suspend operator fun invoke(): List<InfoItem> {
        return repository.getPromotions()
    }
}
