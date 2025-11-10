package aman.first.studentsrecords

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)


        val computer = findViewById<CardView>(R.id.CSE)
        val civilengineering = findViewById<CardView>(R.id.Civil)
        val textile = findViewById<CardView>(R.id.Textile)
        val cse = findViewById<TextView>(R.id.Cse)
        val CE = findViewById<TextView>(R.id.CIVIL)
        val TT = findViewById<TextView>(R.id.tt)

        computer.setOnClickListener {
            val intent = Intent(this, CSE::class.java)
            startActivity(intent)

        }
        cse.setOnClickListener {
            val intent = Intent(this, CSE::class.java)
            startActivity(intent)
        }

        civilengineering.setOnClickListener {
            val intent = Intent(this, CIVIL::class.java)
            startActivity(intent)

        }
        CE.setOnClickListener {
            val intent = Intent(this, CIVIL::class.java)
            startActivity(intent)
        }
        textile.setOnClickListener {
            val intent = Intent(this, TEXTILE::class.java)
            startActivity(intent)
        }
        TT.setOnClickListener {
            val intent = Intent(this, TEXTILE::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}