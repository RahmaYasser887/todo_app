package com.company.todoapp.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.company.todoapp.ui.model.Todo

@Dao
interface TodoDao {
    @Update
    fun updateTodo(todo: Todo)


    @Insert
    fun addTodo(todo: Todo)


    @Query("select * from Todo")
    fun getAllTodos():List<Todo>


    @Query("select * from Todo where date = :date")
    fun getTodosByDate(date:Long):List<Todo>

    @Query("select * from Todo where id = :id")
    fun getTodoById(id: Int): List<Todo>

    @Delete
    fun deleteTodo(todo: Todo)
}