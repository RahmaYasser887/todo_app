package com.company.todoapp.ui.screens.home.fragments.todo_list

import android.view.View
import com.company.todoapp.databinding.CalendarDayBinding
import com.kizitonwose.calendar.view.ViewContainer

class DayViewHolder(view:View):ViewContainer(view) {
    val textView=CalendarDayBinding.bind(view).calendarDayText
    val nameView=CalendarDayBinding.bind(view).calendarDayName
}