package com.example.shaktiaiops.ui

import androidx.lifecycle.ViewModel
import com.example.shaktiaiops.data.SampleTasks
import com.example.shaktiaiops.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.UUID

class TaskViewModel : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(SampleTasks.defaultTasks().sortedBy { it.due })
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun addTask(title: String, category: String, priority: String, due: String) {
        val newTask = Task(
            id = UUID.randomUUID().toString(),
            title = title,
            category = category,
            priority = priority.lowercase(),
            due = due,
            done = false
        )
        _tasks.update { current ->
            (current + newTask).sortedBy { it.due }
        }
    }

    fun toggleTask(id: String, done: Boolean) {
        _tasks.update { current ->
            current.map { if (it.id == id) it.copy(done = done) else it }
        }
    }

    fun deleteTask(id: String) {
        _tasks.update { current ->
            current.filter { it.id != id }
        }
    }

    fun clearCompleted() {
        _tasks.update { current ->
            current.filter { !it.done }
        }
    }
}
