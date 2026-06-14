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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppChip
import me.aydgn.direksiyonakademi.app.ui.AppOptionCard
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppTopBar
import me.aydgn.direksiyonakademi.app.viewmodel.PracticeUiState

private val optionLabels = listOf("A", "B", "C", "D")

@Composable
fun PracticeScreen(
    state: PracticeUiState,
    onSelectOption: (Int) -> Unit,
    onConfirmAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onFinish: () -> Unit,
    onBack: () -> Unit,
) {
    val question = state.currentQuestion

    if (state.finished) {
        onFinish()
        return
    }

    if (question == null) return

    val options = listOf(question.optionA, question.optionB, question.optionC, question.optionD)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AppTopBar(
                title = "Soru ${state.currentIndex + 1} / ${state.totalQuestions}",
                onBack = onBack,
            ) {
                AppChip(text = question.categoryId.take(8))
            }
        }

        item { AppProgressBar(progress = state.progress) }

        item {
            Text(
                text = question.questionText,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        itemsIndexed(options) { index, option ->
            AppOptionCard(
                label = optionLabels[index],
                text = option,
                isSelected = state.selectedOption == index,
                isCorrect = if (state.answered) index == question.correctOption.toInt() else null,
                onClick = { onSelectOption(index) },
            )
        }

        if (state.answered && question.explanation.isNotBlank()) {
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
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        item {
            if (!state.answered && state.selectedOption >= 0) {
                AppButton(text = "Cevapla", onClick = onConfirmAnswer, modifier = Modifier.fillMaxWidth())
            } else if (state.answered) {
                AppButton(text = "Sonraki Soru", onClick = onNextQuestion, modifier = Modifier.fillMaxWidth())
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
