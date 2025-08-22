package com.example.roomstudent.Data

import androidx.lifecycle.LiveData

class StudentRepository(private val studentDao: StudentDao) {

    // Expose tous les étudiants en LiveData
    val allStudents: LiveData<List<Student>> = studentDao.getStudents()

    // Méthode pour insérer un étudiant (suspend pour coroutines)
    suspend fun insert(student: Student) {
        studentDao.insert(student)
    }

    // Méthode pour mettre à jour un étudiant
    suspend fun update(student: Student) {
        studentDao.updateStudent(student)
    }

    // Méthode pour supprimer un étudiant
    suspend fun delete(student: Student) {
        studentDao.deleteStudent(student)
    }

    // Méthode pour supprimer tous les étudiants
    suspend fun deleteAll() {
        studentDao.deleteAll()
    }

    // Méthode pour récupérer un étudiant par son ID
    fun getStudent(id: Int): LiveData<Student?> {
        return studentDao.getStudent(id)
    }
}