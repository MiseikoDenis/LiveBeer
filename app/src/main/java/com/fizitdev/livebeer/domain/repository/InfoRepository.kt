package com.fizitdev.livebeer.domain.repository

import com.fizitdev.livebeer.domain.model.InfoItem

interface InfoRepository {

    suspend fun getPromotions(): List<InfoItem>

    suspend fun getNews(): List<InfoItem>
}
