package com.tyuebx.birthdaywidget

import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import androidx.glance.color.Color
import androidx.glance.Button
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
            val targetDateTime = LocalDateTime.of(target, LocalTime.MIDNIGHT)
            val remaining = Duration.between(LocalDateTime.now(), targetDateTime).coerceAtLeast(Duration.ZERO)
            val days = remaining.toDays()
            val hours = remaining.toHours() % 24
            val minutes = remaining.toMinutes() % 60

            Column(
                modifier = GlanceModifier.fillMaxSize()
                    .background(Color(0xFF14251A))
                    .padding(14.dp),
                verticalAlignment = Alignment.Vertical.CenterVertically,
                horizontalAlignment = Alignment.Horizontal.CenterHorizontally
            ) {
                Text(
                    text = "☘ TYUEBX • MINECRAFT",
                    style = TextStyle(color = ColorProvider(Color(0xFF9BE564)), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "До дня рождения",
                    style = TextStyle(color = ColorProvider(Color.White), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "$days",
                    style = TextStyle(color = ColorProvider(Color(0xFF72E04A)), fontSize = 34.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "ДНЕЙ",
                    style = TextStyle(color = ColorProvider(Color.White), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "%02d ч  %02d мин".format(hours, minutes),
                    style = TextStyle(color = ColorProvider(Color(0xFFD4E8D0)), fontSize = 13.sp)
                )
                Button(
                    text = "Открыть",
                    onClick = actionStartActivity<MainActivity>()
                )
            }
        }
    }
}
