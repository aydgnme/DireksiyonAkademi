package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOutlinedButton
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppStatCard
import me.aydgn.direksiyonakademi.app.ui.AppTopBar

@Composable
fun ProgressScreen(
    onHome: () -> Unit,
    onCategory: () -> Unit,
) {
    val ext = LocalExtendedColors.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { AppTopBar(title = "Ilerleme") }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppStatCard(label = "Toplam Soru", value = "142", modifier = Modifier.weight(1f))
                AppStatCard(label = "Dogruluk", value = "%76", modifier = Modifier.weight(1f))
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppStatCard(
                    label = "Calisma Serisi",
                    value = "2 gun",
                    modifier = Modifier.weight(1f),
                    valueColor = ext.premium,
                )
                AppStatCard(label = "Deneme", value = "3", modifier = Modifier.weight(1f))
            }
        }

        // Weekly activity bar chart
        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Haftalik Aktivite",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(16.dp))
                WeeklyBarChart()
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    listOf("Pzt", "Sal", "Car", "Per", "Cum", "Cmt", "Paz").forEach { day ->
                        Text(
                            text = day,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Accuracy trend line chart
        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Dogruluk Trendi",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(16.dp))
                AccuracyTrendChart()
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "1. hafta",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "Bu hafta",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            Text(
                text = "Kategori Ilerlemesi",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold,
            )
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ScoreRow("Trafik ve Cevre", 0.80f)
                    ScoreRow("Ilk Yardim", 0.45f)
                    ScoreRow("Motor Teknigi", 0.30f)
                    ScoreRow("Trafik Adabi", 0.65f)
                }
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Deneme Sinavi Gecmisi",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(8.dp))
                ExamHistoryRow("Deneme 1", 62, false)
                Spacer(modifier = Modifier.height(6.dp))
                ExamHistoryRow("Deneme 2", 68, false)
                Spacer(modifier = Modifier.height(6.dp))
                ExamHistoryRow("Deneme 3", 74, true)
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    AppChip(
                        text = "Premium",
                        containerColor = ext.premiumContainer,
                        contentColor = ext.premium,
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Detayli Analiz",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Hazirlik skoru ve detayli istatistikler",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item {
            AppOutlinedButton(
                text = "Kategorilere Git",
                onClick = onCategory,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun WeeklyBarChart() {
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val data = listOf(8f, 12f, 5f, 15f, 20f, 10f, 3f)
    val maxVal = data.max()

    Canvas(modifier = Modifier.fillMaxWidth().height(100.dp)) {
        val barCount = data.size
        val gap = 12.dp.toPx()
        val totalGaps = (barCount - 1) * gap
        val barWidth = (size.width - totalGaps) / barCount
        val cornerRadius = 4.dp.toPx()

        data.forEachIndexed { index, value ->
            val barHeight = (value / maxVal) * size.height * 0.9f
            val x = index * (barWidth + gap)
            val y = size.height - barHeight

            drawRoundRect(
                color = if (index == 4) primary else primaryContainer,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius),
            )
        }
    }
}

@Composable
private fun AccuracyTrendChart() {
    val primary = MaterialTheme.colorScheme.primary
    val primaryLight = primary.copy(alpha = 0.15f)
    val data = listOf(0.55f, 0.60f, 0.58f, 0.65f, 0.68f, 0.72f, 0.76f)

    Canvas(modifier = Modifier.fillMaxWidth().height(80.dp)) {
        val stepX = size.width / (data.size - 1)
        val minY = 0.4f
        val maxY = 1.0f
        val rangeY = maxY - minY

        fun dataToY(value: Float): Float =
            size.height - ((value - minY) / rangeY) * size.height * 0.9f

        val fillPath = Path().apply {
            moveTo(0f, dataToY(data[0]))
            for (i in 1 until data.size) {
                lineTo(i * stepX, dataToY(data[i]))
            }
            lineTo((data.size - 1) * stepX, size.height)
            lineTo(0f, size.height)
            close()
        }
        drawPath(fillPath, primaryLight)

        val linePath = Path().apply {
            moveTo(0f, dataToY(data[0]))
            for (i in 1 until data.size) {
                lineTo(i * stepX, dataToY(data[i]))
            }
        }
        drawPath(linePath, primary, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))

        data.forEachIndexed { i, v ->
            drawCircle(primary, radius = 4.dp.toPx(), center = Offset(i * stepX, dataToY(v)))
        }
    }
}

@Composable
private fun ScoreRow(name: String, score: Float) {
    val ext = LocalExtendedColors.current
    val color = if (score >= 0.7f) ext.success else MaterialTheme.colorScheme.error

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = "%${(score * 100).toInt()}",
                style = MaterialTheme.typography.labelSmall,
                color = color,
                fontWeight = FontWeight.SemiBold,
            )
        }
        AppProgressBar(progress = score, color = color, height = 6.dp)
    }
}

@Composable
private fun ExamHistoryRow(name: String, score: Int, passed: Boolean) {
    val ext = LocalExtendedColors.current
    val color = if (passed) ext.success else MaterialTheme.colorScheme.error

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "%$score",
                style = MaterialTheme.typography.labelLarge,
                color = color,
                fontWeight = FontWeight.SemiBold,
            )
            AppChip(
                text = if (passed) "Gecti" else "Kaldi",
                containerColor = color.copy(alpha = 0.12f),
                contentColor = color,
            )
        }
    }
}
