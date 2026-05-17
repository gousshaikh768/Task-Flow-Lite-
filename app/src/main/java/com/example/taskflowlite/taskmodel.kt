package com.example.taskflowlite

data class TaskModel(
    var id: String = "",
    val title: String = "",
    val description: String = "",
    val date: String = "",
    val priority: String = "",
    var complete: Boolean = false
)