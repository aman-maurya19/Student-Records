package aman.first.studentsrecords

import aman.first.studentsrecords.Adapter.CSEAdapter
import aman.first.studentsrecords.Adapter.TextileAdapter
import aman.first.studentsrecords.Model.CSEStudent
import aman.first.studentsrecords.Model.TextileStudent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TEXTILE : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_textile)

        val data = listOf(
            TextileStudent(R.drawable.img, "653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
            TextileStudent(R.drawable.img,"653265", "aman", "aman123@gmail.com", "1239400524"),
        )


        val recycleview = findViewById<RecyclerView>(R.id.textile_student)
        recycleview.layoutManager = LinearLayoutManager(this)

        recycleview.adapter = TextileAdapter(data)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}