package com.example.tugasakhir.view.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tugasakhir.utils.StokHelper

/**
 * Stok Indicator Badge - Small version for cards
 */
@Composable
fun StokIndicatorBadge(
    stok: Int,
    modifier: Modifier = Modifier,
    showLabel: Boolean = true,
    showIcon: Boolean = true
) {
    val status = StokHelper.getStokStatus(stok)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = status.color.copy(alpha = 0.15f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = status.color
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (showIcon) {
                Icon(
                    imageVector = status.icon,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = status.color
                )
            }

            Text(
                text = "$stok",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = status.color
            )

            if (showLabel) {
                Text(
                    text = status.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = status.color
                )
            }
        }
    }
}

/**
 * Stok Indicator Card - Full version for detail screen
 */
@Composable
fun StokIndicatorCard(
    stok: Int,
    modifier: Modifier = Modifier
) {
    val status = StokHelper.getStokStatus(stok)

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = status.color.copy(alpha = 0.1f)
        ),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = status.color.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = status.color.copy(alpha = 0.2f),
                modifier = Modifier.size(48.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        imageVector = status.icon,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp),
                        tint = status.color
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Status Stok: ${status.label}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = status.color
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = status.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = "$stok",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = status.color
            )
        }
    }
}