package aman.first.studentsrecords

import aman.first.studentsrecords.Adapter.CSEAdapter
import aman.first.studentsrecords.Adapter.CivilAdapter
import aman.first.studentsrecords.Model.CSEStudent
import aman.first.studentsrecords.Model.CivilStudent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CSE : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cse)
        val userList = listOf(
            CSEStudent(R.drawable.img, "653265", "Aman", "aman123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Banti", "banti123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Rahul", "rahul123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Ram", "ram123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Arjun", "arjun123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Depti", "depti123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Palak", "palak123@gmail.com", "1239400524"),
            CSEStudent(R.drawable.img,"653265", "Abhay", "abhay123@gmail.com", "1239400524"),
        )


        val recycleview = findViewById<RecyclerView>(R.id.cse_student)
        recycleview.layoutManager = LinearLayoutManager(this)

        recycleview.adapter = CSEAdapter(userList)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}