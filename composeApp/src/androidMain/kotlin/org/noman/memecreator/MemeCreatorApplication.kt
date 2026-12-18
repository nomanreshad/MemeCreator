package org.noman.memecreator

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.noman.memecreator.di.initKoin

class MemeCreatorApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        
        initKoin { 
            androidContext(this@MemeCreatorApplication)
        }
    }
}