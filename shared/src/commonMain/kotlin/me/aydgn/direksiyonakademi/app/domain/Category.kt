package me.aydgn.direksiyonakademi.app.domain

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Category(
    val id: String,
    val title: String,
    val description: String,
    val icon: ImageVector? = null,
    val accentColor: Color = Color.Unspecified,
    val accentContainerColor: Color = Color.Unspecified,
)