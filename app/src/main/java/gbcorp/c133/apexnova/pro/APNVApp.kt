package gbcorp.c133.apexnova.pro

import android.app.Application
import gbcorp.c133.apexnova.pro.di.dataModule
import gbcorp.c133.apexnova.pro.di.dispatcherModule
import gbcorp.c133.apexnova.pro.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class APNVApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@APNVApp)
            modules(appModules)
        }
    }
}
