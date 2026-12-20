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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Source
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

@Composable
fun ProofScreen(tasks: List<TodoItem>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        PageTitle("SOURCE & REVIEW", "来源与复盘", "每一件待办，都能找到它从哪里来。")

        SurfaceCard {
            Row(
                modifier = Modifier.fillMaxWidth().padding(17.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.size(43.dp).clip(CircleShape).background(Mint),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Outlined.Lock, contentDescription = null, tint = Forest, modifier = Modifier.size(21.dp))
                }
                Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                    Text("来源可回溯", color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("查看事项对应的原始文本与处理状态", color = MutedInk, fontSize = 11.sp)
                }
                SoftPill("演示模式", background = OrangeSoft, foreground = WarmOrange)
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                SectionTitle("事项来源")
                Text("点开事项前，可以先核对原始信息", color = MutedInk, fontSize = 11.sp)
            }
            Icon(Icons.Outlined.ReceiptLong, contentDescription = null, tint = Forest, modifier = Modifier.size(20.dp))
        }

        if (tasks.isEmpty()) {
            SurfaceCard {
                Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("还没有来源记录", color = Ink, fontWeight = FontWeight.SemiBold)
                    Text("添加事项后，相关来源会展示在这里。", color = MutedInk, fontSize = 12.sp)
                }
            }
        } else {
            tasks.forEach { item ->
                SurfaceCard {
                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text("${item.category} · ${item.dueText}", color = MutedInk, fontSize = 10.sp)
                            }
                            SoftPill(
                                text = if (item.isDone) "已完成" else "待处理",
                                background = if (item.isDone) Mint else OrangeSoft,
                                foreground = if (item.isDone) Forest else WarmOrange,
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Source, contentDescription = null, tint = Forest, modifier = Modifier.size(14.dp))
                            Text("  原始来源文本", color = Forest, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.height(7.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(13.dp)).background(Color(0xFFF5F7F4)).padding(12.dp),
                        ) {
                            Text(item.sourceText, color = Ink, fontSize = 12.sp, lineHeight = 19.sp)
                        }
                    }
                }
            }
        }

        SurfaceCard {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.History, contentDescription = null, tint = WarmOrange, modifier = Modifier.size(18.dp))
                    Text("  小小复盘", color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ReviewMetric("已完成", tasks.count { it.isDone }.toString(), Modifier.weight(1f))
                    ReviewMetric("待处理", tasks.count { !it.isDone }.toString(), Modifier.weight(1f))
                    ReviewMetric("总事项", tasks.size.toString(), Modifier.weight(1f))
                }
                Spacer(Modifier.height(9.dp))
                Text("完成事项后，可以回到这里查看自己的处理情况。", color = MutedInk, fontSize = 10.sp)
            }
        }
        Text("当前原文为内置演示样例；后续将接入真实来源关联与隐私处理逻辑。", color = MutedInk, fontSize = 10.sp)
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ReviewMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.clip(RoundedCornerShape(14.dp)).background(Color(0xFFF5F7F4)).padding(11.dp)) {
        Text(value, color = Forest, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Text(label, color = MutedInk, fontSize = 10.sp)
    }
}
