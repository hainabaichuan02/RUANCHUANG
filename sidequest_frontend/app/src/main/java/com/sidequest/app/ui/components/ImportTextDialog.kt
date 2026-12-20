package com.sidequest.app.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sidequest.app.ui.theme.Forest
import com.sidequest.app.ui.theme.MutedInk

@Composable
fun ImportTextDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var rawText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("导入一段信息", fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text(
                    "把短信、通知或其他文本粘贴到这里。当前为前端演示，提交后会生成一条待确认事项。",
                    color = MutedInk,
                    fontSize = 12.sp,
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = rawText,
                    onValueChange = { rawText = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    placeholder = { Text("例如：您的快递已到达南门驿站，请及时取件。") },
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { if (rawText.isNotBlank()) onConfirm(rawText.trim()) },
                enabled = rawText.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
            ) {
                Text("生成待确认事项")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        },
    )
}
