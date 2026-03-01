package com.fizitdev.livebeer.domain.repository

interface ContentRepository {

    fun getContent(key: String): String
}
