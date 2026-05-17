package com.example.taskflowlite

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.Toast
import android.widget.TextView
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth

class activity_login : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth = FirebaseAuth.getInstance()
        val logEmail = findViewById<EditText>(R.id.login_email)
        val logPass = findViewById<EditText>(R.id.login_password)
        val login = findViewById<Button>(R.id.login_button)
        val signupHere = findViewById<TextView>(R.id.signup_here)




        signupHere.setOnClickListener {
            startActivity(Intent(this, activity_signup::class.java))
            finish()
        }

        login.setOnClickListener {
            val Email = logEmail.text.toString().trim()
            val Pass = logPass.text.toString().trim()

            if (Email.isEmpty() || Pass.isEmpty()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                auth.signInWithEmailAndPassword(Email, Pass).addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(this, "Successfully Logged In", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Login Failed!", Toast.LENGTH_SHORT).show()
                    }

                }

            }


        }


    }
}