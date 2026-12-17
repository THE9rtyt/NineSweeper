package com.the9rtyt.ninesweeper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Settings screen that allows the user to change field dimensions and mine count.
 * It calls [onSettingsChanged] whenever a value changes. The values are validated
 * to stay within the allowed ranges.
 */
@Composable
fun SettingsScreen(
    sizeX: Int,
    sizeY: Int,
    mines: Int,
    onSettingsChanged: (Int, Int, Int) -> Unit,
    onClose: () -> Unit,
) {
    // Local state mirrors the incoming values to provide immediate feedback.
    val localSizeX = remember { mutableStateOf(sizeX) }
    val localSizeY = remember { mutableStateOf(sizeY) }
    val localMines = remember { mutableStateOf(mines) }

    // Ensure mines never exceed the maximum possible for the current size.
    val maxMines = (localSizeX.value * localSizeY.value) - 1

    // Whenever a value changes we propagate it.
    fun propagate() {
        onSettingsChanged(localSizeX.value, localSizeY.value, localMines.value)
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp)),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Settings", fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp).weight(.7f))

            Button(onClick = onClose, modifier = Modifier.weight(.3f)) {
                Text("Back", fontSize = 20.sp)
            }
        }

        // Field X
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Field X", modifier = Modifier.weight(1f))
            OutlinedTextField(
                value = localSizeX.value.toString(),
                onValueChange = { text ->
                    val parsed = text.toIntOrNull()
                    if (parsed != null) {
                        val clamped = parsed.coerceIn(2, 99)
                        localSizeX.value = clamped
                        if (localMines.value > maxMines) localMines.value = maxMines
                        propagate()
                    }
                },
                modifier = Modifier.weight(3f),
                singleLine = true
            )
            Text(localSizeX.value.toString(), modifier = Modifier.padding(start = 8.dp))
        }

        // Field Y
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Field Y", modifier = Modifier.weight(1f))
            OutlinedTextField(
                value = localSizeY.value.toString(),
                onValueChange = { text ->
                    val parsed = text.toIntOrNull()
                    if (parsed != null) {
                        val clamped = parsed.coerceIn(2, 99)
                        localSizeY.value = clamped
                        if (localMines.value > maxMines) localMines.value = maxMines
                        propagate()
                    }
                },
                modifier = Modifier.weight(3f),
                singleLine = true
            )
            Text(localSizeY.value.toString(), modifier = Modifier.padding(start = 8.dp))
        }

        // Mines
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mines", modifier = Modifier.weight(1f))
            OutlinedTextField(
                value = localMines.value.toString(),
                onValueChange = { text ->
                    val parsed = text.toIntOrNull()
                    if (parsed != null) {
                        val clamped = parsed.coerceIn(1, maxMines)
                        localMines.value = clamped
                        propagate()
                    }
                },
                modifier = Modifier.weight(3f),
                singleLine = true
            )
            Text(localMines.value.toString(), modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
