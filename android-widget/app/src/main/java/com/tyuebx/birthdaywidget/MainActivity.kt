package com.tyuebx.birthdaywidget

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val request = PeriodicWorkRequestBuilder<WidgetRefreshWorker>(15, TimeUnit.MINUTES).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "birthday_widget_refresh",
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(20, 37, 26))
        }
        val title = TextView(this).apply {
            text = "☘ Tyuebx Birthday Widget"
            textSize = 25f
            setTextColor(Color.rgb(155, 229, 100))
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "Добавь виджет на главный экран:\n\n1. Зажми пустое место на рабочем столе.\n2. Открой «Виджеты».\n3. Найди Tyuebx Birthday Widget.\n4. Перетащи его на экран.\n\nДата дня рождения по умолчанию: 15 сентября."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }
        root.addView(title)
        root.addView(info)
        setContentView(root)
    }
}
