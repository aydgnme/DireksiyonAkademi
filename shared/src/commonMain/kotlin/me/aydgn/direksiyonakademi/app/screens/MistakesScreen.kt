package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.repository.MistakeItem
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppEmptyState
import me.aydgn.direksiyonakademi.app.ui.AppStatCard
import me.aydgn.direksiyonakademi.app.ui.AppTopBar
import me.aydgn.direksiyonakademi.app.viewmodel.ProgressUiState

@Composable
fun MistakesScreen(
    state: ProgressUiState,
    onPractice: () -> Unit,
    onHome: () -> Unit,
) {
    val ext = LocalExtendedColors.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { AppTopBar(title = "Hatalarim", onBack = onHome) }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AppStatCard(
                    label = "Aktif Hata",
                    value = "${state.activeMistakes}",
                    modifier = Modifier.weight(1f),
                    valueColor = MaterialTheme.colorScheme.error,
                )
                AppStatCard(
                    label = "Cozulen",
                    value = "${state.resolvedMistakes}",
                    modifier = Modifier.weight(1f),
                    valueColor = ext.success,
                )
            }
        }

        if (state.mistakes.isEmpty()) {
            item {
                AppEmptyState(
                    title = "Henuz hata yok",
                    description = "Soru cozdukce yanlis cevaplarin burada gorunecek.",
                    actionText = "Soru Coz",
                    onAction = onPractice,
                )
            }
        } else {
            items(state.mistakes.take(20)) { mistake ->
                MistakeRow(mistake = mistake)
            }
        }

        if (state.mistakes.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AppButton(text = "Hatalari Tekrar Coz", onClick = onPractice, modifier = Modifier.fillMaxWidth())

                    AppCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            AppChip(text = "Premium", containerColor = ext.premiumContainer, contentColor = ext.premium)
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Akilli Tekrar", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                                Text("Zayif alanlara odaklanan akilli tekrar sistemi", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun MistakeRow(mistake: MistakeItem) {
    AppCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                AppChip(text = mistake.categoryId.take(10))
                Spacer(modifier = Modifier.height(6.dp))
                Text(mistake.questionText, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, maxLines = 2)
            }
            Spacer(modifier = Modifier.width(8.dp))
            AppChip(
                text = "aktif",
                containerColor = MaterialTheme.colorScheme.error.copy(alpha = 0.12f),
                contentColor = MaterialTheme.colorScheme.error,
            )
        }
    }
}
