package com.bp3.money_tracking.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bp3.money_tracking.ui.theme.Dimens
import com.bp3.money_tracking.ui.theme.border
import com.bp3.money_tracking.ui.theme.formBackground
import com.bp3.money_tracking.ui.theme.secondary
import com.bp3.money_tracking.ui.theme.textForeground

@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholderText: String? = null,
    readOnly: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholderText ?: "", color = textForeground) },
        readOnly = readOnly,
        modifier = modifier.fillMaxWidth(),
        trailingIcon = trailingIcon,
        keyboardOptions = keyboardOptions,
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
