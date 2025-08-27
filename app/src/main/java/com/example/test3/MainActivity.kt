package com.example.test3

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.test3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val students = listOf(
        Student(1, "Tài", 23,null),
        Student(1, "Ngọc", 22, 8.8),
        Student(2, "Bình", 21, 9.0),
        Student(3, "Tiến", 24, 8.0),
    )

    private lateinit var binding: ActivityMainBinding
    val adapter = ItemAdapter(object : OnClickListener {
        override fun onClick(student: String) {
            printInfo("Tên: $student")
        }
    })

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.recycleview.adapter = adapter
        binding.recycleview.layoutManager = LinearLayoutManager(this)
        adapter.asyncListDiffer.submitList(students)
        var averageScore = averagescore(students)
        binding.txtavg.text = binding.root.context.getString(
            R.string.avg_score,
            averageScore
        )


//*
        // Named Argument
        greet()
        greet("Tài")
        // Named Argument
        greet(age = 23, name = "Tài")
        val adultcount = students.count() { it.isAdult() }
        binding.txtlist.text = binding.root.context.getString(R.string.num,adultcount)
        MySingleton.count = 10
        MySingleton.doSomeThing()

        MyClass.printValue()

        val teacher = Teacher(100, "Thầy Tích", "Giair tích")
        val staff = Staff(101, "Thầy Thông", "Công Nghệ Thông Tin")

        println(teacher.info())
        println(staff.getRole())
    }

    //Hàm thông thường
    fun averagescore(students: List<Student>): Double {
        val scoredStudent = students.mapNotNull { it.score }
        if (scoredStudent.isEmpty()) {
            return 0.0
        }
        var total = 0.0
        var d: Int = 0
        scoredStudent.forEach {
            total += it
            d++
        }
        return total / d
    }

    //Hàm một dòng
    fun printInfo(name: String) {
        Toast.makeText(this@MainActivity, name, Toast.LENGTH_SHORT).show()
    }

    fun greet(name: String = "Bạn", age: Int = 0) {
        println("Xin chào $name,tuổi $age ")
    }
}