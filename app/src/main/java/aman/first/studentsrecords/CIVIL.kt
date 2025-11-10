package aman.first.studentsrecords

import aman.first.studentsrecords.Adapter.CivilAdapter
import aman.first.studentsrecords.Model.CivilStudent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CIVIL : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_civil)
        val userList = listOf(
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            CivilStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
        )


            val recycleview = findViewById<RecyclerView>(R.id.civil_student)
        recycleview.layoutManager = LinearLayoutManager(this)

        recycleview.adapter = CivilAdapter(userList)


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}