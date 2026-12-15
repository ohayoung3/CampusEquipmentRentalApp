package com.example.campusequipmentrentalapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnRoomList = findViewById<Button>(R.id.btnRoomList)
        val btnReserveForm = findViewById<Button>(R.id.btnReserveForm)
        val tvSummary = findViewById<TextView>(R.id.tvSummary)

        btnRoomList.setOnClickListener {
            startActivity(Intent(this, RoomListActivity::class.java))
        }

        btnReserveForm.setOnClickListener {
            startActivity(Intent(this, ReserveFormActivity::class.java))
        }

        updateSummary(tvSummary)
    }

    override fun onResume() {
        super.onResume()
        val tvSummary = findViewById<TextView>(R.id.tvSummary)
        updateSummary(tvSummary)
    }

    private fun updateSummary(tvSummary: TextView) {
        val reservations = StudyRoomStore.getReservations()
        tvSummary.text = if (reservations.isEmpty()) {
            "현재 등록된 스터디룸 예약이 없습니다."
        } else {
            "예약 현황 (${reservations.size}건)\n" + reservations.joinToString("\n") {
                "• [${it.id}] ${it.roomName} (${it.date} ${it.timeSlot}) - ${it.applicantName} (${it.headcount}명)"
            }
        }
    }
}