package gbcorp.c133.apexnova.pro.data.repository

import gbcorp.c133.apexnova.pro.data.datastore.APNVOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class APNVOnboardingRepo(
    private val apnvOnboardingStoreManager: APNVOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return apnvOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            apnvOnboardingStoreManager.setOnboardedState(state)
        }
    }
}