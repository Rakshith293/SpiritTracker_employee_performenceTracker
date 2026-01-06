@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.spirittracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spirittracker.ui.theme.SpiritTrackerTheme

@Composable
fun TasksScreen(onMenuClick: () -> Unit) {
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tasks") },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }, containerColor = MaterialTheme.colorScheme.secondary) {
                Icon(Icons.Default.Add, contentDescription = "Add Task", tint = Color.White)
            }
        }
    ) {
        LazyColumn(modifier = Modifier.padding(it).padding(16.dp)) {
            items(DataRepository.tasks) { task ->
                TaskCard(task = task)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (showDialog) {
            AddTaskDialog(onDismiss = { showDialog = false }) {
                showDialog = false
            }
        }
    }
}

@Composable
fun AddTaskDialog(onDismiss: () -> Unit, onTaskAdded: () -> Unit) {
    var title by remember { mutableStateOf("") }
    var assignedTo by remember { mutableStateOf("") }
    var dueDate by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("Medium") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Task") },
        text = {
            Column {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
                Spacer(modifier = Modifier.height(8.dp))
                EmployeeDropdown(selectedEmployee = assignedTo, onEmployeeSelected = { assignedTo = it })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = dueDate, onValueChange = { dueDate = it }, label = { Text("Due Date (YYYY-MM-DD)") })
                Spacer(modifier = Modifier.height(8.dp))
                PriorityDropdown(selectedPriority = priority, onPrioritySelected = { priority = it })
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val newTask = Task(
                        id = (DataRepository.tasks.size + 1).toString(),
                        title = title,
                        assignedTo = assignedTo,
                        assignedBy = "HR Manager",
                        dueDate = dueDate,
                        priority = priority,
                        status = "Pending"
                    )
                    DataRepository.tasks.add(newTask)
                    onTaskAdded()
                }
            ) {
                Text("Add Task")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun EmployeeDropdown(selectedEmployee: String, onEmployeeSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = selectedEmployee,
            onValueChange = {},
            readOnly = true,
            label = { Text("Assign To") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DataRepository.employees.forEach {
                DropdownMenuItem(text = { Text(it.name) }, onClick = {
                    onEmployeeSelected(it.name)
                    expanded = false
                })
            }
        }
    }
}

@Composable
fun PriorityDropdown(selectedPriority: String, onPrioritySelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val priorities = listOf("High", "Medium", "Low")

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
        OutlinedTextField(
            value = selectedPriority,
            onValueChange = {},
            readOnly = true,
            label = { Text("Priority") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            priorities.forEach {
                DropdownMenuItem(text = { Text(it) }, onClick = {
                    onPrioritySelected(it)
                    expanded = false
                })
            }
        }
    }
}


@Composable
fun TaskCard(task: Task) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = task.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Assigned to: ${task.assignedTo}", fontSize = 14.sp, color = Color.Gray)
            Text(text = "Due: ${task.dueDate} | Priority: ${task.priority}", fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            StatusBadge(status = task.status)
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (backgroundColor, textColor) = when (status) {
        "In Progress" -> Color(0xFFC8E6C9) to Color(0xFF388E3C)
        "Pending" -> Color(0xFFFFE0B2) to Color(0xFFF57C00)
        "Approved" -> Color(0xFFC8E6C9) to Color(0xFF388E3C)
        "Rejected" -> Color(0xFFFFCDD2) to Color(0xFFD32F2F)
        "Completed" -> Color(0xFFB2EBF2) to Color(0xFF00796B)
        else -> Color.Gray to Color.White
    }

    Text(
        text = status,
        color = textColor,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun TasksScreenPreview() {
    SpiritTrackerTheme {
        TasksScreen(onMenuClick = {})
    }
}
