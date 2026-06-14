package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppOutlinedButton
import me.aydgn.direksiyonakademi.app.ui.AppScoreCircle
import me.aydgn.direksiyonakademi.app.ui.AppStatCard

@Composable
fun PracticeResultScreen(
    correct: Int,
    wrong: Int,
    onRetryMistakes: () -> Unit,
    onCategory: () -> Unit,
    onHome: () -> Unit,
) {
    val ext = LocalExtendedColors.current
    val total = correct + wrong
    val score = if (total > 0) (correct * 100) / total else 0
    val passed = score >= 70

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            AppScoreCircle(score = score, passed = passed)
        }

        item {
            Text(
                text = if (passed) "Harika!" else "Pratik Tamamlandi",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (passed) "Basarili bir calisma oldu, devam et!" else "Yanlislarini inceleyerek gelis.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AppStatCard(
                    label = "Dogru",
                    value = "$correct",
                    modifier = Modifier.weight(1f),
                    valueColor = ext.success,
                )
                AppStatCard(
                    label = "Yanlis",
                    value = "$wrong",
                    modifier = Modifier.weight(1f),
                    valueColor = MaterialTheme.colorScheme.error,
                )
            }
        }

        // Achievement badges
        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Kazanilan Rozetler",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    if (passed) {
                        BadgeItem(
                            icon = Icons.Filled.Star,
                            label = "Basarili",
                            color = ext.premium,
                            containerColor = ext.premiumContainer,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    BadgeItem(
                        icon = Icons.Filled.LocalFireDepartment,
                        label = "2 Gun Seri",
                        color = ext.premium,
                        containerColor = ext.premiumContainer,
                        modifier = Modifier.weight(1f),
                    )
                    BadgeItem(
                        icon = Icons.Filled.EmojiEvents,
                        label = "$total Soru",
                        color = MaterialTheme.colorScheme.primary,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (wrong > 0) {
                    AppButton(text = "Hatalari Tekrar Coz", onClick = onRetryMistakes, modifier = Modifier.fillMaxWidth())
                }
                AppOutlinedButton(text = "Kategoriye Don", onClick = onCategory, modifier = Modifier.fillMaxWidth())
                AppOutlinedButton(text = "Ana Sayfa", onClick = onHome, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun BadgeItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: androidx.compose.ui.graphics.Color,
    containerColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(containerColor),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(24.dp),
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
        )
    }
}
