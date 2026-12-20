package com.sidequest.app.model

data class TodoItem(
    val id: Long,
    val title: String,
    val category: String,
    val dueText: String,
    val place: String,
    val sourceText: String,
    val isDone: Boolean = false,
)

data class DiscoveryItem(
    val id: Long,
    val title: String,
    val description: String,
    val category: String,
    val dueText: String,
    val place: String,
    val sourceText: String,
)

enum class MainTab(val label: String) {
    Discover("发现"),
    Tasks("清单"),
    Route("路线"),
    Proof("自证"),
}
