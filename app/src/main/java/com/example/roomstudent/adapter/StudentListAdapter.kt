package com.example.roomstudent.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.roomstudent.Data.Student
import com.example.roomstudent.R
import com.example.roomstudent.ui.viewmodels.StudentViewModel

class StudentListAdapter(
    private val context: Context,
    private val viewModel: StudentViewModel
) : RecyclerView.Adapter<StudentListAdapter.StudentViewHolder>() {

    private var students = emptyList<Student>()

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewName: TextView = itemView.findViewById(R.id.textViewName)
        val textViewPhone: TextView = itemView.findViewById(R.id.textViewPhone)
        val buttonDelete: ImageButton = itemView.findViewById(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.recyclerview_item, parent, false)
        return StudentViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val currentStudent = students[position]

        // Afficher les informations de l'étudiant
        holder.textViewName.text = "${currentStudent.firstName} ${currentStudent.lastName}"
        holder.textViewPhone.text = currentStudent.phoneNumber

        // Configurer le bouton de suppression
        holder.buttonDelete.setOnClickListener {
            viewModel.delete(currentStudent)
        }


        holder.itemView.setOnClickListener {

        }
    }

    override fun getItemCount(): Int {
        return students.size
    }

    fun setStudents(students: List<Student>) {
        this.students = students
        notifyDataSetChanged()
    }
}