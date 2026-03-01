package com.fizitdev.livebeer

import android.app.Application
import com.fizitdev.livebeer.di.AppComponent
import com.fizitdev.livebeer.di.DaggerAppComponent

class LiveBeerApplication : Application() {

    val appComponent: AppComponent by lazy {
        DaggerAppComponent.factory().create(this)
    }
}
