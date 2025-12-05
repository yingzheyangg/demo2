package com.example.demo2.data.repository

import com.example.demo2.data.model.InfoItem

class InfoRepository {
    fun getInfoList(): List<InfoItem> = listOf(
        InfoItem("最新动态", "人工智能热点动态与趋势解读", "2025-11-21"),
        InfoItem("编程", "高效Kotlin技巧与最佳实践", "2025-11-20"),
        InfoItem("翻译", "技术文章翻译精选", "2025-11-19"),
        InfoItem("社区", "社区活动预告与回顾", "2025-11-18")
    )
}

