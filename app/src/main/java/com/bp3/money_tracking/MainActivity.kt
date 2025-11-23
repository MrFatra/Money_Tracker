package com.bp3.money_tracking

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bp3.money_tracking.components.BottomNavigationBar
import com.bp3.money_tracking.components.FAB
import com.bp3.money_tracking.components.Header
import com.bp3.money_tracking.presentations.wallet.WalletViewModel
import com.bp3.money_tracking.routes.AppNavGraph
import com.bp3.money_tracking.routes.Route
import com.bp3.money_tracking.ui.theme.Money_TrackingTheme
import com.bp3.money_tracking.utils.currencyFormatter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        var keepSplashOnScreen = true
        val delay = 3000L

        installSplashScreen().setKeepOnScreenCondition { keepSplashOnScreen }
        Handler(Looper.getMainLooper()).postDelayed({ keepSplashOnScreen = false }, delay)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Money_TrackingTheme(backgroundColor = MaterialTheme.colorScheme.primary) {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(walletViewModel: WalletViewModel = hiltViewModel()) {

    val selectedWallet by walletViewModel.selectedWallet.collectAsState()

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AnimatedVisibility(
                visible = currentRoute?.isNotBlank() == true,
                enter = slideInVertically(initialOffsetY = { -it }),
                exit = slideOutVertically(targetOffsetY = { -it })
            ) {
                when (currentRoute) {
                    Route.HOME -> Header(title = selectedWallet?.name ?: "-", subtitle = currencyFormatter(selectedWallet?.balance ?: 0.0))
                    Route.FINANCE_SUMMARY -> Header(title = "Ringkasan", subtitle = "Keuangan")
                    Route.ADD_TRANSACTION -> Header(title = "Tambah", subtitle = "Transaksi")
                    Route.EDIT_TRANSACTION -> Header(title = "Edit", subtitle = "Transaksi")
                    Route.ADD_CATEGORY -> Header(title = "Tambah", subtitle = "Kategori")
                    Route.ADD_WALLET -> Header(title = "Tambah", subtitle = "Dompet")
                }
            }
        },
        floatingActionButton = {
            if (currentRoute == Route.HOME) {
                FAB(navController)
            }
        },
        bottomBar = {
            if (currentRoute == Route.HOME || currentRoute == Route.FINANCE_SUMMARY) BottomNavigationBar(
                navController = navController
            )
        }
    ) { innerPadding ->
        AppNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}