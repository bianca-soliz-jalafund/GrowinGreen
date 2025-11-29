package com.example.finalproyect.presentation.community

enum class LeaderboardFilter(val title: String, val field: String) {
    GENERAL("General", "totalPoints"),
    WATERING("Riego", "wateringScore"),
    SOCIAL("Social", "socialScore")
}