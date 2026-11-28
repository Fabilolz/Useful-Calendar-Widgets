package com.example.widget

import android.app.Activity
import android.os.Bundle
import com.example.data.CalendarRepository

/** Opens the selected occurrence from a launcher collection item. */
class WidgetEventActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val eventId = intent.getLongExtra("event_id", -1L)
        val startMillis = intent.getLongExtra("start_millis", -1L)
        if (eventId > 0 && startMillis >= 0) {
            CalendarRepository().openCalendarEvent(this, eventId, startMillis)
        }
        finish()
    }
}
