package com.sidequest.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sidequest.app.data.SampleData
import com.sidequest.app.model.DiscoveryItem
import com.sidequest.app.model.MainTab
import com.sidequest.app.model.TodoItem
import com.sidequest.app.ui.screens.DiscoverScreen
import com.sidequest.app.ui.screens.ProofScreen
import com.sidequest.app.ui.screens.RouteScreen
import com.sidequest.app.ui.screens.TasksScreen
import com.sidequest.app.ui.theme.AppBackground
import com.sidequest.app.ui.theme.Forest
import com.sidequest.app.ui.theme.MutedInk
import com.sidequest.app.ui.theme.SurfaceWhite

@Composable
fun SideQuestApp() {
    var selectedTab by rememberSaveable { mutableStateOf(MainTab.Discover) }
    val tasks = remember { mutableStateListOf<TodoItem>().apply { addAll(SampleData.tasks()) } }
    val discoveries = remember { mutableStateListOf<DiscoveryItem>().apply { addAll(SampleData.discoveries()) } }
    var routeOrderIds by remember { mutableStateOf(emptyList<Long>()) }

    Scaffold(
        containerColor = AppBackground,
        bottomBar = {
            NavigationBar(
                containerColor = SurfaceWhite,
                tonalElevation = 0.dp,
            ) {
                MainTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { androidx.compose.material3.Icon(tab.icon(), contentDescription = tab.label) },
                        label = { Text(tab.label, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Forest,
                            selectedTextColor = Forest,
                            indicatorColor = Forest.copy(alpha = 0.10f),
                            unselectedIconColor = MutedInk,
                            unselectedTextColor = MutedInk,
                        ),
                    )
                }
            }
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                MainTab.Discover -> DiscoverScreen(
                    discoveries = discoveries,
                    taskCount = tasks.count { !it.isDone },
                    onAdd = { item ->
                        tasks.add(item.toTodoItem(nextId = (tasks.maxOfOrNull { it.id } ?: 0L) + 1L))
                        discoveries.removeAll { it.id == item.id }
                    },
                    onIgnore = { id -> discoveries.removeAll { it.id == id } },
                    onImportText = { rawText ->
                        val nextId = (tasks.maxOfOrNull { it.id } ?: 0L) + 1L
                        tasks.add(
                            TodoItem(
                                id = nextId,
                                title = "待确认事项",
                                category = "待确认",
                                dueText = "时间待识别",
                                place = "待补充地点",
                                sourceText = rawText,
                            ),
                        )
                        selectedTab = MainTab.Tasks
                    },
                )

                MainTab.Tasks -> TasksScreen(
                    tasks = tasks.toList(),
                    onToggle = { id ->
                        val index = tasks.indexOfFirst { it.id == id }
                        if (index >= 0) tasks[index] = tasks[index].copy(isDone = !tasks[index].isDone)
                    },
                    onDelete = { id -> tasks.removeAll { it.id == id } },
                    onUpdate = { updated ->
                        val index = tasks.indexOfFirst { it.id == updated.id }
                        if (index >= 0) tasks[index] = updated
                    },
                    onAdd = { title, place, due ->
                        val nextId = (tasks.maxOfOrNull { it.id } ?: 0L) + 1L
                        tasks.add(
                            TodoItem(
                                id = nextId,
                                title = title,
                                category = "其他",
                                dueText = due,
                                place = place,
                                sourceText = "由用户手动添加。",
                            ),
                        )
                    },
                )

                MainTab.Route -> RouteScreen(
                    tasks = tasks.toList(),
                    routeOrderIds = routeOrderIds,
                    onRouteOrderChange = { routeOrderIds = it },
                )
                MainTab.Proof -> ProofScreen(tasks = tasks.toList())
            }
        }
    }
}

private fun MainTab.icon(): ImageVector = when (this) {
    MainTab.Discover -> Icons.Outlined.Lightbulb
    MainTab.Tasks -> Icons.Outlined.Checklist
    MainTab.Route -> Icons.Outlined.Route
    MainTab.Proof -> Icons.Outlined.FactCheck
}

private fun DiscoveryItem.toTodoItem(nextId: Long) = TodoItem(
    id = nextId,
    title = title,
    category = category,
    dueText = dueText,
    place = place,
    sourceText = sourceText,
)
