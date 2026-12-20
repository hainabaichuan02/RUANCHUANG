package com.sidequest.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sidequest.app.model.DiscoveryItem
import com.sidequest.app.ui.components.ImportTextDialog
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

@Composable
fun DiscoverScreen(
    discoveries: List<DiscoveryItem>,
    taskCount: Int,
    onAdd: (DiscoveryItem) -> Unit,
    onIgnore: (Long) -> Unit,
    onImportText: (String) -> Unit,
) {
    var showImportDialog by remember { mutableStateOf(false) }
    val dayLabel = remember { java.time.LocalDate.now().dayOfWeek.name }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("$dayLabel · MAKE IT EASY", color = Forest, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
                Spacer(Modifier.height(5.dp))
                Text("把小事，顺手办好。", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .size(43.dp)
                    .clip(CircleShape)
                    .background(Mint),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Outlined.NotificationsActive, contentDescription = "通知", tint = Forest)
            }
        }

        HeroCard(taskCount = taskCount)

        OutlinedButton(
            onClick = { showImportDialog = true },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(15.dp),
            border = BorderStroke(1.dp, Forest.copy(alpha = 0.22f)),
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White, contentColor = Forest),
        ) {
            Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(17.dp))
            Text("  粘贴消息 / 手动导入", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                SectionTitle("帮你发现的小事", "查看全部")
                Text("从消息里整理出值得顺手处理的事项", color = MutedInk, fontSize = 12.sp)
            }
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(OrangeSoft)
                    .padding(9.dp),
            ) {
                Icon(Icons.Outlined.AutoAwesome, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(18.dp))
            }
        }

        if (discoveries.isEmpty()) {
            SurfaceCard {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(Icons.Outlined.AutoAwesome, contentDescription = null, tint = Forest, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.height(10.dp))
                    Text("暂时没有新发现", color = Ink, fontWeight = FontWeight.SemiBold)
                    Text("有新的待办线索时，会出现在这里。", color = MutedInk, fontSize = 12.sp)
                }
            }
        } else {
            discoveries.forEach { item ->
                DiscoveryCard(
                    item = item,
                    onAdd = { onAdd(item) },
                    onIgnore = { onIgnore(item.id) },
                )
            }
        }

        Text("提示：当前展示的是前端演示数据，后续会接入真实信息来源。", color = MutedInk, fontSize = 10.sp)
        Spacer(Modifier.height(8.dp))
    }

    if (showImportDialog) {
        ImportTextDialog(
            onDismiss = { showImportDialog = false },
            onConfirm = { rawText ->
                onImportText(rawText)
                showImportDialog = false
            },
        )
    }
}

@Composable
private fun HeroCard(taskCount: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF2F7059), Color(0xFF5D997C))))
            .padding(20.dp),
    ) {
        Column {
            SoftPill("TODAY · 顺手计划", background = Color.White.copy(alpha = 0.18f), foreground = Color.White)
            Spacer(Modifier.height(15.dp))
            Text("今天的节奏，\n刚刚好。", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold, lineHeight = 31.sp)
            Spacer(Modifier.height(8.dp))
            Text("把零碎提醒变成清晰的小行动。", color = Color.White.copy(alpha = 0.82f), fontSize = 12.sp)
            Spacer(Modifier.height(19.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("待处理事项", color = Color.White.copy(alpha = 0.75f), fontSize = 11.sp)
                    Text("$taskCount 件", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.17f))
                        .padding(12.dp),
                ) {
                    Icon(Icons.Outlined.ArrowForward, contentDescription = null, tint = Color.White)
                }
            }
        }
    }
}

@Composable
private fun DiscoveryCard(
    item: DiscoveryItem,
    onAdd: () -> Unit,
    onIgnore: () -> Unit,
) {
    SurfaceCard {
        Column(modifier = Modifier.padding(17.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SoftPill(item.category)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onIgnore, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Outlined.Close, contentDescription = "忽略", tint = MutedInk, modifier = Modifier.size(17.dp))
                }
            }
            Spacer(Modifier.height(9.dp))
            Text(item.title, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(5.dp))
            Text(item.description, color = MutedInk, fontSize = 12.sp)
            Spacer(Modifier.height(13.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Schedule, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(14.dp))
                    Text("  ${item.dueText}", color = MutedInk, fontSize = 11.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Place, contentDescription = null, tint = Forest, modifier = Modifier.size(14.dp))
                    Text("  ${item.place}", color = MutedInk, fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(15.dp))
            Button(
                onClick = onAdd,
                modifier = Modifier.fillMaxWidth().height(44.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
            ) {
                Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(17.dp))
                Text("加入待办清单", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
