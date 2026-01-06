package com.example.spirittracker.ui

import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spirittracker.ui.theme.SpiritTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaveRequestsScreen(onMenuClick: () -> Unit) {
    val context = LocalContext.current
    val leaveRequests = remember { DataRepository.leaveRequests }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Leave Requests", color = Color(0xFF2196F3), fontWeight = FontWeight.Bold, fontSize = 24.sp) },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        BadgedBox(badge = { Badge { Text("3") } }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (leaveRequests.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Email, contentDescription = "No Requests", tint = Color.Gray, modifier = Modifier.size(64.dp))
                            Text("No leave requests to review.", color = Color.Gray, fontSize = 16.sp)
                        }
                    }
                }
            } else {
                items(leaveRequests) { request ->
                    LeaveRequestCard(
                        request = request,
                        onApprove = {
                            val index = leaveRequests.indexOfFirst { it.id == request.id }
                            if (index != -1) {
                                leaveRequests[index] = leaveRequests[index].copy(
                                    status = "Approved",
                                    approvedBy = "HR Manager"
                                )
                                Toast.makeText(
                                    context,
                                    "Leave approved for ${request.employeeName}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        onReject = {
                            val index = leaveRequests.indexOfFirst { it.id == request.id }
                            if (index != -1) {
                                leaveRequests[index] = leaveRequests[index].copy(
                                    status = "Rejected",
                                    approvedBy = "HR Manager"
                                )
                                Toast.makeText(
                                    context,
                                    "Leave rejected for ${request.employeeName}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LeaveRequestCard(
    request: LeaveRequest,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = request.employeeName ?: "Unknown Employee",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = when(request.status) {
                        "Pending" -> Color(0xFFFFF3E0)
                        "Approved" -> Color(0xFFC8E6C9)
                        "Rejected" -> Color(0xFFFFCDD2)
                        else -> Color.LightGray
                    }
                ) {
                    Text(
                        text = request.status,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = when(request.status) {
                            "Pending" -> Color(0xFFE65100)
                            "Approved" -> Color(0xFF2E7D32)
                            "Rejected" -> Color(0xFFC62828)
                            else -> Color.DarkGray
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "Reason: ${request.reason}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            
            Text(
                text = "Submitted: ${request.requestDate}",
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
            
            if (request.status == "Pending") {
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onApprove,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4CAF50)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Approve",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Approve", fontSize = 14.sp)
                    }
                    
                    Button(
                        onClick = onReject,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF44336)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Reject",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Reject", fontSize = 14.sp)
                    }
                }
            }
            
            if (request.status != "Pending" && request.approvedBy != null) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = Color.LightGray,
                    thickness = 1.dp
                )
                Text(
                    text = "${request.status} by ${request.approvedBy}",
                    fontSize = 12.sp,
                    color = Color.Gray,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LeaveRequestsScreenPreview() {
    SpiritTrackerTheme {
        LeaveRequestsScreen(onMenuClick = {})
    }
}
