package com.example.librarywidget.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.librarywidget.ui.theme.BookAmber
import com.example.librarywidget.ui.theme.BookBlue
import com.example.librarywidget.ui.theme.BookLilac
import com.example.librarywidget.ui.theme.BookMint
import com.example.librarywidget.ui.theme.ShelfPrimaryContainer
import com.example.librarywidget.ui.theme.ShelfSecondaryContainer
import com.example.librarywidget.ui.theme.ShelfTertiaryContainer
import com.example.librarywidget.ui.theme.textMuted

data class StudyTip(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val tileColor: Color,
    val tileBgColor: Color
)

@Composable
fun TipsScreen(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme

    val tips = listOf(
        StudyTip(
            title = "Pomodoro Technique",
            description = "Read continuously for 25 minutes, then take a 5-minute break.",
            icon = Icons.Outlined.Timer,
            tileColor = BookAmber,
            tileBgColor = ShelfPrimaryContainer
        ),
        StudyTip(
            title = "Active Recall",
            description = "After completing a chapter, close the book and summarize key takeaways.",
            icon = Icons.Outlined.Psychology,
            tileColor = BookMint,
            tileBgColor = ShelfTertiaryContainer
        ),
        StudyTip(
            title = "Feynman Technique",
            description = "Explain complex concepts in simple language as if teaching a beginner.",
            icon = Icons.Outlined.AutoStories,
            tileColor = BookBlue,
            tileBgColor = ShelfSecondaryContainer
        ),
        StudyTip(
            title = "Spaced Repetition",
            description = "Review key formulas and notes at 1-day, 3-day, and 7-day intervals.",
            icon = Icons.Outlined.Lightbulb,
            tileColor = BookLilac,
            tileBgColor = colorScheme.surfaceContainerHighest
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Study Tips",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = colorScheme.primary),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "TIP OF THE DAY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary.copy(alpha = 0.7f),
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Chunk your reading into bite-sized 15 page sessions.",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary,
                    lineHeight = 26.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Consistent daily micro-reading builds a long-lasting learning habit without cognitive fatigue.",
                    fontSize = 13.sp,
                    color = colorScheme.onPrimary.copy(alpha = 0.85f),
                    lineHeight = 18.sp
                )
            }
        }

        Text(
            text = "Proven Techniques",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onBackground
        )

        tips.forEach { tip ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(tip.tileBgColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = tip.icon,
                            contentDescription = null,
                            tint = tip.tileColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = tip.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tip.description,
                            fontSize = 13.sp,
                            color = colorScheme.textMuted,
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}
