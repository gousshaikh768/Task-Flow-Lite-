package com.example.taskflowlite

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.content.Intent
import android.view.MenuItem
import android.widget.ImageButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore



class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val addTask = findViewById<EditText>(R.id.add_task)
        val actionBtn = findViewById<FloatingActionButton>(R.id.action_btn)
        val menuBtn = findViewById<ImageButton>(R.id.menu_btn)
        val drawerLayout = findViewById<androidx.drawerlayout.widget.DrawerLayout>(R.id.drawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.navigation_view)
        val recyclerView = findViewById<RecyclerView>(R.id.Recycle_view)
        val taskList = ArrayList<TaskModel>()

        val adapter = TaskAdapter(taskList)
        val db = FirebaseFirestore.getInstance()


        db.collection("tasks")
            .addSnapshotListener { value, error ->

                if(error != null){
                    return@addSnapshotListener
                }

                taskList.clear()

                for(document in value!!){

                    val task = document.toObject(TaskModel::class.java)

                    task.id = document.id

                    taskList.add(task)
                }

                adapter.notifyDataSetChanged()
            }

        recyclerView.adapter = adapter

        recyclerView.layoutManager = LinearLayoutManager(this)



        menuBtn.setOnClickListener {
            drawerLayout.open()
        }

        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }

                R.id.menu_logout -> {
                    startActivity(Intent(this, activity_login::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }

        actionBtn.setOnClickListener {
            startActivity(Intent(this, addtaskpage::class.java))
            finish()


        }

    }
}
