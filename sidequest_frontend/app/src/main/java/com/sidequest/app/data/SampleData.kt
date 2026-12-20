package com.sidequest.app.data

import com.sidequest.app.model.DiscoveryItem
import com.sidequest.app.model.TodoItem

object SampleData {
    fun tasks() = listOf(
        TodoItem(
            id = 1L,
            title = "完成实验报告",
            category = "学习",
            dueText = "今天 21:00 前",
            place = "宿舍",
            sourceText = "课程群提醒：请在今天完成本周实验报告。",
        ),
        TodoItem(
            id = 2L,
            title = "购买洗衣液",
            category = "生活",
            dueText = "周五 20:00 前",
            place = "校内超市",
            sourceText = "由用户手动添加。",
        ),
        TodoItem(
            id = 3L,
            title = "缴纳宿舍电费",
            category = "缴费",
            dueText = "周三 20:00 前",
            place = "线上办理",
            sourceText = "宿舍电费余额较低，请及时充值，以免影响正常用电。",
            isDone = true,
        ),
    )

    fun discoveries() = listOf(
        DiscoveryItem(
            id = 101L,
            title = "去驿站取快递",
            description = "包裹已送达，顺路取一下",
            category = "快递",
            dueText = "今天 18:00 前",
            place = "南门菜鸟驿站",
            sourceText = "【物流通知】您的包裹已到达南门菜鸟驿站，请凭取件码及时取件。",
        ),
        DiscoveryItem(
            id = 102L,
            title = "归还图书",
            description = "借阅的图书即将到期",
            category = "校园",
            dueText = "明天 17:00 前",
            place = "学校图书馆",
            sourceText = "图书馆提醒：您借阅的《设计心理学》即将到期，请及时归还。",
        ),
    )
}
