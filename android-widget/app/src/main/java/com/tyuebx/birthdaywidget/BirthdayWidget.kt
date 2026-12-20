package com.tyuebx.birthdaywidget

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

class BirthdayWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: android.content.Context, id: GlanceId) {
        provideContent {
            val today = LocalDate.now()
            var target = LocalDate.of(today.year, 9, 15)
            if (!today.isBefore(target)) target = target.plusYears(1)
            val remaining = Duration.between(
                LocalDateTime.now(),
                LocalDateTime.of(target, LocalTime.MIDNIGHT)
            ).coerceAtLeast(Duration.ZERO)
            val days = remaining.toDays()
            val hours = remaining.toHours() % 24
            val minutes = remaining.toMinutes() % 60

            Column(
                modifier = GlanceModifier.fillMaxSize()
                    .background(Color(0xFF08080D))
                    .padding(12.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically,
                horizontalAlignment = Alignment.Horizontal.CenterHorizontally
            ) {
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Vertical.CenterVertically,
                    horizontalAlignment = Alignment.Horizontal.CenterHorizontally
                ) {
                    Text("✧", style = TextStyle(color = ColorProvider(Color(0xFFBDEBFF)), fontSize = 17.sp))
                    Text(
                        "  TYUEBX  /  Y2K  ",
                        style = TextStyle(color = ColorProvider(Color(0xFFE9F5FF)), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    )
                    Text("✧", style = TextStyle(color = ColorProvider(Color(0xFFFFB8E8)), fontSize = 17.sp))
                }
                Text(
                    "BIRTHDAY.exe",
                    style = TextStyle(color = ColorProvider(Color(0xFF9BA7B8)), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    "15 SEPTEMBER",
                    style = TextStyle(color = ColorProvider(Color(0xFFFFFFFF)), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    "$days",
                    style = TextStyle(color = ColorProvider(Color(0xFFD8F4FF)), fontSize = 38.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    "D A Y S   L E F T",
                    style = TextStyle(color = ColorProvider(Color(0xFFFFB8E8)), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    "†  %02d H   %02d MIN  †".format(hours, minutes),
                    style = TextStyle(color = ColorProvider(Color(0xFFBDEBFF)), fontSize = 12.sp)
                )
                Button(
                    text = "OPEN  ✦",
                    onClick = actionStartActivity<MainActivity>()
                )
            }
        }
    }
}
