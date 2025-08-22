package com.example.roomstudent.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.roomstudent.databinding.ActivityNewStudentBinding

class NewStudentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNewStudentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityNewStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.buttonSave.setOnClickListener {
            val replyIntent = Intent()

            if (binding.editTextFirstName.text.isNullOrEmpty() ||
                binding.editTextLastName.text.isNullOrEmpty() ||
                binding.editTextPhone.text.isNullOrEmpty() ||
                binding.editTextEmail.text.isNullOrEmpty()
            ) {

                setResult(Activity.RESULT_CANCELED, replyIntent)
            } else {

                replyIntent.putExtra(EXTRA_FIRSTNAME, binding.editTextFirstName.text.toString())
                replyIntent.putExtra(EXTRA_LASTNAME, binding.editTextLastName.text.toString())
                replyIntent.putExtra(EXTRA_PHONENUMBER, binding.editTextPhone.text.toString())
                replyIntent.putExtra(EXTRA_EMAIL, binding.editTextEmail.text.toString())
                setResult(Activity.RESULT_OK, replyIntent)
            }
            finish()
        }
    }

    companion object {
        const val EXTRA_FIRSTNAME = "com.example.roomstudent.FIRSTNAME"
        const val EXTRA_LASTNAME = "com.example.roomstudent.LASTNAME"
        const val EXTRA_PHONENUMBER = "com.example.roomstudent.PHONENUMBER"
        const val EXTRA_EMAIL = "com.example.roomstudent.EMAIL"
    }
}
