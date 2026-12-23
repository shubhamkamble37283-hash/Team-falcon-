package com.example.shaktiaiops.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shaktiaiops.data.Task
import com.example.shaktiaiops.ui.theme.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShaktiAppScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()

    var taskTitle by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Health") }
    var selectedPriority by remember { mutableStateOf("normal") }
    var dueInput by remember {
        mutableStateOf(
            LocalDateTime.now().plusHours(4).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"))
        )
    }

    val categories = listOf("Health", "Logistics", "Personnel", "Security")
    val priorities = listOf("normal", "high", "critical")

    val openCount = tasks.count { !it.done }
    val todayCount = tasks.count { task ->
        if (task.done) false
        else {
            try {
                val dt = LocalDateTime.parse(task.due, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                val now = LocalDateTime.now()
                dt.toLocalDate() == now.toLocalDate()
            } catch (e: Exception) {
                false
            }
        }
    }
    val criticalCount = tasks.count { !it.done && it.priority == "critical" }

    Scaffold(
        topBar = {
            Surface(
                color = Navy,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = "TEAM FALCON",
                        color = Orange,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Shakti AI Operations",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        },
        containerColor = Cream
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Summary Cards Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        label = "Open tasks",
                        count = openCount,
                        modifier = Modifier.weight(1f)
                    )
                    SummaryCard(
                        label = "Today",
                        count = todayCount,
                        modifier = Modifier.weight(1f)
                    )
                    SummaryCard(
                        label = "Critical alerts",
                        count = criticalCount,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Workflow Console Form Panel
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Paper),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Line),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column {
                            Text(
                                text = "ARMY HEALTH",
                                color = Orange,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.2.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Workflow console",
                                color = Ink,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Task title input
                        OutlinedTextField(
                            value = taskTitle,
                            onValueChange = { if (it.length <= 100) taskTitle = it },
                            label = { Text("Task") },
                            placeholder = { Text("e.g. Inspect medical supplies") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Blue,
                                unfocusedBorderColor = Muted
                            )
                        )

                        // Category & Priority Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Category dropdown/selector
                            var categoryExpanded by remember { mutableStateOf(false) }
                            Box(modifier = Modifier.weight(1f)) {
                                OutlinedTextField(
                                    value = selectedCategory,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Category") },
                                    modifier = Modifier.fillMaxWidth(),
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded)
                                    },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Blue,
                                        unfocusedBorderColor = Muted
                                    )
                                )
                                DropdownMenu(
                                    expanded = categoryExpanded,
                                    onDismissRequest = { categoryExpanded = false }
                                ) {
                                    categories.forEach { cat ->
                                        DropdownMenuItem(
                                            text = { Text(cat) },
                                            onClick = {
                                                selectedCategory = cat
                                                categoryExpanded = false
                                            }
                                        )
                                    }
                                }
                                Surface(
                                    modifier = Modifier
                                        .matchParentSize()
                                        .padding(top = 8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .clickable { categoryExpanded = true },
                                    color = Color.Transparent
                                ) {}
                            }

                            // Priority dropdown/selector
                            var priorityExpanded by remember { mutableStateOf(false) }
                            Box(modifier = Modifier.weight(1f)) {
                                OutlinedTextField(
                                    value = selectedPriority.replaceFirstChar { it.uppercase() },
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Priority") },
                                    modifier = Modifier.fillMaxWidth(),
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = priorityExpanded)
                                    },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Blue,
                                        unfocusedBorderColor = Muted
                                    )
                                )
                                DropdownMenu(
                                    expanded = priorityExpanded,
                                    onDismissRequest = { priorityExpanded = false }
                                ) {
                                    priorities.forEach { pri ->
                                        DropdownMenuItem(
                                            text = { Text(pri.replaceFirstChar { it.uppercase() }) },
                                            onClick = {
                                                selectedPriority = pri
                                                priorityExpanded = false
                                            }
                                        )
                                    }
                                }
                                Surface(
                                    modifier = Modifier
                                        .matchParentSize()
                                        .padding(top = 8.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .clickable { priorityExpanded = true },
                                    color = Color.Transparent
                                ) {}
                            }
                        }

                        // Due date input
                        OutlinedTextField(
                            value = dueInput,
                            onValueChange = { dueInput = it },
                            label = { Text("Due (YYYY-MM-DDTHH:mm)") },
                            placeholder = { Text("2026-12-25T10:00") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Blue,
                                unfocusedBorderColor = Muted
                            )
                        )

                        Button(
                            onClick = {
                                if (taskTitle.isNotBlank()) {
                                    viewModel.addTask(
                                        title = taskTitle.trim(),
                                        category = selectedCategory,
                                        priority = selectedPriority,
                                        due = dueInput.ifBlank {
                                            LocalDateTime.now().plusDays(1)
                                                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                                        }
                                    )
                                    taskTitle = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Blue),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text("Add automated task", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Task Queue Panel
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Paper),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Line),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "OPERATIONS",
                                    color = Orange,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 1.2.sp
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Task queue",
                                    color = Ink,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            TextButton(onClick = { viewModel.clearCompleted() }) {
                                Text(
                                    text = "Clear done",
                                    color = Blue,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        if (tasks.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 40.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "No tasks in the queue.",
                                    color = Muted,
                                    fontSize = 14.sp
                                )
                            }
                        } else {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                tasks.forEach { task ->
                                    TaskItemCard(
                                        task = task,
                                        onToggle = { done -> viewModel.toggleTask(task.id, done) },
                                        onDelete = { viewModel.deleteTask(task.id) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Safety notice
            item {
                Surface(
                    color = Color(0xFFeaf3f3),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(0xFFbcd8d8)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Safety boundary: ",
                            color = Ink,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "this prototype supports administration and coordination only. It does not diagnose conditions or recommend medical treatment. Qualified personnel must handle clinical decisions.",
                            color = Muted,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(label: String, count: Int, modifier: Modifier = Modifier) {
    Surface(
        color = Paper,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Line),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                color = Muted,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = count.toString(),
                color = Blue,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TaskItemCard(
    task: Task,
    onToggle: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    val isCritical = task.priority.lowercase() == "critical"
    val isHigh = task.priority.lowercase() == "high"

    val borderColor = when {
        isCritical -> CriticalRed
        isHigh -> Orange
        else -> Line
    }

    val backgroundColor = if (isCritical && !task.done) CriticalBg else Paper

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Line),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 5.dp,
                color = borderColor,
                shape = RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp, topEnd = 0.dp, bottomEnd = 0.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = task.done,
                onCheckedChange = onToggle,
                colors = CheckboxDefaults.colors(checkedColor = Blue)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 2.dp)
            ) {
                Text(
                    text = task.title,
                    color = Ink,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    textDecoration = if (task.done) TextDecoration.LineThrough else null
                )
                Spacer(modifier = Modifier.height(4.dp))
                val formattedDue = try {
                    val dt = LocalDateTime.parse(task.due, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                    dt.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM))
                } catch (e: Exception) {
                    task.due
                }
                Text(
                    text = "${task.category} · $formattedDue · ${task.priority.uppercase()}",
                    color = Muted,
                    fontSize = 12.sp
                )
            }

            IconButton(
                onClick = onDelete,
                modifier = Modifier
                    .size(48.dp)
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete task",
                    tint = Color(0xFF8b3030)
                )
            }
        }
    }
}
