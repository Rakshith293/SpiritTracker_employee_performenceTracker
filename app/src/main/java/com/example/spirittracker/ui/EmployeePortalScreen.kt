package com.example.spirittracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spirittracker.ui.theme.SpiritTrackerTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.runtime.mutableIntStateOf
import androidx.navigation.NavController

@Composable
fun EmployeePortalScreen(navController: NavController) {
    val currentEmployee = DataRepository.currentEmployee
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (currentEmployee != null) {
            WelcomeHeader(currentEmployee.name)
        } else {
            WelcomeHeader("Employee")
        }
        AttendanceCard()
        TasksCard()
        RequestLeaveCard(navController)
        RequestStatusCard()
        CalendarCard()
    }
}

@Composable
fun WelcomeHeader(name: String) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text("Hello, $name!", fontWeight = FontWeight.Bold, fontSize = 28.sp)
        Text("Have a productive day ahead.", fontSize = 16.sp, color = Color.Gray)
    }
}

@Composable
fun AttendanceCard() {
    var clockInTime by remember { mutableStateOf<String?>(null) }
    var clockOutTime by remember { mutableStateOf<String?>(null) }
    var isClockedIn by remember { mutableStateOf(false) }
    var workingSeconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(isClockedIn) {
        if (isClockedIn) {
            while (isClockedIn) {
                delay(1000)
                workingSeconds++
            }
        }
    }

    DashboardCard(
        icon = Icons.Default.Schedule,
        title = "Attendance",
        badge = { Badge(text = "Today", color = Color(0xFFC8E6C9)) }
    ) {
        Column {
             Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                TimeDisplay("Clock In", clockInTime ?: "--:--")
                TimeDisplay("Clock Out", clockOutTime ?: "--:--")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (!isClockedIn) {
                            clockInTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                            isClockedIn = true
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isClockedIn
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Clock In")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clock In")
                }
                Button(
                    onClick = {
                        if (isClockedIn) {
                            clockOutTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                            isClockedIn = false
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = if (isClockedIn) MaterialTheme.colorScheme.primary else Color.LightGray),
                    shape = RoundedCornerShape(12.dp),
                    enabled = isClockedIn
                ) {
                    Icon(Icons.Default.Pause, contentDescription = "Clock Out")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clock Out")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(6.dp).background(MaterialTheme.colorScheme.primary, CircleShape))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Working Time: ${formatSeconds(workingSeconds)}", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
            }
        }
    }
}

fun formatSeconds(seconds: Int): String {
    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    val remainingSeconds = seconds % 60
    return "%02d:%02d:%02d".format(hours, minutes, remainingSeconds)
}


@Composable
fun TimeDisplay(label: String, time: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Text(time, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun TasksCard() {
    val myTasks = DataRepository.tasks.filter { it.assignedTo == DataRepository.currentEmployee?.name }
    DashboardCard(
        icon = Icons.Default.Checklist,
        title = "Tasks",
        badge = { Badge(text = "${myTasks.size} New", color = if (myTasks.isEmpty()) Color(0xFFC8E6C9) else Color(0xFFFFCDD2)) }
    ) {
        if (myTasks.isEmpty()) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            ) {
                Icon(Icons.Default.Inbox, contentDescription = "No Tasks", tint = Color.LightGray, modifier = Modifier.size(48.dp))
                Text("No pending tasks assigned to you.", color = Color.Gray)
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                myTasks.forEach { task ->
                    TaskItem(task)
                }
            }
        }
    }
}


@Composable
fun TaskItem(task: Task) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(task.title, fontWeight = FontWeight.Bold)
            Text("Assigned by: ${task.assignedBy}", fontSize = 12.sp, color = Color.Gray)
            Text("Due: ${task.dueDate}", fontSize = 12.sp, color = Color.Gray)
        }
        StatusBadge(task.status)
    }
}

@Composable
fun RequestLeaveCard(navController: NavController) {
    DashboardCard(icon = Icons.Default.CalendarToday, title = "Request Leave") {
        Column {
            Button(
                onClick = { navController.navigate("submit_leave_request") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC8E6C9))
            ) {
                Text("Submit Leave Request", color = Color.DarkGray)
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Submit", tint = Color.DarkGray)
            }
        }
    }
}

@Composable
fun RequestStatusCard() {
    val myLeaveRequests = DataRepository.leaveRequests.filter { it.employeeName == DataRepository.currentEmployee?.name }

    DashboardCard(icon = Icons.Default.Description, title = "Request Status") {
        if (myLeaveRequests.isEmpty()) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.QueryBuilder, contentDescription = "No Requests", tint = Color.Gray)
                Text("No active leave requests.", color = Color.Gray)
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                myLeaveRequests.forEach { request ->
                    LeaveRequestItem(request)
                }
            }
        }
    }
}


@Composable
fun LeaveRequestItem(request: LeaveRequest) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(request.reason, fontWeight = FontWeight.Bold)
            Text("Requested on: ${request.requestDate}", fontSize = 12.sp, color = Color.Gray)
            if (request.approvedBy != null) {
                Text("Processed by: ${request.approvedBy}", fontSize = 12.sp, color = Color.Gray)
            }
        }
        StatusBadge(request.status)
    }
}

@Composable
fun CalendarCard() {
    DashboardCard(icon = Icons.Default.CalendarMonth, title = "Calendar") {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("December 2025", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Row {
                    IconButton(onClick = { }) { Icon(Icons.Default.ChevronLeft, "Previous Month") }
                    IconButton(onClick = { }) { Icon(Icons.Default.ChevronRight, "Next Month") }
                }
            }
            val daysOfWeek = listOf("S", "M", "T", "W", "T", "F", "S")
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                daysOfWeek.forEach { day ->
                    Text(day, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(vertical = 8.dp))
                }
            }
            val days = (1..31).toList()
            val firstDayOffset = 1 // Monday
            val totalCells = days.size + firstDayOffset
            val rows = (totalCells + 6) / 7
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                for (week in 0 until rows) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        for (dayOfWeek in 0 until 7) {
                            val cellIndex = week * 7 + dayOfWeek
                            val dayOfMonth = cellIndex - firstDayOffset + 1
                            Box(
                                modifier = Modifier.weight(1f).padding(2.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                if (dayOfMonth in 1..31) {
                                    Text(
                                        text = "$dayOfMonth",
                                        textAlign = TextAlign.Center,
                                        color = if (dayOfMonth == 14) Color.White else Color.DarkGray,
                                        modifier = if (dayOfMonth == 14) Modifier.clip(CircleShape).background(MaterialTheme.colorScheme.primary).padding(8.dp) else Modifier.padding(8.dp)
                                    )
                                } else {
                                    Spacer(Modifier.padding(8.dp).size(24.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardCard(
    icon: ImageVector,
    title: String,
    badge: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.weight(1f))
                badge?.invoke()
            }
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun Badge(text: String, color: Color) {
    Text(
        text = text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(color).padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun EmployeePortalScreenPreview() {
    SpiritTrackerTheme {
       // EmployeePortalScreen()
    }
}
