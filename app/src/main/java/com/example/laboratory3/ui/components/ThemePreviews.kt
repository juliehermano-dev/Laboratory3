
package com.example.laboratory3.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laboratory3.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

// KIT BUTTON PREVIEW
@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton(
                    text = "Filled",
                    onClick = {}
                )

                KitButton(
                    text = "Tonal",
                    onClick = {},
                    style = KitButtonStyle.Tonal
                )

                KitButton(
                    text = "Outlined",
                    onClick = {},
                    style = KitButtonStyle.Outlined
                )
            }
        }
    }
}

// KIT TEXT FIELD NORMAL PREVIEW
@ThemePreviews
@Composable
private fun KitTextFieldNormalPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Full Name"
            )
        }
    }
}

// KIT TEXT FIELD ERROR PREVIEW
@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Full Name",
                errorMessage = "Name is required"
            )
        }
    }
}

// STATUS CHIP PREVIEW
@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Active)
                StatusChip(status = Status.Done)
            }
        }
    }
}

// KIT CARD COLLAPSED PREVIEW
@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Resident Information",
                subtitle = "Personal details of the resident",
                expanded = false,
                onExpandedChange = {},
                details = {
                    Text("Name: Juan Dela Cruz")
                    Text("Age: 25")
                    Text("Address: Cabuyao, Laguna")
                }
            )
        }
    }
}

// KIT CARD EXPANDED PREVIEW
@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Resident Information",
                subtitle = "Personal details of the resident",
                expanded = true,
                onExpandedChange = {},
                details = {
                    Text("Name: Julie Marie Hermano")
                    Text("Age: 25")
                    Text("Address: Cabuyao, Laguna")
                }
            )
        }
    }
}
