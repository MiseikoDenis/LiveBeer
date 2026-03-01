package com.fizitdev.livebeer.di

import android.app.Application
import com.fizitdev.livebeer.MainActivity
import com.fizitdev.livebeer.presentation.di.ViewModelFactory
import com.squareup.anvil.annotations.MergeComponent
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@MergeComponent(AppScope::class)
interface AppComponent {

    fun inject(activity: MainActivity)

    fun viewModelFactory(): ViewModelFactory

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance application: Application): AppComponent
    }
}
