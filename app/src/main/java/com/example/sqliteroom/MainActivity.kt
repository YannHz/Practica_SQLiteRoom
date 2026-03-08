package com.example.sqliteroom

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: ReminderViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val database = ReminderDatabase.getDatabase(this)
        val dao = database.reminderDao()

        val factory = ReminderViewModel.ReminderViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory).get(ReminderViewModel::class.java)

        viewModel.insert(Reminder(text = "Comprar leche", isCompleted = false))

        viewModel.allReminders.observe(this) { reminders ->
            reminders.forEach {
                println("Recordatorio: ${it.text} (Completado: ${it.isCompleted})")
            }
        }
    }
}