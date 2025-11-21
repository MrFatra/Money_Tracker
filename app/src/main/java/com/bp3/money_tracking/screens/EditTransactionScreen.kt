package com.bp3.money_tracking.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.R
import com.bp3.money_tracking.components.*
import com.bp3.money_tracking.ui.theme.*

@Composable
fun EditTransactionScreen(
    onSave: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    var type by remember { mutableStateOf("income") }
    var description by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    val shouldShowSaveDialog = remember { mutableStateOf(false) }
    val shouldShowDeleteDialog = remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    if (shouldShowSaveDialog.value) {
        ConfirmDialog(
            title = "Konfirmasi",
            message = "Apakah Anda yakin ingin melanjutkan?",
            shouldShowDialog = shouldShowSaveDialog,
            onConfirm = onSave
        )
    }

    if (shouldShowDeleteDialog.value) {
        ConfirmDialog(
            title = "Peringatan",
            message = "Apakah Anda yakin ingin menghapus data ini?",
            shouldShowDialog = shouldShowDeleteDialog,
            onConfirm = onSave,
            confirmButtonColor = MaterialTheme.colorScheme.error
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

        Spacer(modifier = Modifier.height(Dimens.S20))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(Dimens.S20))
                .background(surface)
                .border(1.dp, border, RoundedCornerShape(Dimens.S20))
                .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(Dimens.S20)) {

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Tipe Transaksi")

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TypeSelectorButton(
                            label = "Pengeluaran",
                            selected = type == "expense",
                            activeColor = error500,
                            onClick = { type = "expense" },
                            modifier = Modifier.weight(1f)
                        )

                        TypeSelectorButton(
                            label = "Pemasukan",
                            selected = type == "income",
                            activeColor = success500,
                            onClick = { type = "income" },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Keterangan")

                    TextField(
                        value = description,
                        onValueChange = { description = it },
                        placeholderText = "Contoh: Makan siang, Gaji Bulanan",
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Jumlah (Rp)")

                    TextField(
                        value = amount,
                        onValueChange = { amount = it },
                        placeholderText = "Contoh: 100000",
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Kategori")

                    DropdownField(
                        items = listOf("Makanan", "Transportasi", "Belanja", "Hiburan"),
                        selectedItem = category,
                        onItemSelected = { category = it },
                        placeholder = "Pilih Kategori"
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Tanggal")

                    TextField(
                        value = date,
                        onValueChange = { date = it },
                        placeholderText = "11/02/2025",
                    )
                }

                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        OutlinedButton(
                            onClick = onBack,
                            modifier = Modifier.weight(1f),
                            border = BorderStroke(Dimens.S2, border),
                            shape = RoundedCornerShape(Dimens.S10),
                        ) {
                            Icon(painterResource(R.drawable.ic_return), contentDescription = null)
                            Spacer(Modifier.width(Dimens.S5))
                            Text("Kembali")
                        }

                        Button(
                            onClick = {
                                shouldShowSaveDialog.value = true
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(Dimens.S10),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Icon(Icons.Rounded.Save, contentDescription = null)
                            Spacer(Modifier.width(Dimens.S5))
                            Text("Simpan", color = surface)
                        }
                    }

                    Button(
                        onClick = {
                            shouldShowDeleteDialog.value = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(Dimens.S10),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Icon(Icons.Rounded.Delete, contentDescription = null)
                        Spacer(Modifier.width(Dimens.S5))
                        Text("Hapus Transaksi", color = surface)
                    }
                }
            }
        }
    }
}