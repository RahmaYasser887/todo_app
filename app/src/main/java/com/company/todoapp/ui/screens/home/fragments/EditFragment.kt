package com.company.todoapp.ui.screens.home.fragments

import android.app.DatePickerDialog
import android.app.DatePickerDialog.OnDateSetListener
import android.app.TimePickerDialog
import android.app.TimePickerDialog.OnTimeSetListener
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.DatePicker
import android.widget.TimePicker
import com.company.todoapp.database.MyDataBase
import com.company.todoapp.databinding.FragmentEditBinding
import com.company.todoapp.ui.model.Todo
import com.company.todoapp.ui.utils.getFormattedDate
import com.company.todoapp.ui.utils.getFormattedTime
import java.util.Calendar
import kotlin.math.truncate


class EditFragment : androidx.fragment.app.Fragment() {
    val calendar: Calendar by lazy {
        Calendar.getInstance()
    }
    lateinit var binding: FragmentEditBinding
    lateinit var todo: Todo
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentEditBinding.inflate(inflater, container, false)
        todo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable("Todo", Todo::class.java)!!
        } else {
            arguments?.getParcelable("Todo")!!
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dataBind()
        binding.save.setOnClickListener {
            saveChange()
        }
        calendar.timeInMillis = todo.date
    }

    private fun dataBind() {
        binding.description.setText(todo.description)
        binding.selectDate.text = calendar.getFormattedDate()
        binding.selectTime.text = calendar.getFormattedTime()
        binding.title.setText(todo.title)
        binding.selectDate.setOnClickListener {
            val picker = DatePickerDialog(
                requireContext(), object : OnDateSetListener {
                    override fun onDateSet(
                        view: DatePicker?,
                        year: Int,
                        month: Int,
                        dayOfMonth: Int
                    ) {
                        calendar[Calendar.YEAR] = year
                        calendar[Calendar.MONTH] = month
                        calendar[Calendar.DAY_OF_MONTH] = dayOfMonth
                        bindDate()
                    }
                }, calendar[Calendar.YEAR],
                calendar[Calendar.MONTH],
                calendar[Calendar.DAY_OF_MONTH]
            )
            picker.show()
        }

        binding.selectTime.setOnClickListener {
            val picker = TimePickerDialog(requireContext(), object : OnTimeSetListener {
                override fun onTimeSet(view: TimePicker?, hour: Int, minute: Int) {
                    calendar.set(Calendar.HOUR, hour)
                    calendar.set(Calendar.MINUTE, minute)
                    bindTime()
                }


            }, calendar[Calendar.HOUR], calendar[Calendar.MINUTE], false)
            picker.show()
        }

    }
    fun saveChange() {
       if(!isValidForm()) return
        MyDataBase.getInstance().getTodoDao().updateTodo(
            todo.copy(
                title = binding.title.text.toString(),
                description = binding.description.text.toString(),
                date= calendar.timeInMillis
            )
        )
        parentFragmentManager.popBackStack()
    }
    fun isValidForm():Boolean{
        var isValid = true
        if(binding.title.text.toString().isEmpty()){
            binding.title.error = "Enter Valid title"
            isValid=false
        }else{
            binding.title.error =null
        }
        if(binding.description.text.toString().isEmpty()){
            binding.description.error = "Enter Valid title"
            isValid=false
        }else{
            binding.description.error =null
        }
        return isValid
    }
    private fun bindTime() {
        binding.selectTime.text = calendar.getFormattedTime()
    }

    private fun bindDate() {
        binding.selectDate.text = calendar.getFormattedDate()
    }
}
