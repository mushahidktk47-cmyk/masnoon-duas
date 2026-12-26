package com.masnoonduas.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

private fun strokeIcon(name: String, block: ImageVector.Builder.() -> Unit): ImageVector =
    ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply(block).build()

private fun ImageVector.Builder.linePath(pathData: ImageVector.Builder.() -> Unit) = pathData()

object AppIcons {
    val Sun: ImageVector by lazy {
        strokeIcon("Sun") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Circle
                moveTo(12f, 8f)
                curveTo(9.79f, 8f, 8f, 9.79f, 8f, 12f)
                curveTo(8f, 14.21f, 9.79f, 16f, 12f, 16f)
                curveTo(14.21f, 16f, 16f, 14.21f, 16f, 12f)
                curveTo(16f, 9.79f, 14.21f, 8f, 12f, 8f)
                // Rays
                moveTo(12f, 2f); lineTo(12f, 4.5f)
                moveTo(12f, 19.5f); lineTo(12f, 22f)
                moveTo(2f, 12f); lineTo(4.5f, 12f)
                moveTo(19.5f, 12f); lineTo(22f, 12f)
                moveTo(4.9f, 4.9f); lineTo(6.7f, 6.7f)
                moveTo(17.3f, 17.3f); lineTo(19.1f, 19.1f)
                moveTo(19.1f, 4.9f); lineTo(17.3f, 6.7f)
                moveTo(6.7f, 17.3f); lineTo(4.9f, 19.1f)
            }
        }
    }

    val Moon: ImageVector by lazy {
        strokeIcon("Moon") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(20.2f, 14.6f)
                curveTo(19.1f, 15.1f, 17.9f, 15.4f, 16.6f, 15.4f)
                curveTo(11.8f, 15.4f, 8f, 11.6f, 8f, 6.8f)
                curveTo(8f, 5.5f, 8.3f, 4.3f, 8.8f, 3.2f)
                curveTo(5.4f, 4.5f, 3f, 7.8f, 3f, 11.7f)
                curveTo(3f, 16.8f, 7.2f, 21f, 12.3f, 21f)
                curveTo(16.2f, 21f, 19.5f, 18.6f, 20.8f, 15.2f)
                close()
            }
        }
    }

    val BookOpen: ImageVector by lazy {
        strokeIcon("BookOpen") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 6f)
                curveTo(9.5f, 4.5f, 6.5f, 4.5f, 3f, 5.5f)
                verticalLineTo(18.5f)
                curveTo(6.5f, 17.5f, 9.5f, 17.5f, 12f, 19f)
                curveTo(14.5f, 17.5f, 17.5f, 17.5f, 21f, 18.5f)
                verticalLineTo(5.5f)
                curveTo(17.5f, 4.5f, 14.5f, 4.5f, 12f, 6f)
                moveTo(12f, 6f)
                verticalLineTo(19f)
            }
        }
    }

    val BookmarkOutline: ImageVector by lazy {
        strokeIcon("BookmarkOutline") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(6f, 4f)
                lineTo(18f, 4f)
                lineTo(18f, 20f)
                lineTo(12f, 15.5f)
                lineTo(6f, 20f)
                close()
            }
        }
    }

    val BookmarkFilled: ImageVector by lazy {
        strokeIcon("BookmarkFilled") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6f, 4f)
                lineTo(18f, 4f)
                lineTo(18f, 20f)
                lineTo(12f, 15.5f)
                lineTo(6f, 20f)
                close()
            }
        }
    }

    val History: ImageVector by lazy {
        strokeIcon("History") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(3.5f, 12f)
                curveTo(3.5f, 7.3f, 7.3f, 3.5f, 12f, 3.5f)
                curveTo(16.7f, 3.5f, 20.5f, 7.3f, 20.5f, 12f)
                curveTo(20.5f, 16.7f, 16.7f, 20.5f, 12f, 20.5f)
                curveTo(8.7f, 20.5f, 5.8f, 18.6f, 4.4f, 15.8f)
                moveTo(3.5f, 7.5f); lineTo(3.5f, 12f); lineTo(8f, 12f)
                moveTo(12f, 7.5f); lineTo(12f, 12.2f); lineTo(15.2f, 14f)
            }
        }
    }

    val Copy: ImageVector by lazy {
        strokeIcon("Copy") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(9f, 9f); lineTo(19f, 9f); lineTo(19f, 20f); lineTo(9f, 20f); close()
                moveTo(5f, 15f); lineTo(5f, 4f); lineTo(15f, 4f)
            }
        }
    }

    val Repeat: ImageVector by lazy {
        strokeIcon("Repeat") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 9f); lineTo(19f, 9f)
                moveTo(16f, 6f); lineTo(19f, 9f); lineTo(16f, 12f)
                moveTo(20f, 15f); lineTo(5f, 15f)
                moveTo(8f, 12f); lineTo(5f, 15f); lineTo(8f, 18f)
            }
        }
    }

    val Minus: ImageVector by lazy {
        strokeIcon("Minus") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(5f, 12f); lineTo(19f, 12f)
            }
        }
    }

    val OpenInNew: ImageVector by lazy {
        strokeIcon("OpenInNew") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(14f, 4f); lineTo(20f, 4f); lineTo(20f, 10f)
                moveTo(20f, 4f); lineTo(11f, 13f)
                moveTo(17f, 13f); lineTo(17f, 19f); lineTo(5f, 19f); lineTo(5f, 7f); lineTo(11f, 7f)
            }
        }
    }

    val Shield: ImageVector by lazy {
        strokeIcon("Shield") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3f)
                lineTo(19f, 6f)
                verticalLineTo(11.5f)
                curveTo(19f, 16f, 16f, 19.5f, 12f, 21f)
                curveTo(8f, 19.5f, 5f, 16f, 5f, 11.5f)
                verticalLineTo(6f)
                close()
            }
        }
    }

    val ChevronRight: ImageVector by lazy {
        strokeIcon("ChevronRight") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(9f, 6f); lineTo(15f, 12f); lineTo(9f, 18f)
            }
        }
    }

    val WaterDrop: ImageVector by lazy {
        strokeIcon("WaterDrop") {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(12f, 3.5f)
                curveTo(12f, 3.5f, 6f, 10.2f, 6f, 14.5f)
                curveTo(6f, 17.8f, 8.7f, 20.5f, 12f, 20.5f)
                curveTo(15.3f, 20.5f, 18f, 17.8f, 18f, 14.5f)
                curveTo(18f, 10.2f, 12f, 3.5f, 12f, 3.5f)
                close()
            }
        }
    }
}

fun categoryIcon(iconKey: String): ImageVector = when (iconKey) {
    "wb_sunny", "alarm" -> AppIcons.Sun
    "nights_stay", "bedtime", "dark_mode" -> AppIcons.Moon
    "home", "door_front", "storefront", "mosque" -> Icons.Outlined.Home
    "water_drop", "thunderstorm", "air" -> AppIcons.WaterDrop
    "shield" -> AppIcons.Shield
    "favorite", "family_restroom", "healing", "volunteer_activism", "spa" -> Icons.Outlined.FavoriteBorder
    "menu_book" -> AppIcons.BookOpen
    "payments", "directions_car", "checkroom", "restaurant", "self_improvement" -> Icons.Outlined.Star
    else -> Icons.Outlined.Info
}
