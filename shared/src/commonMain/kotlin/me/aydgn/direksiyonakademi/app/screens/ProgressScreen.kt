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
import androidx.compose.foundation.lazy.items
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
import me.aydgn.direksiyonakademi.app.viewmodel.ProgressUiState

@Composable
fun ProgressScreen(
    state: ProgressUiState,
    onHome: () -> Unit,
    onCategory: () -> Unit,
) {
    val ext = LocalExtendedColors.current
    val accuracyPercent = (state.overallAccuracy * 100).toInt()
    val weeklyData = state.weeklyStats.map { it.questionsAnswered.toFloat() }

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
                AppStatCard(label = "Toplam Soru", value = "${state.totalAnswered}", modifier = Modifier.weight(1f))
                AppStatCard(label = "Dogruluk", value = "%$accuracyPercent", modifier = Modifier.weight(1f))
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppStatCard(
                    label = "Calisma Serisi",
                    value = "${state.streak} gun",
                    modifier = Modifier.weight(1f),
                    valueColor = ext.premium,
                )
                AppStatCard(label = "Deneme", value = "${state.totalExams}", modifier = Modifier.weight(1f))
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Haftalik Aktivite",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(16.dp))
                WeeklyBarChart(data = weeklyData)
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

        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            Text(
                text = "Kategori Ilerlemesi",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold,
            )
        }

        if (state.categoryAccuracies.isNotEmpty()) {
            item {
                AppCard(modifier = Modifier.fillMaxWidth()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        state.categoryAccuracies.forEach { cat ->
                            ScoreRow(cat.categoryId, cat.accuracy)
                        }
                    }
                }
            }
        }

        if (state.examHistory.isNotEmpty()) {
            item {
                AppCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Deneme Sinavi Gecmisi",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        state.examHistory.forEachIndexed { index, exam ->
                            ExamHistoryRow(
                                name = "Deneme ${index + 1}",
                                score = exam.score.toInt(),
                                passed = exam.score >= 70,
                            )
                        }
                    }
                }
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
private fun WeeklyBarChart(data: List<Float>) {
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer

    if (data.isEmpty()) return

    val paddedData = if (data.size < 7) {
        List(7 - data.size) { 0f } + data
    } else {
        data.takeLast(7)
    }
    val maxVal = paddedData.max().coerceAtLeast(1f)
    val todayIndex = paddedData.size - 1

    Canvas(modifier = Modifier.fillMaxWidth().height(100.dp)) {
        val barCount = paddedData.size
        val gap = 12.dp.toPx()
        val totalGaps = (barCount - 1) * gap
        val barWidth = (size.width - totalGaps) / barCount
        val cornerRadius = 4.dp.toPx()

        paddedData.forEachIndexed { index, value ->
            val barHeight = (value / maxVal) * size.height * 0.9f
            val x = index * (barWidth + gap)
            val y = size.height - barHeight.coerceAtLeast(2.dp.toPx())

            drawRoundRect(
                color = if (index == todayIndex) primary else primaryContainer,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight.coerceAtLeast(2.dp.toPx())),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius),
            )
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
