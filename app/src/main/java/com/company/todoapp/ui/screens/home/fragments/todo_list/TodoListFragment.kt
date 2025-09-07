package com.company.todoapp.ui.screens.home.fragments.todo_list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.company.todoapp.R
import com.company.todoapp.database.MyDataBase
import com.company.todoapp.databinding.FragmentTodoListBinding
import com.company.todoapp.ui.model.Todo
import com.company.todoapp.ui.screens.home.fragments.EditFragment
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.kizitonwose.calendar.core.Week
import com.kizitonwose.calendar.core.WeekDay
import com.kizitonwose.calendar.core.WeekDayPosition
import com.kizitonwose.calendar.core.atStartOfMonth
import com.kizitonwose.calendar.core.firstDayOfWeekFromLocale
import com.kizitonwose.calendar.view.DaySize
import com.kizitonwose.calendar.view.WeekDayBinder
import com.kizitonwose.calendar.view.WeekHeaderFooterBinder
import java.time.Instant
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId

class TodoListFragment :BottomSheetDialogFragment() {
    lateinit var binding:FragmentTodoListBinding
     var adapter= ToDoAdapter(emptyList())
     var selectedDate = WeekDay(date = LocalDate.now(), position = WeekDayPosition.InDate)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTodoListBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initTodoRecyclerView()
        refreshTodoList()
        initCalendarView()
    }

    private fun initCalendarView() {
        binding.calendarView.dayBinder = object : WeekDayBinder<DayViewHolder>{
            override fun bind(container: DayViewHolder, data: WeekDay) {
                if(selectedDate.date.compareTo(data.date)==0){
                    container.view.backgroundTintList=
                        ContextCompat.getColorStateList(requireContext(),R.color.blue)
                }else{
                    container.view.backgroundTintList=
                        ContextCompat.getColorStateList(requireContext(),R.color.white)
                }
                container.textView.text=data.date.dayOfMonth.toString()
                container.nameView.text=data.date.dayOfWeek.name
                container.view.setOnClickListener {
                    var tempDate=selectedDate
                    selectedDate=data
                    binding.calendarView.notifyDayChanged(tempDate)
                    binding.calendarView.notifyDayChanged(data)
                    refreshTodoList()
                }
            }

            override fun create(view: View)= DayViewHolder (view)

        }
        binding.calendarView.daySize=DaySize.FreeForm
        val currentMonth = YearMonth.now()
        val startMonth = currentMonth.minusMonths(12)
        val endMonth = currentMonth.plusMonths(12)
        val firstDayOfWeek = firstDayOfWeekFromLocale()
        binding.calendarView.setup(startMonth.atStartOfMonth(),endMonth.atStartOfMonth(),firstDayOfWeek)
        //binding.calendarView.scrollToWeek(localDate.now())
        binding.calendarView.weekHeaderBinder = object : WeekHeaderFooterBinder<WeekViewHolder>{
            override fun bind(container: WeekViewHolder, data: Week) {
               container.week.text="${data.days[0].date.month.name} - ${data.days[0].date.year}"
            }

            override fun create(view: View)=WeekViewHolder (view)

        }
    }

    fun refreshTodoList() {

            var todos = MyDataBase.getInstance().getTodoDao().getAllTodos()
            todos = todos.filter {
                val todoDate = Instant.ofEpochMilli(it.date)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate()

            return@filter todoDate.year==selectedDate.date.year
                    && todoDate.month==selectedDate.date.month
                    && todoDate.dayOfMonth==selectedDate.date.dayOfMonth
        }
        adapter.submitList(todos)
    }

    private fun initTodoRecyclerView() {
        adapter.ItemClickListener = object : ToDoAdapter.ItemClickListeners{
            override fun onItemClick(todo: Todo) {
              // val todos= MyDataBase.getInstance().getTodoDao().getTodoById(todo.id)
                 arguments?.putParcelable("todo",todo)
                parentFragmentManager.beginTransaction().replace(R.id.fragment_container,
                    EditFragment::class.java,Bundle().apply { putParcelable("Todo",todo) }
                ).commit()
            }

            override fun onDoneClick(todo: Todo) {
                MyDataBase.getInstance().getTodoDao().updateTodo(todo)
            }

            override fun onDeleteClick(todo: Todo) {
                MyDataBase.getInstance().getTodoDao().deleteTodo(todo)
                refreshTodoList()
            }

        }
        binding.todoRv.adapter=adapter

    }
}