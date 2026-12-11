package com.example.laboratory3.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class Status {
    Pending, Active, Done
}

@Composable
fun StatusChip(
    status: String,
    modifier: Modifier = Modifier
) {
    val container = when (status) {
        "Pending" -> MaterialTheme.colorScheme.secondaryContainer
        "Active" -> MaterialTheme.colorScheme.primaryContainer
        "Done" -> MaterialTheme.colorScheme.tertiaryContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Surface(
        color = container,
        contentColor = contentColorFor(container),
        shape = CircleShape,
        modifier = modifier
    ) {
        Text(
            text = status,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 6.dp
            )
        )
    }
}