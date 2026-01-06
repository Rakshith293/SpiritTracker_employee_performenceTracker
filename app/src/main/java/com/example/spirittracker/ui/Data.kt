package com.example.spirittracker.ui

import android.content.Context
import androidx.compose.runtime.mutableStateListOf

// Data classes for the application
data class Employee(
    val id: String,
    val name: String,
    val email: String,
    val role: String,
    val rating: Int,
    val initials: String,
    val avatarColor: Long
)

data class LeaveRequest(
    val id: String,
    val employeeName: String,
    val reason: String,
    var status: String, // "Pending", "Approved", "Rejected"
    val requestDate: String,
    var approvedBy: String? = null
)

data class Task(
    val id: String,
    val title: String,
    val assignedTo: String,
    val assignedBy: String,
    val dueDate: String,
    val priority: String,
    var status: String
)

// In-memory data repository for dummy data
object DataRepository {
    val leaveRequests = mutableStateListOf<LeaveRequest>()
    val tasks = mutableStateListOf<Task>()
    val employees = mutableStateListOf<Employee>()
    var currentEmployee: Employee? = null

    fun init(context: Context) {
        // Clear any existing data
        employees.clear()
        tasks.clear()
        leaveRequests.clear()

        // Add dummy employees
        val employeeList = listOf(
            Employee("1", "Prathik MJ", "prathik@gmail.com", "Backend Developer", 5, "PM", 0xFF2196F3),
            Employee("2", "Shiva Balan", "shiva@gmail.com", "Frontend Developer", 4, "SB", 0xFF009688),
            Employee("3", "Dinesh", "dinesh@gmail.com", "Designer", 5, "DI", 0xFFE91E63),
            Employee("4", "Madan", "madan@gmail.com", "QA Engineer", 4, "MA", 0xFF673AB7),
            Employee("5", "Sanjeev", "sanjeev@gmail.com", "Senior Software Engineer", 5, "SA", 0xFF3F51B5),
            Employee("6", "Ram", "ram@gmail.com", "Product Manager", 5, "RA", 0xFFFFC107)
        )
        employees.addAll(employeeList)

        // Add dummy tasks
        val taskList = listOf(
            Task("T1", "Fix login bug", "Prathik MJ", "Ram", "2025-12-20", "High", "Pending"),
            Task("T2", "Design new dashboard", "Dinesh", "Ram", "2025-12-22", "High", "In Progress"),
            Task("T3", "Test payment flow", "Madan", "Ram", "2025-12-24", "Medium", "Pending"),
            Task("T4", "Implement settings screen", "Shiva Balan", "Ram", "2025-12-26", "Low", "Completed"),
            Task("T5", "Refactor database schema", "Sanjeev", "Ram", "2025-12-28", "High", "Pending")
        )
        tasks.addAll(taskList)

        // Add dummy leave requests
        val leaveRequestList = listOf(
            LeaveRequest("LR1", "Prathik MJ", "Family function", "Pending", "2025-12-10", null),
            LeaveRequest("LR2", "Shiva Balan", "Vacation", "Approved", "2025-12-11", "Ram"),
            LeaveRequest("LR3", "Dinesh", "Personal work", "Rejected", "2025-12-12", "Ram"),
            LeaveRequest("LR4", "Madan", "Sick leave", "Pending", "2025-12-13", null)
        )
        leaveRequests.addAll(leaveRequestList)

        // Set a default current user for testing the employee portal
        currentEmployee = employees.find { it.name == "Prathik MJ" }
    }
}
