package com.onachojr.todolist.data.repository

import com.onachojr.todolist.data.models.Todo

interface TodoServices {
    suspend fun createTask(todo: Todo):Todo? // create task
    suspend fun getAllTasks(): List<Todo> // read all tasks
    suspend fun getTask(id:Int): Todo? // read one task
    suspend fun updateTask(todo: Todo):Todo? // update task
    suspend fun deleteTask(id:Int): Boolean // delete task and return true or false based on success

}