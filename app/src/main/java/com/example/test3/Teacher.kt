package com.example.test3

class Teacher(id:Int, name:String ,val subject:String):Person(id,name) {
    override fun getRole(): String {
        return "Giáo viên dạy $subject"
    }

    override fun info(): String {
        return super.info()+"- Role: ${getRole()}"
    }


}