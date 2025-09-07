package com.company.todoapp.ui.screens.home.fragments.todo_list

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.company.todoapp.R
import com.company.todoapp.databinding.ItemTodoBinding
import com.company.todoapp.ui.model.Todo

class ToDoAdapter(var todos:List<Todo>) : Adapter<ToDoAdapter.TodoViewHolder>(){
    inner class TodoViewHolder( val binding:ItemTodoBinding):ViewHolder(binding.root){
        fun bind(todo: Todo){
            binding.itemTodoTitle.text=todo.title
            binding.itemTodoTime.text=todo.description
            binding.root.setOnClickListener {
                ItemClickListener?.onItemClick(todo)
            }
            binding.icDone.setOnClickListener {
                ItemClickListener?.onDoneClick(todo.copy(isDone = true))
            }
            binding.deleteView.setOnClickListener {
                ItemClickListener?.onDeleteClick(todo)
            }
            //todo: Update styles based isDone
            if(todo.isDone){
                binding.done.isVisible = true
                binding.icDone.isVisible=false
                binding.verticalView.setBackgroundColor(ContextCompat.getColor(binding.root.context,
                    R.color.green_done))
                binding.itemTodoTitle.setTextColor(ContextCompat.getColor(binding.root.context,
                    R.color.green_done))
            }else{

            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return TodoViewHolder(binding)
    }

    override fun getItemCount(): Int = todos.size
    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo  = todos[position]
        holder.bind(todo)

    }


    @SuppressLint("NotifyDataSetChanged")
    fun submitList(newTodos:List<Todo>){
        todos = newTodos
        notifyDataSetChanged()
    }


     var ItemClickListener:ItemClickListeners?=null
    interface ItemClickListeners{
        fun onItemClick(todo:Todo)
        fun onDoneClick(todo:Todo)
        fun onDeleteClick(todo: Todo)
    }
}