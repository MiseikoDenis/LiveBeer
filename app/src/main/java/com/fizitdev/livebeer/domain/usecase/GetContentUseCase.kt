package com.fizitdev.livebeer.domain.usecase

import com.fizitdev.livebeer.domain.repository.ContentRepository
import javax.inject.Inject

class GetContentUseCase @Inject constructor(
    private val repository: ContentRepository
) {

    operator fun invoke(key: String): String = repository.getContent(key)
}
