package com.jght.sjrqromx.business.sports.arena_flow_cmp

import android.app.Application
// import com.jght.sjrqromx.business.sports.arena_flow_cmp.di.initKoin
// import org.koin.android.ext.koin.androidContext
// import org.koin.android.ext.koin.androidLogger

class ArenaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Koin initialization will be moved to Phase 4: Dependency Injection
        /*
        initKoin {
            androidLogger()
            androidContext(this@ArenaApplication)
        }
        */
    }
}
