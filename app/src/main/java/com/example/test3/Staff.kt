package com.example.test3

class Staff(id: Int, name: String, val department: String) : Person(id, name) {
    override fun getRole(): String {
        return "Nhân viên phòng $department"
    }
}