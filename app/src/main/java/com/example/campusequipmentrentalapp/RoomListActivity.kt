package com.example.campusequipmentrentalapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RoomListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_room_list)

        val rvRooms = findViewById<RecyclerView>(R.id.rvRooms)
        rvRooms.layoutManager = LinearLayoutManager(this)
        rvRooms.adapter = StudyRoomAdapter(StudyRoomStore.getRooms()) { room ->
            val intent = Intent(this, ReserveFormActivity::class.java)
            intent.putExtra("EXTRA_ROOM_ID", room.id)
            startActivity(intent)
        }
    }

    private class StudyRoomAdapter(
        private val items: List<StudyRoom>,
        private val onClick: (StudyRoom) -> Unit
    ) : RecyclerView.Adapter<StudyRoomAdapter.RoomViewHolder>() {

        class RoomViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvName: TextView = view.findViewById(R.id.tvRoomName)
            val tvInfo: TextView = view.findViewById(R.id.tvRoomInfo)
            val tvFacilities: TextView = view.findViewById(R.id.tvRoomFacilities)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_study_room, parent, false)
            return RoomViewHolder(view)
        }

        override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
            val room = items[position]
            holder.tvName.text = "${room.name} (${room.id})"
            holder.tvInfo.text = "${room.floor}층 · 최대 ${room.capacity}명 · ${if (room.isAvailable) "예약 가능" else "이용 불가"}"
            holder.tvFacilities.text = room.facilities
            holder.itemView.setOnClickListener { onClick(room) }
        }

        override fun getItemCount(): Int = items.size
    }
}