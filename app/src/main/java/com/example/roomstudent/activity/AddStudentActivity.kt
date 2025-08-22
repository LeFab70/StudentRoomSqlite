package com.example.roomstudent.activity

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import com.example.roomstudent.databinding.ActivityAddStudentBinding

class AddStudentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddStudentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSave.setOnClickListener {
            val replyIntent = Intent()

            if (TextUtils.isEmpty(binding.editTextFirstName.text)) {
                setResult(Activity.RESULT_CANCELED, replyIntent)
                Toast.makeText(this, "Le prénom ne peut pas être vide", Toast.LENGTH_SHORT).show()
            } else {
                val firstName = binding.editTextFirstName.text.toString()
                val lastName = binding.editTextLastName.text.toString()
                val phoneNumber = binding.editTextPhone.text.toString()
                val email = binding.editTextEmail.text.toString()

                replyIntent.putExtra(EXTRA_FIRSTNAME, firstName)
                replyIntent.putExtra(EXTRA_LASTNAME, lastName)
                replyIntent.putExtra(EXTRA_PHONENUMBER, phoneNumber)
                replyIntent.putExtra(EXTRA_EMAIL, email)

                setResult(Activity.RESULT_OK, replyIntent)
            }
            finish()
        }
    }

    companion object {
        const val EXTRA_FIRSTNAME = "FIRSTNAME"
        const val EXTRA_LASTNAME = "LASTNAME"
        const val EXTRA_PHONENUMBER = "PHONENUMBER"
        const val EXTRA_EMAIL = "EMAIL"
    }
}