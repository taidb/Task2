package com.example.test3
//data

data class Student(val id: Int, val name: String, var age: Int) {
    var score: Double? = 0.0 //Nullable

    constructor(id: Int, name: String, age: Int, score: Double?) : this(id, name, age) {
        this.score = score
    }

}

//Extension Function
fun Student.isAdult(): Boolean {
    return this.age > 22
}