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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import me.aydgn.direksiyonakademi.app.theme.LocalExtendedColors
import me.aydgn.direksiyonakademi.app.ui.AppButton
import me.aydgn.direksiyonakademi.app.ui.AppCard
import me.aydgn.direksiyonakademi.app.ui.AppOutlinedButton
import me.aydgn.direksiyonakademi.app.ui.AppProgressBar
import me.aydgn.direksiyonakademi.app.ui.AppStatCard
import me.aydgn.direksiyonakademi.app.ui.AppTopBar
import me.aydgn.direksiyonakademi.app.viewmodel.CategoryDetailUiState

@Composable
fun CategoryDetailScreen(
    state: CategoryDetailUiState,
    onLesson: (Int) -> Unit,
    onPractice: () -> Unit,
    onMistakes: () -> Unit,
    onBack: () -> Unit,
) {
    val accuracyPercent = (state.accuracy * 100).toInt()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            AppTopBar(title = state.categoryTitle, onBack = onBack)
        }

        item {
            AppCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Kategori Ilerlemesi",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(8.dp))
                AppProgressBar(progress = state.accuracy)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${state.answeredCount} / ${state.questionCount} soru cozuldu",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AppStatCard(label = "Cozulen", value = "${state.answeredCount}", modifier = Modifier.weight(1f))
                AppStatCard(label = "Dogruluk", value = "%$accuracyPercent", modifier = Modifier.weight(1f))
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            Text(
                text = "Dersler",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold,
            )
        }

        itemsIndexed(state.lessons) { index, lesson ->
            LessonRow(
                number = index + 1,
                title = lesson,
                completed = false,
                onClick = { onLesson(index + 1) },
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AppButton(text = "Soru Coz", onClick = onPractice, modifier = Modifier.fillMaxWidth())
                AppOutlinedButton(text = "Hatalari Gor", onClick = onMistakes, modifier = Modifier.fillMaxWidth())
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun LessonRow(
    number: Int,
    title: String,
    completed: Boolean,
    onClick: () -> Unit,
) {
    val ext = LocalExtendedColors.current

    AppCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        if (completed) ext.successContainer
                        else MaterialTheme.colorScheme.primaryContainer
                    ),
                contentAlignment = Alignment.Center,
            ) {
                if (completed) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = "Tamamlandi",
                        tint = ext.success,
                        modifier = Modifier.size(18.dp),
                    )
                } else {
                    Text(
                        text = "$number",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = if (completed) "Tamamlandi" else "~5 dk okuma",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (completed) ext.success else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}
