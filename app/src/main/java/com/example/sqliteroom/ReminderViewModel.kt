package com.example.sqliteroom

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ReminderViewModel(private val dao: ReminderDao) : ViewModel() {

    val allReminders: LiveData<List<Reminder>> = dao.getAllReminders()

    fun insert(reminder: Reminder) = viewModelScope.launch {
        dao.insert(reminder)
    }

    fun update(reminder: Reminder) = viewModelScope.launch {
        dao.update(reminder)
    }

    fun delete(reminder: Reminder) = viewModelScope.launch {
        dao.delete(reminder)
    }

    class ReminderViewModelFactory(private val dao: ReminderDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ReminderViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return ReminderViewModel(dao) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}