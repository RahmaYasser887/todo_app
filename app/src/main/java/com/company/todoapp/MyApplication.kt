package com.company.todoapp

import android.app.Application
import com.company.todoapp.database.MyDataBase

class MyApplication :Application(){
    override fun onCreate() {
        super.onCreate()
        MyDataBase.init(this)
    }


}