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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOutlinedButton
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppScoreCircle
import me.aydgn.direksiyonakademi.app.ui.AppStatCard

@Composable
fun ExamResultScreen(
    score: Int,
    correct: Int,
    wrong: Int,
    onMistakes: () -> Unit,
    onRestart: () -> Unit,
    onHome: () -> Unit,
) {
    val ext = LocalExtendedColors.current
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
                text = if (passed) "Tebrikler!" else "Biraz daha calisma gerekiyor",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (passed)
                    "Sinavi basariyla gectin. Yanlislarini inceleyerek kendini gelistirmeye devam et."
                else
                    "Yanlislarini inceleyerek eksik konulara odaklan.",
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
                AppStatCard(label = "Dogru", value = "$correct", modifier = Modifier.weight(1f), valueColor = ext.success)
                AppStatCard(label = "Yanlis", value = "$wrong", modifier = Modifier.weight(1f), valueColor = MaterialTheme.colorScheme.error)
            }
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Kategori Dagilimi",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(12.dp))
                CategoryScoreRow("Trafik Bilgisi", 0.85f)
                Spacer(modifier = Modifier.height(8.dp))
                CategoryScoreRow("Ilk Yardim", 0.65f)
                Spacer(modifier = Modifier.height(8.dp))
                CategoryScoreRow("Motor Teknigi", 0.70f)
                Spacer(modifier = Modifier.height(8.dp))
                CategoryScoreRow("Trafik Adabi", 0.80f)
            }
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AppButton(text = "Yanlislari Incele", onClick = onMistakes, modifier = Modifier.fillMaxWidth())
                AppOutlinedButton(text = "Tekrar Dene", onClick = onRestart, modifier = Modifier.fillMaxWidth())
                AppOutlinedButton(text = "Ana Sayfa", onClick = onHome, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun CategoryScoreRow(name: String, score: Float) {
    val ext = LocalExtendedColors.current
    val color = if (score >= 0.7f) ext.success else MaterialTheme.colorScheme.error

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = name, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = "%${(score * 100).toInt()}", style = MaterialTheme.typography.labelSmall, color = color, fontWeight = FontWeight.SemiBold)
        }
        AppProgressBar(progress = score, color = color, height = 6.dp)
    }
}
