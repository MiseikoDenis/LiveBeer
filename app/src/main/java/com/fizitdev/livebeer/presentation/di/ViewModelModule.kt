package com.fizitdev.livebeer.presentation.di

import androidx.lifecycle.ViewModel
import com.fizitdev.livebeer.di.AppScope
import com.fizitdev.livebeer.presentation.auth.AuthChoiceViewModel
import com.fizitdev.livebeer.presentation.auth.LoginViewModel
import com.fizitdev.livebeer.presentation.auth.RegisterViewModel
import com.fizitdev.livebeer.presentation.home.HomeViewModel
import com.fizitdev.livebeer.presentation.info.InfoViewModel
import com.fizitdev.livebeer.presentation.profile.ProfileViewModel
import com.fizitdev.livebeer.presentation.shop.ShopViewModel
import com.squareup.anvil.annotations.ContributesTo
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
@ContributesTo(AppScope::class)
abstract class ViewModelModule {

    @Binds
    @IntoMap
    @ViewModelKey(AuthChoiceViewModel::class)
    abstract fun bindAuthChoiceViewModel(viewModel: AuthChoiceViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RegisterViewModel::class)
    abstract fun bindRegisterViewModel(viewModel: RegisterViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    abstract fun bindLoginViewModel(viewModel: LoginViewModel): ViewModel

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
