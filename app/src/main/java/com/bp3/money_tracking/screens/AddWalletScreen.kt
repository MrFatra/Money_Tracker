package com.bp3.money_tracking.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bp3.money_tracking.R
import com.bp3.money_tracking.components.ConfirmDialog
import com.bp3.money_tracking.components.FormField
import com.bp3.money_tracking.components.LabelText
import com.bp3.money_tracking.data.local.entity.WalletEntity
import com.bp3.money_tracking.presentations.wallet.WalletViewModel
import com.bp3.money_tracking.ui.theme.*

@Composable
fun AddWalletScreen(
    onBack: () -> Unit = {},
    walletViewModel: WalletViewModel = hiltViewModel()
) {

    var walletName by remember { mutableStateOf("") }
    var initialBalance by remember { mutableStateOf("") }

    val context = LocalContext.current

    val shouldShowDialog = remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    if (shouldShowDialog.value) {
        ConfirmDialog(
            title = "Konfirmasi",
            message = "Simpan dompet baru?",
            shouldShowDialog = shouldShowDialog,
            onConfirm = {
                if (walletName.isNotBlank() && initialBalance.isNotBlank()) {
                    val newWallet = WalletEntity(
                        name = walletName,
                        balance = initialBalance.toDoubleOrNull() ?: 0.0
                    )
                    walletViewModel.addWallet(newWallet)
                    Toast.makeText(context, "Dompet berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(
                        context,
                        "Silakan isi semua field terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.S15),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimens.S15)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                focusManager.clearFocus()
            }
    ) {

        Spacer(Modifier.height(Dimens.S20))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(Dimens.S20))
                .background(surface)
                .border(1.dp, border, RoundedCornerShape(Dimens.S20))
                .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
        ) {

            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.S20)
            ) {

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Nama Dompet")

                    FormField(
                        value = walletName,
                        onValueChange = { walletName = it },
                        placeholderText = "Contoh: Tunai, Bank, Kartu Kredit"
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Saldo Awal")

                    FormField(
                        value = initialBalance,
                        onValueChange = { initialBalance = it },
                        placeholderText = "Contoh: 100000",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier.weight(1f),
                        border = BorderStroke(Dimens.S2, border),
                        shape = RoundedCornerShape(Dimens.S10)
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_return),
                            contentDescription = null
                        )
                        Spacer(Modifier.width(Dimens.S5))
                        Text("Kembali")
                    }

                    Button(
                        onClick = {
                            if (walletName.isNotBlank() && initialBalance.isNotBlank()) {
                                shouldShowDialog.value = true
                            }
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(Dimens.S10),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null)
                        Spacer(Modifier.width(Dimens.S5))
                        Text("Simpan", color = surface)
                    }
                }
            }
        }
    }
}
