package com.company.todoapp.ui.screens.addtodo


import android.app.DatePickerDialog
import android.app.DatePickerDialog.OnDateSetListener
import android.app.TimePickerDialog
import android.app.TimePickerDialog.OnTimeSetListener
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.DatePicker
import android.widget.TimePicker
import com.company.todoapp.database.MyDataBase
import com.company.todoapp.databinding.BottomSheetAddTodoBinding
import com.company.todoapp.ui.model.Todo
import com.company.todoapp.ui.utils.getFormattedDate
import com.company.todoapp.ui.utils.getFormattedTime
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.util.Calendar

class AddTodoBottomSheet(var onAddClick:()->Unit) : BottomSheetDialogFragment() {
    lateinit var binding: BottomSheetAddTodoBinding
    var selectedDate = Calendar.getInstance()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding=BottomSheetAddTodoBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListeners()
        bindDate()
        bindTime()
    }

    private fun bindDate() {
       binding.selectDate.text = selectedDate.getFormattedDate()
    }

    private fun bindTime() {
        binding.selectTime.text = selectedDate.getFormattedTime()
    }

    private fun initListeners() {

        binding.addBtn.setOnClickListener {
            if(!isValidForm()) return@setOnClickListener
            val todo = Todo(title =binding.titleInputLayout.editText!!.text.toString().trim()
                , description =binding.descriptionInputLayout.editText!!.text.toString().trim()
                , date = selectedDate.timeInMillis, isDone = false)
            MyDataBase.getInstance().getTodoDao().addTodo(todo)
            dismiss()
            onAddClick()
        }
        binding.selectDate.setOnClickListener {
            val picker = DatePickerDialog(requireContext(), object : OnDateSetListener {
                override fun onDateSet(view: DatePicker?, year: Int, month: Int, dayOfMonth: Int) {
                    selectedDate[Calendar.YEAR]=year
                    selectedDate[Calendar.MONTH]=month
                    selectedDate[Calendar.DAY_OF_MONTH]=dayOfMonth
                    bindDate()
                }
            },selectedDate[Calendar.YEAR],
              selectedDate[Calendar.MONTH],
              selectedDate[Calendar.DAY_OF_MONTH])
            picker.show()
        }
        
        binding.selectTime.setOnClickListener { 
            val picker = TimePickerDialog(requireContext(), object : OnTimeSetListener {
                override fun onTimeSet(view: TimePicker?, hour: Int, minute: Int) {
                    selectedDate.set(Calendar.HOUR,hour)
                    selectedDate.set(Calendar.MINUTE,minute)
                    bindTime()
                }


            },selectedDate[Calendar.HOUR],selectedDate[Calendar.MINUTE],false)
            picker.show()
        }
    }
    private fun isValidForm():Boolean{
        var isValid=true
        if(binding.titleInputLayout.editText?.text.toString().isEmpty()){
            binding.titleInputLayout.error="Please enter title"
            isValid=false
           // return false
        }else{
            binding.titleInputLayout.error=null
        }
        if(binding.descriptionInputLayout.editText?.text.toString().isEmpty()){
            binding.descriptionInputLayout.error="Please enter description"
            isValid=false
            //return false
        }else{
            binding.descriptionInputLayout.error=null
        }
        return isValid
    }
}

