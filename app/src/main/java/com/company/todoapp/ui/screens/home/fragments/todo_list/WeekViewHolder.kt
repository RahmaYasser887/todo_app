package com.company.todoapp.ui.screens.home.fragments.todo_list

import android.view.View
import com.company.todoapp.databinding.CalendarWeekHeaderBinding
import com.kizitonwose.calendar.view.ViewContainer

class WeekViewHolder(view: View):ViewContainer(view) {
    val week = CalendarWeekHeaderBinding.bind(view).calendarDayName
}