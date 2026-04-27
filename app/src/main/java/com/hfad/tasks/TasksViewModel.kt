package com.hfad.tasks

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TasksViewModel(val dao: TaskDao) : ViewModel() {
    val newTaskName = MutableLiveData<String>("")

    fun addTask() {
        val name = newTaskName.value ?: ""
        if (name.isNotBlank()) {
            viewModelScope.launch {
                val task = TaskEntity()
                task.taskName = name
                dao.insert(task)
                newTaskName.value = ""
            }
        }
    }
}
