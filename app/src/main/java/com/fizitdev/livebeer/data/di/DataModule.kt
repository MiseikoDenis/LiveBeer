package com.fizitdev.livebeer.data.di

import com.fizitdev.livebeer.data.repository.AccountRepositoryImpl
import com.fizitdev.livebeer.data.repository.ContentRepositoryImpl
import com.fizitdev.livebeer.data.repository.InfoRepositoryImpl
import com.fizitdev.livebeer.domain.repository.AccountRepository
import com.fizitdev.livebeer.domain.repository.ContentRepository
import com.fizitdev.livebeer.domain.repository.InfoRepository
import com.squareup.anvil.annotations.ContributesTo
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
@ContributesTo(com.fizitdev.livebeer.di.AppScope::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindContentRepository(impl: ContentRepositoryImpl): ContentRepository

    @Binds
    @Singleton
    abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository

    @Binds
    @Singleton
    abstract fun bindInfoRepository(impl: InfoRepositoryImpl): InfoRepository
}
