package com.fizitdev.livebeer.data.repository

import com.fizitdev.livebeer.domain.model.InfoItem
import com.fizitdev.livebeer.domain.repository.InfoRepository
import javax.inject.Inject

class InfoRepositoryImpl @Inject constructor() : InfoRepository {

    override suspend fun getPromotions(): List<InfoItem> {
        return (1..10).map { index ->
            InfoItem(
                id = "promo_$index",
                title = "Акция $index",
                date = "20.01.2022",
                text = "Описание акции номер $index.",
                imageUrl = null
            )
        }
    }

    override suspend fun getNews(): List<InfoItem> {
        return (1..10).map { index ->
            InfoItem(
                id = "news_$index",
                title = "Новость $index",
                date = "18.01.2022",
                text = "Описание новости номер $index.",
                imageUrl = null
            )
        }
    }
}
