package aman.first.studentsrecords.Adapter

import aman.first.studentsrecords.Model.CivilStudent
import aman.first.studentsrecords.Model.TextileStudent
import aman.first.studentsrecords.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TextileAdapter (private val userlist : List<TextileStudent>): RecyclerView.Adapter<TextileAdapter.ViewHolder>() {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image = itemView.findViewById<ImageView>(R.id.Student_image)
        val name = itemView.findViewById<TextView>(R.id.Student_name)
        val enrollment = itemView.findViewById<TextView>(R.id.Enrollment)
        val email = itemView.findViewById<TextView>(R.id.Student_Email)
        val contect = itemView.findViewById<TextView>(R.id.Student_Contect)



    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TextileAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.student_item, parent, false)
        return ViewHolder(view)

    }



    override fun onBindViewHolder(holder: TextileAdapter.ViewHolder, position: Int) {
        val user = userlist[position]
        holder.image.setImageResource(user.image)
        holder.name.text = user.name
        holder.enrollment.text = user.enrollment
        holder.email.text = user.email
        holder.contect.text = user.contect
    }

    override fun getItemCount(): Int = userlist.size
}
