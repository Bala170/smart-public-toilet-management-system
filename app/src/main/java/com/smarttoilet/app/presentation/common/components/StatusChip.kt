package com.smarttoilet.app.presentation.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.smarttoilet.app.domain.model.ToiletStatus
import com.smarttoilet.app.presentation.common.theme.*

/**
 * Color-coded chip showing toilet status.
 * GREEN = Clean, YELLOW = Warning, RED = Cleaning Required.
 */
@Composable
fun StatusChip(
    status: ToiletStatus,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor, label) = when (status) {
        ToiletStatus.GREEN -> Triple(StatusGreenLight, StatusGreenDark, "Clean")
        ToiletStatus.YELLOW -> Triple(StatusYellowLight, StatusYellowDark, "Warning")
        ToiletStatus.RED -> Triple(StatusRedLight, StatusRedDark, "Needs Cleaning")
    }

    Text(
        text = label,
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
        color = textColor,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
