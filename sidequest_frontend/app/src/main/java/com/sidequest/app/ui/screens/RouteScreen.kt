package com.sidequest.app.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sidequest.app.model.TodoItem
import com.sidequest.app.ui.components.PageTitle
import com.sidequest.app.ui.components.SectionTitle
import com.sidequest.app.ui.components.SurfaceCard
import com.sidequest.app.ui.theme.Forest
import com.sidequest.app.ui.theme.Ink
import com.sidequest.app.ui.theme.MutedInk
import com.sidequest.app.ui.theme.Mint
import com.sidequest.app.ui.theme.WarmOrange

@Composable
fun RouteScreen(
    tasks: List<TodoItem>,
    routeOrderIds: List<Long>,
    onRouteOrderChange: (List<Long>) -> Unit,
) {
    val activeTasks = tasks.filterNot { it.isDone }
    val activeIds = activeTasks.map { it.id }
    val orderedIds = routeOrderIds.filter { it in activeIds } + activeIds.filterNot { it in routeOrderIds }
    val routeStops = orderedIds.mapNotNull { id -> activeTasks.find { it.id == id } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF5F7F4))
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        PageTitle("YOUR SIDE ROUTE", "顺路去完成", "把要去的地方排在一起，少绕一点路。")

        MapPreview(stopCount = routeStops.size)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                SectionTitle("今日路线")
                Text("可以用右侧箭头调整地点顺序", color = MutedInk, fontSize = 11.sp)
            }
            Row(
                modifier = Modifier.clip(CircleShape).background(Mint).padding(horizontal = 11.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.Route, contentDescription = null, tint = Forest, modifier = Modifier.size(14.dp))
                Text(" ${routeStops.size} 站", color = Forest, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        if (routeStops.isEmpty()) {
            SurfaceCard {
                Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("还没有可规划的地点", color = Ink, fontWeight = FontWeight.SemiBold)
                    Text("先在清单中添加带有地点的事项。", color = MutedInk, fontSize = 12.sp)
                }
            }
        } else {
            routeStops.forEachIndexed { index, item ->
                RouteStopCard(
                    index = index,
                    item = item,
                    canMoveUp = index > 0,
                    canMoveDown = index < routeStops.lastIndex,
                    onMoveUp = {
                        if (index > 0) {
                            val reordered = routeStops.toMutableList()
                            val current = reordered.removeAt(index)
                            reordered.add(index - 1, current)
                            onRouteOrderChange(reordered.map { it.id })
                        }
                    },
                    onMoveDown = {
                        if (index < routeStops.lastIndex) {
                            val reordered = routeStops.toMutableList()
                            val current = reordered.removeAt(index)
                            reordered.add(index + 1, current)
                            onRouteOrderChange(reordered.map { it.id })
                        }
                    },
                )
            }
        }

        Text("当前路线为前端演示排序，不代表真实道路距离或导航结果。", color = MutedInk, fontSize = 10.sp)
        Spacer(Modifier.height(6.dp))
    }
}

@Composable
private fun MapPreview(stopCount: Int) {
    val estimate = if (stopCount == 0) "暂无路线" else "约 ${stopCount * 10 + 5} 分钟"
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(178.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFEAF1EC)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val road = Color(0xFFD7E2D9)
            val path = Path().apply {
                moveTo(w * 0.08f, h * 0.72f)
                cubicTo(w * 0.22f, h * 0.55f, w * 0.28f, h * 0.35f, w * 0.43f, h * 0.48f)
                cubicTo(w * 0.60f, h * 0.64f, w * 0.68f, h * 0.25f, w * 0.91f, h * 0.32f)
            }
            drawLine(road, Offset(0f, h * 0.18f), Offset(w, h * 0.08f), strokeWidth = 17f)
            drawLine(road, Offset(w * 0.12f, h), Offset(w * 0.45f, 0f), strokeWidth = 12f)
            drawLine(road, Offset(w * 0.73f, h), Offset(w * 0.62f, 0f), strokeWidth = 15f)
            drawPath(path, color = Forest, style = Stroke(width = 7f))
            val points = listOf(
                Offset(w * 0.08f, h * 0.72f),
                Offset(w * 0.43f, h * 0.48f),
                Offset(w * 0.91f, h * 0.32f),
            )
            points.take(stopCount.coerceAtMost(3)).forEachIndexed { index, point ->
                drawCircle(Color.White, radius = 14f, center = point)
                drawCircle(if (index == 0) WarmOrange else Forest, radius = 9f, center = point)
            }
        }
        Column(modifier = Modifier.align(Alignment.TopStart).padding(15.dp)) {
            Text("路线预览", color = Ink, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text("示意地图", color = MutedInk, fontSize = 10.sp)
        }
        Row(
            modifier = Modifier.align(Alignment.BottomEnd).padding(13.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.9f)).padding(horizontal = 11.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Outlined.AccessTime, contentDescription = null, tint = Forest, modifier = Modifier.size(13.dp))
            Text(" $estimate", color = Ink, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun RouteStopCard(
    index: Int,
    item: TodoItem,
    canMoveUp: Boolean,
    canMoveDown: Boolean,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
) {
    SurfaceCard {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(31.dp).clip(CircleShape).background(if (index == 0) Forest else Mint),
                contentAlignment = Alignment.Center,
            ) {
                Text("${index + 1}", color = if (index == 0) Color.White else Forest, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Column(modifier = Modifier.weight(1f).padding(start = 11.dp)) {
                Text(item.title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Place, contentDescription = null, tint = Forest, modifier = Modifier.size(13.dp))
                    Text(" ${item.place} · ${item.dueText}", color = MutedInk, fontSize = 10.sp)
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onMoveUp, enabled = canMoveUp, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Outlined.ArrowUpward, contentDescription = "上移", tint = if (canMoveUp) Forest else Color.LightGray, modifier = Modifier.size(16.dp))
                }
                IconButton(onClick = onMoveDown, enabled = canMoveDown, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Outlined.ArrowDownward, contentDescription = "下移", tint = if (canMoveDown) Forest else Color.LightGray, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}
