package com.example.campusequipmentrentalapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CompleteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complete)

        val tvCompleteDetails = findViewById<TextView>(R.id.tvCompleteDetails)
        val btnGoList = findViewById<Button>(R.id.btnGoList)
        val btnGoHome = findViewById<Button>(R.id.btnGoHome)

        val resId = intent.getStringExtra("EXTRA_RES_ID") ?: "-"
        val roomName = intent.getStringExtra("EXTRA_ROOM_NAME") ?: "-"
        val applicantName = intent.getStringExtra("EXTRA_APPLICANT_NAME") ?: "-"
        val studentId = intent.getStringExtra("EXTRA_STUDENT_ID") ?: "-"
        val date = intent.getStringExtra("EXTRA_DATE") ?: "-"
        val timeSlot = intent.getStringExtra("EXTRA_TIME_SLOT") ?: "-"
        val headcount = intent.getIntExtra("EXTRA_HEADCOUNT", 0)

        tvCompleteDetails.text = """
            예약 번호: $resId
            스터디룸: $roomName
            신청자: $applicantName ($studentId)
            예약 일시: $date $timeSlot
            이용 인원: ${headcount}명
        """.trimIndent()

        btnGoList.setOnClickListener {
            val intent = Intent(this, RoomListActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        btnGoHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }
    }
}