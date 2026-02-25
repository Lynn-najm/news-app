package com.example.lab1_mobiledev

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab1_mobiledev.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvEvents: RecyclerView = findViewById(R.id.rvEvents)

        val events = listOf(
            EventItem(
                title = "Concert",
                description = "Live music night with a main band and opening act.",
                imageResId = R.drawable.baseline_music_note_24
            ),
            EventItem(
                title = "Hike",
                description = "DJ set, snacks, and dance floor. Casual dress code.",
                imageResId = R.drawable.outline_altitude_24
            ),
            EventItem(
                title = "Conference",
                description = "Talks + networking sessions with speakers and Q&A.",
                imageResId = R.drawable.outline_adaptive_audio_mic_24
            ),
            EventItem(
                title = "Sports Match",
                description = "Local teams compete. Arrive early for seating.",
                imageResId = R.drawable.outline_accessibility_24
            ),
            EventItem(
                title = "Workshop",
                description = "Hands-on session to learn a skill with guided practice.",
                imageResId = R.drawable.outline_adaptive_audio_mic_24
            )
        )

        rvEvents.layoutManager = LinearLayoutManager(this)
        rvEvents.adapter = EventAdapter(events)

        // Bonus: divider between items
        rvEvents.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )
    }
}