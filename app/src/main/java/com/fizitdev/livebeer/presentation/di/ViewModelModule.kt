package com.fizitdev.livebeer.presentation.di

import androidx.lifecycle.ViewModel
import com.fizitdev.livebeer.presentation.home.HomeViewModel
import com.fizitdev.livebeer.presentation.info.InfoViewModel
import com.fizitdev.livebeer.presentation.profile.ProfileViewModel
import com.fizitdev.livebeer.presentation.shop.ShopViewModel
import com.squareup.anvil.annotations.ContributesTo
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import com.fizitdev.livebeer.di.AppScope

@Module
@ContributesTo(AppScope::class)
abstract class ViewModelModule {

    @Binds
    @IntoMap
    @ViewModelKey(HomeViewModel::class)
    abstract fun bindHomeViewModel(viewModel: HomeViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(InfoViewModel::class)
    abstract fun bindInfoViewModel(viewModel: InfoViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ShopViewModel::class)
    abstract fun bindShopViewModel(viewModel: ShopViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ProfileViewModel::class)
    abstract fun bindProfileViewModel(viewModel: ProfileViewModel): ViewModel
}
