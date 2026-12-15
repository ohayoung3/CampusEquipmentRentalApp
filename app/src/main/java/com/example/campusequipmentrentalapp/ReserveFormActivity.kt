package com.example.campusequipmentrentalapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReserveFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reserve_form)

        val spinnerRoom = findViewById<Spinner>(R.id.spinnerRoom)
        val etApplicantName = findViewById<EditText>(R.id.etApplicantName)
        val etStudentId = findViewById<EditText>(R.id.etStudentId)
        val etDate = findViewById<EditText>(R.id.etDate)
        val etTimeSlot = findViewById<EditText>(R.id.etTimeSlot)
        val etHeadcount = findViewById<EditText>(R.id.etHeadcount)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitReservation)
        val btnGoHome = findViewById<Button>(R.id.btnGoHome)
        val tvResult = findViewById<TextView>(R.id.tvReservationResult)

        val rooms = StudyRoomStore.getRooms()
        val labels = rooms.map { "${it.name} (${it.floor}층, 최대 ${it.capacity}명)" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, labels)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRoom.adapter = adapter

        val preselectedId = intent.getStringExtra("EXTRA_ROOM_ID")
        if (preselectedId != null) {
            val idx = rooms.indexOfFirst { it.id == preselectedId }
            if (idx >= 0) spinnerRoom.setSelection(idx)
        }

        btnSubmit.setOnClickListener {
            val selectedRoom = rooms[spinnerRoom.selectedItemPosition]
            val applicantName = etApplicantName.text.toString().trim()
            val studentId = etStudentId.text.toString().trim()
            val date = etDate.text.toString().trim()
            val timeSlot = etTimeSlot.text.toString().trim()
            val headcount = etHeadcount.text.toString().trim().toIntOrNull() ?: 0

            if (applicantName.isEmpty() || studentId.isEmpty() || date.isEmpty() || timeSlot.isEmpty()) {
                tvResult.text = "모든 항목을 입력해주세요."
                return@setOnClickListener
            }

            val result = StudyRoomStore.addReservation(
                roomId = selectedRoom.id,
                applicantName = applicantName,
                studentId = studentId,
                date = date,
                timeSlot = timeSlot,
                headcount = headcount
            )

            result.onSuccess { created ->
                val intent = Intent(this, CompleteActivity::class.java).apply {
                    putExtra("EXTRA_RES_ID", created.id)
                    putExtra("EXTRA_ROOM_NAME", created.roomName)
                    putExtra("EXTRA_APPLICANT_NAME", created.applicantName)
                    putExtra("EXTRA_STUDENT_ID", created.studentId)
                    putExtra("EXTRA_DATE", created.date)
                    putExtra("EXTRA_TIME_SLOT", created.timeSlot)
                    putExtra("EXTRA_HEADCOUNT", created.headcount)
                }
                startActivity(intent)
                finish()
            }.onFailure { error ->
                tvResult.text = error.message ?: "예약 처리 중 오류가 발생했습니다."
            }
        }

        btnGoHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }
    }
}