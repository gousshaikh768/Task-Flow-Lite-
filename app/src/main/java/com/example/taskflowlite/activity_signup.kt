package com.example.taskflowlite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import android.widget.Button
import android.widget.Toast
import android.widget.EditText
import android.widget.TextView
import android.content.Intent


class activity_signup : AppCompatActivity() {


    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        auth = FirebaseAuth.getInstance()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userEmail = findViewById<EditText>(R.id.signup_email)
        val userPassword = findViewById<EditText>(R.id.signup_password)
        val userConfirmPassword = findViewById<EditText>(R.id.signup_confirm_password)
        val signup = findViewById<Button>(R.id.signup_button)
        val loginHere = findViewById<TextView>(R.id.login_here)



        signup.setOnClickListener {
            val email = userEmail.text.toString().trim()
            val password = userPassword.text.toString().trim()
            val confirmPassword = userConfirmPassword.text.toString().trim()


            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else if (password != confirmPassword) {
                Toast.makeText(this, "Password is not matching", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            else {
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(this, "Successfully Signed Up", Toast.LENGTH_SHORT).show()
                        intent = Intent(this, activity_login::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Signed Up Failed!", Toast.LENGTH_SHORT).show()
                        userEmail.text.clear()
                        userPassword.text.clear()
                        userConfirmPassword.text.clear()
                    }


                }

            }


        }

        loginHere.setOnClickListener {
            startActivity(Intent(this, activity_login::class.java))
            finish()
        }




    }
}