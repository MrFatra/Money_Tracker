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
import com.bp3.money_tracking.model.TransactionType
import com.bp3.money_tracking.presentations.category.CategoryViewModel
import com.bp3.money_tracking.ui.theme.*

@Composable
fun AddCategoryScreen(
    onSave: () -> Unit = {},
    onBack: () -> Unit = {},
    viewModel: CategoryViewModel = hiltViewModel()
) {

    var categoryName by remember { mutableStateOf("") }
    var type by remember { mutableStateOf<TransactionType?>(null) }

    val context = LocalContext.current

    val shouldShowDialog = remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    if (shouldShowDialog.value) {
        ConfirmDialog(
            title = "Konfirmasi",
            message = "Simpan kategori baru?",
            shouldShowDialog = shouldShowDialog,
            onConfirm = {
                type?.let { nonNullType ->
                    val newCategory = CategoryEntity(
                        name = categoryName,
                        type = nonNullType
                    )
                    viewModel.insertCategory(newCategory)
                    Toast.makeText(context, "Kategori berhasil ditambahkan", Toast.LENGTH_SHORT)
                        .show()
                } ?: run {
                    Toast.makeText(
                        context,
                        "Silakan pilih tipe kategori terlebih dahulu",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                onSave()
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

        // Card utama mirip AddTransactionScreen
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
                    LabelText("Nama Kategori")

                    FormField(
                        value = categoryName,
                        onValueChange = { categoryName = it },
                        placeholderText = "Contoh: Makanan, Transportasi"
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Tipe Kategori")

                    DropdownField(
                        items = TransactionType.entries.map { it.displayName }.toList(),
                        selectedItem = type?.displayName ?: "Pilih Tipe Transaksi",
                        onItemSelected = { selectedName ->
                            type = TransactionType.entries.find { it.displayName == selectedName }
                        },
                        labelMapper = { it }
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
                            if (categoryName.isNotBlank()) {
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
