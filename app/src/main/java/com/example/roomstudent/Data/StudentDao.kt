package com.example.roomstudent.Data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface StudentDao {


    @Query("SELECT * FROM student_table ORDER BY first_name ASC")
    fun getStudents(): LiveData<List<Student>>


    @Query("SELECT * FROM student_table WHERE first_name LIKE :query OR last_name LIKE :query")
    fun searchStudents(query: String): LiveData<List<Student>>

    @Query("SELECT * FROM student_table WHERE id = :id")
    fun getStudent(id: Int): LiveData<Student?>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(student: Student)

    @Update
    suspend fun updateStudent(student: Student)

    @Delete
    suspend fun deleteStudent(student: Student)

    @Query("DELETE FROM student_table")
    suspend fun deleteAll()

}