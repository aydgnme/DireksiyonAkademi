package me.aydgn.direksiyonakademi.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.data.SampleData
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOptionCard
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppTopBar

@Composable
fun PracticeScreen(
    categoryId: String,
    onFinish: (correct: Int, wrong: Int) -> Unit,
    onBack: () -> Unit,
) {
    var selectedOption by remember { mutableStateOf(-1) }
    var answered by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AppTopBar(title = "Soru 1 / 10", onBack = onBack) {
                AppChip(text = "Trafik")
            }
        }

        item { AppProgressBar(progress = 0.1f) }

        item {
            Text(
                text = "Asagidaki trafik isareti ne anlama gelir?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        itemsIndexed(SampleData.practiceOptions) { index, option ->
            AppOptionCard(
                label = SampleData.optionLabels[index],
                text = option,
                isSelected = selectedOption == index,
                isCorrect = if (answered) index == SampleData.practiceCorrectIndex else null,
                onClick = { if (!answered) selectedOption = index }
            )
        }

        if (answered) {
            item {
                AppCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Aciklama",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Duraklamak yasaktir isareti, aracin kisa sureli dahi olsa duraklamasini yasaklar.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        item {
            if (!answered && selectedOption >= 0) {
                AppButton(
                    text = "Cevapla",
                    onClick = { answered = true },
                    modifier = Modifier.fillMaxWidth()
                )
            } else if (answered) {
                AppButton(
                    text = "Sonraki Soru",
                    onClick = { onFinish(7, 3) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
