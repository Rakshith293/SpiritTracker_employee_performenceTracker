package com.example.spirittracker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spirittracker.ui.theme.SpiritTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(onMenuClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reports", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        },
        bottomBar = {
            Button(
                onClick = { /* TODO: Export action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
                    Icon(Icons.Default.Download, contentDescription = "Download", tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Export Reports", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5)),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item { EmployeeStatisticsCard() }
            item { TaskOverviewCard() }
            item { LeaveRequestsSummaryCard() }
            item { DepartmentDistributionCard() }
        }
    }
}

@Composable
fun EmployeeStatisticsCard() {
    ReportCard(icon = Icons.Default.Groups, title = "Employee Statistics") {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryStatBox("6", "Total", Color(0xFF0D47A1), Color(0xFFE3F2FD), Modifier.weight(1f))
            SummaryStatBox("6", "Active", Color(0xFF1B5E20), Color(0xFFC8E6C9), Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            SummaryStatBox("2", "On Leave", Color(0xFFE65100), Color(0xFFFFE0B2), Modifier.weight(0.5f).fillMaxWidth(0.5f))
        }
    }
}

@Composable
fun TaskOverviewCard() {
    ReportCard(icon = Icons.Default.Task, title = "Task Overview") {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryStatBox("3", "Total Tasks", Color.Black, Color(0xFFECEFF1), Modifier.weight(1f))
            SummaryStatBox("2", "In Progress", Color(0xFF1B5E20), Color(0xFFC8E6C9), Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryStatBox("1", "Pending", Color(0xFFE65100), Color(0xFFFFE0B2), Modifier.weight(1f))
            SummaryStatBox("0", "Completed", Color(0xFF0D47A1), Color(0xFFE3F2FD), Modifier.weight(1f))
        }
    }
}

@Composable
fun LeaveRequestsSummaryCard() {
    ReportCard(icon = Icons.Default.DateRange, title = "Leave Requests Summary") {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryStatBox("6", "Total Requests", Color(0xFF0D47A1), Color(0xFFECEFF1), Modifier.weight(1f))
            SummaryStatBox("2", "Approved", Color(0xFF1B5E20), Color(0xFFC8E6C9), Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryStatBox("3", "Rejected", Color(0xFFB71C1C), Color(0xFFFFCDD2), Modifier.weight(1f))
            SummaryStatBox("1", "Pending", Color(0xFFE65100), Color(0xFFFFE0B2), Modifier.weight(1f))
        }
    }
}

@Composable
fun DepartmentDistributionCard() {
    val departments = listOf(
        DepartmentStat("Software Development", 1f / 7f, Color(0xFF2196F3), "1"),
        DepartmentStat("IT Support & Admin", 2f / 7f, Color(0xFF4CAF50), "2"),
        DepartmentStat("Sales", 1f / 7f, Color(0xFFFFC107), "1"),
        DepartmentStat("UI/UX & Creative", 1f / 7f, Color(0xFF9C27B0), "1"),
        DepartmentStat("Cloud & DevOps", 1f / 7f, Color(0xFFF44336), "1")
    )
    ReportCard(icon = Icons.AutoMirrored.Filled.TrendingUp, title = "Department Distribution") {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            departments.forEach { department ->
                DepartmentProgressBar(department.name, department.progress, department.color, department.count)
            }
        }
    }
}

@Composable
fun ReportCard(icon: ImageVector, title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun SummaryStatBox(value: String, label: String, valueColor: Color, backgroundColor: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = valueColor)
            Text(text = label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

data class DepartmentStat(val name: String, val progress: Float, val color: Color, val count: String)

@Composable
fun DepartmentProgressBar(department: String, progress: Float, progressColor: Color, count: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text(department, modifier = Modifier.weight(1f), fontSize = 14.sp, color = Color.DarkGray)
        Spacer(modifier = Modifier.width(16.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFF0F0F0))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(progressColor)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = count, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun ReportsScreenPreview() {
    SpiritTrackerTheme {
        ReportsScreen(onMenuClick = {})
    }
}
