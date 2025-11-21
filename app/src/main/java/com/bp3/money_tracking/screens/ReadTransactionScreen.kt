package com.bp3.money_tracking.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.bp3.money_tracking.R
import com.bp3.money_tracking.components.ConfirmDialog
import com.bp3.money_tracking.components.LabelText
import com.bp3.money_tracking.ui.theme.*

@Composable
fun ReadTransactionScreen(
    onBack: () -> Unit = {}
) {
    var type by remember { mutableStateOf("income") }
    var description by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    val focusManager = LocalFocusManager.current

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
                            modifier = Modifier.weight(1f),
                            enabled = false
                        )

                        TypeSelectorButton(
                            label = "Pemasukan",
                            selected = type == "income",
                            activeColor = success500,
                            onClick = { type = "income" },
                            modifier = Modifier.weight(1f),
                            enabled = false
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Keterangan")

                    TextField(
                        value = description,
                        onValueChange = { description = it },
                        placeholderText = "Contoh: Makan siang, Gaji Bulanan",
                        readOnly = true
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Jumlah (Rp)")

                    TextField(
                        value = amount,
                        onValueChange = { amount = it },
                        placeholderText = "Contoh: 100000",
                        readOnly = true
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Kategori")

                    DropdownField(
                        items = listOf("Makanan", "Transportasi", "Belanja", "Hiburan"),
                        selectedItem = category,
                        onItemSelected = { category = it },
                        placeholder = "Pilih Kategori",
                        enabled = false
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    LabelText("Tanggal")

                    TextField(
                        value = date,
                        onValueChange = { date = it },
                        placeholderText = "11/02/2025",
                        readOnly = true
                    )
                }

                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth(),
                    border = BorderStroke(Dimens.S2, border),
                    shape = RoundedCornerShape(Dimens.S10),
                ) {
                    Icon(painterResource(R.drawable.ic_return), contentDescription = null)
                    Spacer(Modifier.width(Dimens.S5))
                    Text("Kembali")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    items: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    placeholder: String? = null,
    enabled: Boolean = true
) {

    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = !expanded }
    ) {

        TextField(
            value = selectedItem,
            onValueChange = { },
            placeholderText = placeholder,
            readOnly = true,
            modifier = Modifier.menuAnchor(),
            trailingIcon = {
                val rotation by animateFloatAsState(
                    targetValue = if (expanded) 180f else 0f,
                    animationSpec = tween(
                        durationMillis = 300,
                        easing = FastOutSlowInEasing
                    )
                )

                Icon(
                    imageVector = Icons.Rounded.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation)
                )
            }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.exposedDropdownSize()
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholderText: String? = null,
    readOnly: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholderText ?: "", color = textForeground) },
        readOnly = readOnly,
        modifier = modifier.fillMaxWidth(),
        trailingIcon = trailingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            cursorColor = secondary,
            unfocusedBorderColor = border,
            unfocusedContainerColor = formBackground,
            focusedBorderColor = border,
            focusedContainerColor = formBackground
        ),
        shape = RoundedCornerShape(Dimens.S12),
    )
}

@Composable
private fun TypeSelectorButton(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    activeColor: Color = Color.Black,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(Dimens.S10),
        border = BorderStroke(if (!selected) Dimens.S2 else 0.dp, border),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) activeColor else Color.White,
            contentColor = if (selected) Color.White else Color.Black,
        ),
        enabled = enabled
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) Color.White else Color.Black
        )
    }
}
