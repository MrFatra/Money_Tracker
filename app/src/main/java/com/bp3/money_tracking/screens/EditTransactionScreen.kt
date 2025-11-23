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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bp3.money_tracking.R
import com.bp3.money_tracking.components.*
import com.bp3.money_tracking.data.local.entity.CategoryEntity
import com.bp3.money_tracking.data.local.entity.TransactionEntity
import com.bp3.money_tracking.model.TransactionType
import com.bp3.money_tracking.presentations.category.CategoryViewModel
import com.bp3.money_tracking.presentations.transaction.TransactionViewModel
import com.bp3.money_tracking.presentations.wallet.WalletViewModel
import com.bp3.money_tracking.ui.theme.*
import com.bp3.money_tracking.utils.formatMillisToDateForm
import com.bp3.money_tracking.utils.parseDateToMillis

@Composable
fun EditTransactionScreen(
    id: String?,
    onSave: () -> Unit = {},
    onBack: () -> Unit = {},
    onDelete: () -> Unit = {},
    transactionViewModel: TransactionViewModel = hiltViewModel(),
    categoryViewModel: CategoryViewModel = hiltViewModel(),
    walletViewModel: WalletViewModel = hiltViewModel()
) {

    LaunchedEffect(id) {
        id?.toIntOrNull()?.let {
            transactionViewModel.loadTransactionById(it)
        }
    }

    val transactionDetail by transactionViewModel.transactionDetail.collectAsState()
    val categoryDetail by categoryViewModel.categoryDetail.collectAsState()
    val categories by categoryViewModel.categories.collectAsState()

    val selectedWallet by walletViewModel.selectedWallet.collectAsState()

    var title by remember { mutableStateOf("") }
    var type by remember { mutableStateOf<TransactionType?>(null) }
    var description by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf<CategoryEntity?>(null) }
    var date by remember { mutableStateOf("") }

    LaunchedEffect(transactionDetail) {
        transactionDetail?.let { tx ->
            title = tx.title
            type = tx.type
            description = tx.description
            amount = tx.amount.toInt().toString()
            date = formatMillisToDateForm(tx.date)

            // Load category dari ID
            tx.categoryId?.let { categoryId ->
                categoryViewModel.loadCategoryById(categoryId)
            }
        }
    }

    LaunchedEffect(categoryDetail) {
        categoryDetail?.let { cat ->
            category = cat
        }
    }

    val shouldShowSaveDialog = remember { mutableStateOf(false) }
    val shouldShowDeleteDialog = remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    if (shouldShowSaveDialog.value) {
        ConfirmDialog(
            title = "Konfirmasi",
            message = "Apakah Anda yakin ingin melanjutkan?",
            shouldShowDialog = shouldShowSaveDialog,
            onConfirm = {
                if (type == null || description.isEmpty() || amount.isEmpty() || category == null) {
                    Toast.makeText(
                        context,
                        "Silakan isi semua data terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    val wallet = selectedWallet
                    if (wallet == null) {
                        Toast.makeText(context, "Pilih dompet terlebih dahulu", Toast.LENGTH_SHORT)
                            .show()
                    } else {
                        val parsedAmount = amount.toDoubleOrNull()
                        val parsedDate = parseDateToMillis(date)

                        if (parsedAmount == null || parsedDate == null) {
                            Toast.makeText(
                                context,
                                "Jumlah atau tanggal tidak valid",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            val updateTransaction = TransactionEntity(
                                id = transactionDetail?.id ?: 0,
                                type = type ?: TransactionType.EXPENSE,
                                amount = parsedAmount,
                                date = parsedDate,
                                categoryId = category?.id,
                                title = title,
                                description = description,
                                walletId = wallet.id
                            )
                            transactionViewModel.updateTransaction(updateTransaction)
                            Toast.makeText(
                                context,
                                "Transaksi berhasil diperbarui",
                                Toast.LENGTH_SHORT
                            ).show()
                            onSave()
                        }
                    }
                }
            }
        )
    }

    if (shouldShowDeleteDialog.value) {
        ConfirmDialog(
            title = "Peringatan",
            message = "Apakah Anda yakin ingin menghapus data ini?",
            shouldShowDialog = shouldShowDeleteDialog,
            onConfirm = {
                transactionDetail?.let {
                    transactionViewModel.deleteTransaction(it)
                    Toast.makeText(
                        context,
                        "Transaksi berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()
                    onDelete()
                }
            },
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
                            selected = type == TransactionType.EXPENSE,
                            activeColor = error500,
                            onClick = { type = TransactionType.EXPENSE },
                            modifier = Modifier.weight(1f)
                        )

                        TypeSelectorButton(
                            label = "Pemasukan",
                            selected = type == TransactionType.INCOME,
                            activeColor = success500,
                            onClick = { type = TransactionType.INCOME },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Judul")

                    FormField(
                        value = title,
                        onValueChange = { title = it },
                        placeholderText = "Contoh: Makan siang, Gaji Bulanan",
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Keterangan")

                    FormField(
                        value = description,
                        onValueChange = { description = it },
                        placeholderText = "Contoh: Makan siang, Gaji Bulanan",
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Jumlah (Rp)")

                    FormField(
                        value = amount,
                        onValueChange = { amount = it },
                        placeholderText = "Contoh: 100000",
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Kategori")

                    DropdownField<CategoryEntity?>(
                        items = categories,
                        selectedItem = category,
                        onItemSelected = { it ->
                            category = it
                            type = it?.type
                        },
                        placeholder = "Pilih Kategori",
                        labelMapper = { it?.name ?: "Pilih Kategori" }
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Tanggal")

                    FormField(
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