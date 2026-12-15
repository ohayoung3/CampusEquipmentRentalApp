package com.example.campusequipmentrentalapp

data class StudyRoom(
    val id: String,
    val name: String,
    val floor: Int,
    val capacity: Int,
    val facilities: String,
    val isAvailable: Boolean
)

data class RoomReservation(
    val id: String,
    val roomId: String,
    val roomName: String,
    val applicantName: String,
    val studentId: String,
    val date: String,
    val timeSlot: String,
    val headcount: Int
)

object StudyRoomStore {
    private val rooms = mutableListOf(
        StudyRoom("R101", "제1스터디룸", 1, 4, "화이트보드 · 전원콘센트", true),
        StudyRoom("R102", "제2스터디룸", 1, 6, "화이트보드 · 대형모니터", true),
        StudyRoom("R201", "포커스룸 A", 2, 2, "모니터 · 방음부스", true),
        StudyRoom("R202", "세미나룸 B", 2, 8, "빔프로젝터 · 화이트보드", true)
    )

    private val reservations = mutableListOf<RoomReservation>()

    fun getRooms(): List<StudyRoom> = rooms.toList()

    fun findRoomById(roomId: String): StudyRoom? = rooms.find { it.id == roomId }

    fun getReservations(): List<RoomReservation> = reservations.toList()

    fun addReservation(
        roomId: String,
        applicantName: String,
        studentId: String,
        date: String,
        timeSlot: String,
        headcount: Int
    ): Result<RoomReservation> {
        val room = findRoomById(roomId)
            ?: return Result.failure(IllegalArgumentException("존재하지 않는 스터디룸입니다."))

        if (!room.isAvailable) {
            return Result.failure(IllegalStateException("현재 이용이 불가한 스터디룸입니다."))
        }

        if (headcount <= 0 || headcount > room.capacity) {
            return Result.failure(IllegalArgumentException("최대 ${room.capacity}명까지만 예약할 수 있습니다."))
        }

        val hasConflict = reservations.any {
            it.roomId == roomId && it.date == date && it.timeSlot == timeSlot
        }
        if (hasConflict) {
            return Result.failure(IllegalStateException("해당 날짜와 시간대에 이미 예약된 스터디룸입니다."))
        }

        val item = RoomReservation(
            id = "BK-${reservations.size + 101}",
            roomId = room.id,
            roomName = room.name,
            applicantName = applicantName,
            studentId = studentId,
            date = date,
            timeSlot = timeSlot,
            headcount = headcount
        )
        reservations.add(item)
        return Result.success(item)
    }
}