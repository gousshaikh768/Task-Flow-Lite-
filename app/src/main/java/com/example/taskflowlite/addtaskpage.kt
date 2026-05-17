package com.example.taskflowlite

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.RadioGroup
import android.widget.RadioButton
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.Toast
import android.content.Intent
import android.app.DatePickerDialog
import java.util.Calendar



class addtaskpage : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_addtaskpage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val gotohome = findViewById<ImageButton>(R.id.addtaskgotohome)
        val addtask = findViewById<EditText>(R.id.enter_task)
        val addtaskdescribtion = findViewById<EditText>(R.id.enter_task_describtion)
        val addtaskdate = findViewById<EditText>(R.id.enter_date)
        val addtaskpriority = findViewById<RadioGroup>(R.id.addtaskpriority)
        val addtaskbtn = findViewById<Button>(R.id.addtaskbtn)
        val due_date=findViewById<EditText>(R.id.enter_date)
        due_date.isFocusable=false
        due_date.isClickable=true
        val db = FirebaseFirestore.getInstance()


        gotohome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        addtaskbtn.setOnClickListener {
            val addtask = addtask.text.toString().trim()
            val addtaskdescribtion = addtaskdescribtion.text.toString().trim()
            val addtaskdate = addtaskdate.text.toString().trim()

            val selectedPriorityId = addtaskpriority.checkedRadioButtonId
            val radioButton = findViewById<RadioButton>(selectedPriorityId)
            val priority = radioButton?.text?.toString() ?: ""

            if(addtask.isEmpty() || addtaskdescribtion.isEmpty() || addtaskdate.isEmpty() || priority.isEmpty()){
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            }
            else{
                Toast.makeText(this, "Task Added", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
            }
            val task = hashMapOf(
                "title" to addtask,
                "description" to addtaskdescribtion,
                "date" to addtaskdate,
                "priority" to priority
            )
            db.collection("tasks")
                .add(task)
                .addOnSuccessListener { documentReference ->
                    Toast.makeText(this, "Task Added", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, MainActivity::class.java))


                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Failed to add task", Toast.LENGTH_SHORT).show()
                }


        }

        addtaskdate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)
            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    addtaskdate.setText(selectedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.show()

        }
    }
}