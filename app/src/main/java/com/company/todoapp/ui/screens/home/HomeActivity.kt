package com.company.todoapp.ui.screens.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.room.Room
import com.company.todoapp.R
import com.company.todoapp.database.MyDataBase
import com.company.todoapp.databinding.ActivityHomeBinding
import com.company.todoapp.ui.screens.addtodo.AddTodoBottomSheet
import com.company.todoapp.ui.screens.home.fragments.setting.SettingFragment
import com.company.todoapp.ui.screens.home.fragments.todo_list.TodoListFragment


class HomeActivity : AppCompatActivity() {
    lateinit var binding:ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initListeners()
        showFragment(todoListFragment)
    }
    val todoListFragment = TodoListFragment()
    fun initListeners(){
        binding.fab.setOnClickListener {
            val addTodoFragment= AddTodoBottomSheet{
                todoListFragment.refreshTodoList()
            }
            addTodoFragment.show(supportFragmentManager,null)
        }
        binding.bottomNavBar.setOnItemSelectedListener {
            if(it.itemId== R.id.ic_list){
                showFragment(todoListFragment)
            }else if(it.itemId== R.id.ic_setting){
                return@setOnItemSelectedListener false
            }

            return@setOnItemSelectedListener true
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container,fragment)
            .commit()
    }
}