package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun Input(
    label: String,
    value: String,
    error: String?,
    numberMode: Boolean = false,
    isDecimal: Boolean = false,
    onChange: (String) -> Unit
) {

    val regex = remember(isDecimal) {
        if (isDecimal) Regex("^\\d*\\.?\\d*$")
        else Regex("^\\d*$")
    }

    Column {
        OutlinedTextField(
            value = value,
            onValueChange = { input ->

                if (!numberMode) {
                    onChange(input)
                    return@OutlinedTextField
                }

                if (input.isEmpty() || regex.matches(input)) {
                    onChange(input)
                }
            },
            label = { Text(label) },
            isError = error != null,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = when {
                    numberMode && isDecimal -> KeyboardType.Decimal
                    numberMode -> KeyboardType.Number
                    else -> KeyboardType.Text
                }
            )
        )

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}