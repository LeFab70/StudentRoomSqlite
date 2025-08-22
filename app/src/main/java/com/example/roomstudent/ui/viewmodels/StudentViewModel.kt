package com.example.roomstudent.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.roomstudent.Data.Student
import com.example.roomstudent.Data.StudentRepository
import com.example.roomstudent.Data.StudentDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudentRepository
    val allStudents: LiveData<List<Student>>

    init {
        // Récupère le DAO depuis la base de données
        val studentDao = StudentDatabase.getDatabase(application).studentDao()

        // Crée le repository avec le DAO
        repository = StudentRepository(studentDao)

        // Expose la LiveData des étudiants
        allStudents = repository.allStudents
    }

    // Méthode pour insérer un étudiant
    fun insert(student: Student) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(student)
    }

    // Méthode pour mettre à jour un étudiant
    fun update(student: Student) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(student)
    }

    // Méthode pour supprimer un étudiant
    fun delete(student: Student) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(student)
    }

    // Méthode pour supprimer tous les étudiants
    fun deleteAll() = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteAll()
    }

    // Méthode pour récupérer un étudiant par ID
    fun getStudent(id: Int): LiveData<Student?> {
        return repository.getStudent(id)
    }
}