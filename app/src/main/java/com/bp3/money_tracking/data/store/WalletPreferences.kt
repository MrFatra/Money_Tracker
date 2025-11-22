package com.bp3.money_tracking.data.store

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

object WalletPreferences {
    val SELECTED_WALLET_ID = intPreferencesKey("selected_wallet_id")
}

class SelectedWalletRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {

    val selectedWalletId: Flow<Int?> = dataStore.data.map { prefs ->
        prefs[WalletPreferences.SELECTED_WALLET_ID]
    }

    suspend fun setSelectedWalletId(id: Int) {
        dataStore.edit { prefs ->
            prefs[WalletPreferences.SELECTED_WALLET_ID] = id
        }
    }
}
