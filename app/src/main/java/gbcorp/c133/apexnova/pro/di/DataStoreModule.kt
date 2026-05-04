package gbcorp.c133.apexnova.pro.di

import gbcorp.c133.apexnova.pro.data.datastore.APNVOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { APNVOnboardingPrefs(androidContext()) }
}