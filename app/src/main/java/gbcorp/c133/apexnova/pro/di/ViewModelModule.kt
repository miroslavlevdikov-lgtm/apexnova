package gbcorp.c133.apexnova.pro.di

import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVBookingViewModel
import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVCheckoutViewModel
import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVOnboardingVM
import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVServiceDetailsViewModel
import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVServiceViewModel
import gbcorp.c133.apexnova.pro.ui.viewmodel.APNVSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        APNVSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        APNVOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        APNVServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        APNVServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        APNVBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        APNVCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}