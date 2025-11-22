package com.bp3.money_tracking.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import com.bp3.money_tracking.presentations.category.CategoryViewModel
import com.bp3.money_tracking.presentations.wallet.WalletViewModel
import com.bp3.money_tracking.routes.Route
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.surface

data class FABItem(
    val icon: ImageVector,
    val label: String,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FAB(
    navController: NavController,
    walletViewModel: WalletViewModel = hiltViewModel(),
) {
    val wallets by walletViewModel.wallets.collectAsState()
    val selectedWallet by walletViewModel.selectedWallet.collectAsState()

    var isExpanded by remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }

    val items = listOf(
        FABItem(
            icon = Icons.Filled.AddCard,
            label = "Transaksi Baru",
            onClick = { navController.navigate(Route.ADD_TRANSACTION) }),
        FABItem(
            icon = Icons.Filled.AddBox,
            label = "Kategori Baru",
            onClick = { navController.navigate(Route.ADD_CATEGORY) }),
        FABItem(
            icon = Icons.Filled.Wallet,
            label = "Dompet Baru",
            onClick = { navController.navigate(Route.ADD_WALLET) }),
        FABItem(
            icon = Icons.Filled.Wallet,
            label = "Ganti Dompet",
            onClick = {
                isExpanded = false
                showBottomSheet = true
            })
    )
    val itemCount = items.size

    Column(horizontalAlignment = Alignment.End) {

        items.forEachIndexed { index, item ->

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn(animationSpec = tween(delayMillis = (itemCount - 1 - index) * 80)) +
                        scaleIn(
                            initialScale = 0.4f,
                            animationSpec = tween(delayMillis = (itemCount - 1 - index) * 80)
                        ),
                exit = fadeOut(animationSpec = tween(delayMillis = index * 80)) +
                        scaleOut(
                            targetScale = 0.4f,
                            animationSpec = tween(delayMillis = index * 80)
                        )
            ) {
                ExtendedFloatingActionButton(
                    onClick = item.onClick,
                    containerColor = MaterialTheme.colorScheme.primary,
                    shape = CircleShape,
                    text = { Text(item.label, color = surface) },
                    icon = {
                        Icon(
                            imageVector = item.icon, contentDescription = item.label,
                        )
                    }
                )
            }

            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(16.dp))

        FloatingActionButton(
            onClick = { isExpanded = !isExpanded },
            containerColor = MaterialTheme.colorScheme.primary,
            shape = CircleShape
        ) {
            Icon(
                Icons.Filled.Menu, contentDescription = "Menu",
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            containerColor = MaterialTheme.colorScheme.surface,
        ) {
            // ⭐ Konten Bottom Sheet di sini
            Text(
                "Pilih Dompet",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(Dimens.S16)
            )

            // Contoh daftar dompet
            wallets.forEach { wallet ->
                ListTile(
                    title = wallet.name,
                    subtitle = "Saldo: " + wallet.balance.toString(),
                    isSelected = wallet.id == selectedWallet?.id,
                    onClick = {
                        walletViewModel.setSelectedWallet(wallet)
                        showBottomSheet = false
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun FABPreview(onClick: () -> Unit = {}) {
//    FloatingActionButton(
//        onClick = { onClick() },
//        containerColor = MaterialTheme.colorScheme.primary,
//        shape = CircleShape
//    ) {
//        Icon(Icons.Filled.Add, "Floating action button.")
//    }
//}
