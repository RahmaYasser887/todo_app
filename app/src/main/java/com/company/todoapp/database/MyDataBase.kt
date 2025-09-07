package com.company.todoapp.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import com.company.todoapp.database.dao.TodoDao
import com.company.todoapp.ui.model.Todo

@Database(entities = [Todo::class], version = 1)
abstract class MyDataBase : RoomDatabase(){

    abstract fun getTodoDao():TodoDao

    companion object{
        private var database : MyDataBase?=null

        fun init(context: Context){
            if(database==null){
                database= Room.databaseBuilder(context,MyDataBase::class.java,"Todo")
                    .fallbackToDestructiveMigration(true)
                    .allowMainThreadQueries()
                    .build()
            }

        }

        fun getInstance():MyDataBase{
            return database!!
        }
    }
}