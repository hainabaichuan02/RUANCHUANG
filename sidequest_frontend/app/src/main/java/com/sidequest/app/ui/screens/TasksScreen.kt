package com.sidequest.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sidequest.app.model.TodoItem
import com.sidequest.app.ui.components.PageTitle
import com.sidequest.app.ui.components.SectionTitle
import com.sidequest.app.ui.components.SoftPill
import com.sidequest.app.ui.components.SurfaceCard
import com.sidequest.app.ui.theme.Forest
import com.sidequest.app.ui.theme.Ink
import com.sidequest.app.ui.theme.MutedInk
import com.sidequest.app.ui.theme.Mint
import com.sidequest.app.ui.theme.OrangeSoft
import com.sidequest.app.ui.theme.WarmOrange

private enum class TaskFilter(val label: String) {
    All("全部"), Active("待完成"), Done("已完成")
}

@Composable
fun TasksScreen(
    tasks: List<TodoItem>,
    onToggle: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    onUpdate: (TodoItem) -> Unit,
    onAdd: (String, String, String) -> Unit,
) {
    var selectedFilter by remember { mutableStateOf(TaskFilter.All) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editingTask by remember { mutableStateOf<TodoItem?>(null) }
    val visibleTasks = when (selectedFilter) {
        TaskFilter.All -> tasks
        TaskFilter.Active -> tasks.filterNot { it.isDone }
        TaskFilter.Done -> tasks.filter { it.isDone }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        PageTitle("YOUR CHECKLIST", "待办清单", "把要做的事放在一起，按自己的节奏完成。")

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SummaryTile("全部事项", "${tasks.size}", Modifier.weight(1f))
            SummaryTile("待完成", "${tasks.count { !it.isDone }}", Modifier.weight(1f))
            SummaryTile("已完成", "${tasks.count { it.isDone }}", Modifier.weight(1f))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SectionTitle("我的事项")
            Button(
                onClick = { showAddDialog = true },
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 13.dp, vertical = 8.dp),
            ) {
                androidx.compose.material3.Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Text(" 新增", fontSize = 12.sp)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFFEAEFEA)).padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            TaskFilter.entries.forEach { filter ->
                val selected = selectedFilter == filter
                TextButton(
                    onClick = { selectedFilter = filter },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(11.dp),
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = if (selected) Color.White else Color.Transparent,
                        contentColor = if (selected) Forest else MutedInk,
                    ),
                ) {
                    Text(filter.label, fontSize = 12.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
                }
            }
        }

        if (visibleTasks.isEmpty()) {
            SurfaceCard {
                Column(Modifier.fillMaxWidth().padding(26.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("这里暂时空空的", color = Ink, fontWeight = FontWeight.SemiBold)
                    Text("完成或新增事项后，会在这里看到。", color = MutedInk, fontSize = 12.sp)
                }
            }
        } else {
            visibleTasks.forEach { item ->
                TaskCard(
                    item = item,
                    onToggle = { onToggle(item.id) },
                    onEdit = { editingTask = item },
                    onDelete = { onDelete(item.id) },
                )
            }
        }
        Text("事项数据目前保存在页面状态中，后续可替换为 Room 本地数据库。", color = MutedInk, fontSize = 10.sp)
        Spacer(Modifier.height(8.dp))
    }

    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, place, due ->
                onAdd(title, place, due)
                showAddDialog = false
            },
        )
    }

    editingTask?.let { item ->
        EditTaskDialog(
            item = item,
            onDismiss = { editingTask = null },
            onConfirm = { updated ->
                onUpdate(updated)
                editingTask = null
            },
        )
    }
}

@Composable
private fun SummaryTile(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.clip(RoundedCornerShape(17.dp)).background(Color.White).padding(horizontal = 12.dp, vertical = 13.dp),
    ) {
        Text(value, color = Forest, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text(label, color = MutedInk, fontSize = 10.sp)
    }
}

@Composable
private fun TaskCard(
    item: TodoItem,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    SurfaceCard {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 13.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(
                checked = item.isDone,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(checkedColor = Forest, uncheckedColor = MutedInk),
                modifier = Modifier.size(36.dp),
            )
            Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(
                        item.title,
                        color = if (item.isDone) MutedInk else Ink,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    SoftPill(item.category, background = if (item.isDone) Mint else OrangeSoft, foreground = if (item.isDone) Forest else WarmOrange)
                }
                Spacer(Modifier.height(7.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.material3.Icon(Icons.Outlined.Schedule, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(13.dp))
                    Text("  ${item.dueText}", color = MutedInk, fontSize = 11.sp)
                }
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.material3.Icon(Icons.Outlined.Place, contentDescription = null, tint = Forest, modifier = Modifier.size(13.dp))
                    Text("  ${item.place}", color = MutedInk, fontSize = 11.sp)
                }
            }
            androidx.compose.material3.IconButton(onClick = onEdit, modifier = Modifier.size(34.dp)) {
                androidx.compose.material3.Icon(Icons.Outlined.Edit, contentDescription = "编辑", tint = MutedInk, modifier = Modifier.size(17.dp))
            }
            androidx.compose.material3.IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                androidx.compose.material3.Icon(Icons.Outlined.DeleteOutline, contentDescription = "删除", tint = MutedInk, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun AddTaskDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var place by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("今天") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("新增待办", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("事项名称") }, singleLine = true)
                OutlinedTextField(value = place, onValueChange = { place = it }, label = { Text("地点（可选）") }, singleLine = true)
                OutlinedTextField(value = due, onValueChange = { due = it }, label = { Text("时间（可选）") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(
                onClick = { if (title.isNotBlank()) onConfirm(title.trim(), place.ifBlank { "待补充地点" }, due.ifBlank { "时间待定" }) },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
            ) { Text("保存") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("取消") } },
    )
}

@Composable
private fun EditTaskDialog(
    item: TodoItem,
    onDismiss: () -> Unit,
    onConfirm: (TodoItem) -> Unit,
) {
    var title by remember(item.id) { mutableStateOf(item.title) }
    var category by remember(item.id) { mutableStateOf(item.category) }
    var place by remember(item.id) { mutableStateOf(item.place) }
    var due by remember(item.id) { mutableStateOf(item.dueText) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("编辑待办", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("事项名称") }, singleLine = true)
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("分类") }, singleLine = true)
                OutlinedTextField(value = place, onValueChange = { place = it }, label = { Text("地点") }, singleLine = true)
                OutlinedTextField(value = due, onValueChange = { due = it }, label = { Text("时间") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onConfirm(
                            item.copy(
                                title = title.trim(),
                                category = category.ifBlank { "其他" },
                                place = place.ifBlank { "待补充地点" },
                                dueText = due.ifBlank { "时间待定" },
                            ),
                        )
                    }
                },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
            ) { Text("保存修改") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("取消") } },
    )
}
