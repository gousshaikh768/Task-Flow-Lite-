package com.example.taskflowlite

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.CheckBox
import android.widget.Toast
import android.graphics.Color

class TaskAdapter(private val taskList: ArrayList<TaskModel>) :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {


        val title = itemView.findViewById<TextView>(R.id.taskTitle)
        val desc = itemView.findViewById<TextView>(R.id.taskDesc)
        val date = itemView.findViewById<TextView>(R.id.taskDate)
        val deleteBtn = itemView.findViewById<TextView>(R.id.deleteBtn)
        val checkComplete= itemView.findViewById<CheckBox>(R.id.checkComplete)

        val priorityColor = itemView.findViewById<View>(R.id.priorityColor)
        

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {


        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_item, parent, false)

        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]

        when(task.priority){
            "High" -> holder.priorityColor.setBackgroundColor(Color.RED)
            "Medium" -> holder.priorityColor.setBackgroundColor(Color.parseColor("#FFA000"))
            "Low" -> holder.priorityColor.setBackgroundColor(Color.parseColor("#4CAF50"))
        }

        holder.title.text = task.title
        holder.desc.text = task.description
        holder.date.text = task.date
        holder.checkComplete.isChecked = task.complete
        holder.deleteBtn.setOnClickListener {

            FirebaseFirestore.getInstance()
                .collection("tasks")
                .document(task.id)
                .delete()
                .addOnSuccessListener {

                    val currentPosition = holder.adapterPosition

                    if(currentPosition != RecyclerView.NO_POSITION){

                        taskList.removeAt(currentPosition)

                        notifyDataSetChanged()
                    }

                    Toast.makeText(
                        holder.itemView.context,
                        "Task Deleted",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
        holder.checkComplete.setOnCheckedChangeListener { _, isChecked ->

            val db = FirebaseFirestore.getInstance()

            db.collection("tasks")
                .document(task.id)
                .update("completed", isChecked)
        }
    }

    override fun getItemCount(): Int {
        return taskList.size
    }
}