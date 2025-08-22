package com.example.roomstudent.activity

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.roomstudent.Data.Student
import com.example.roomstudent.adapter.StudentListAdapter
import com.example.roomstudent.databinding.ActivityMainBinding
import com.example.roomstudent.ui.viewmodels.StudentViewModel
import com.example.roomstudent.ui.viewmodels.StudentViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: StudentListAdapter
    private lateinit var studentViewModel: StudentViewModel
    private val newStudentActivityRequestCode = 1 // ← AJOUTÉ

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val viewModelFactory = StudentViewModelFactory(application)
        studentViewModel = ViewModelProvider(this, viewModelFactory)
            .get(StudentViewModel::class.java)


        adapter = StudentListAdapter(this, studentViewModel)


        binding.recyclerview.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }


        studentViewModel.allStudents.observe(this, Observer { students ->
            students?.let {
                Log.d("MainActivity", "Nombre d'étudiants observés: ${it.size}")
                adapter.setStudents(it)
            }
        })


        binding.fab.setOnClickListener {
            val intent = Intent(this@MainActivity, AddStudentActivity::class.java)
            startActivityForResult(intent, newStudentActivityRequestCode) // ← CORRIGÉ
        }
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == newStudentActivityRequestCode && resultCode == Activity.RESULT_OK) {
            data?.let {
                val student = Student(
                    firstName = it.getStringExtra(AddStudentActivity.EXTRA_FIRSTNAME) ?: "",
                    lastName = it.getStringExtra(AddStudentActivity.EXTRA_LASTNAME) ?: "",
                    phoneNumber = it.getStringExtra(AddStudentActivity.EXTRA_PHONENUMBER) ?: "",
                    email = it.getStringExtra(AddStudentActivity.EXTRA_EMAIL) ?: ""
                )
                studentViewModel.insert(student)
                Log.d("MainActivity", "Nouvel étudiant ajouté: ${student.firstName}")
            }
        }
    }
}