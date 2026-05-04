package gbcorp.c133.apexnova.pro.di

import gbcorp.c133.apexnova.pro.data.repository.APNVBookingRepository
import gbcorp.c133.apexnova.pro.data.repository.APNVOnboardingRepo
import gbcorp.c133.apexnova.pro.data.repository.APNVServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        APNVOnboardingRepo(
            apnvOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { APNVServiceRepository() }

    single{
        APNVBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}