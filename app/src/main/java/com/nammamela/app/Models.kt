package com.nammamela.app

import androidx.compose.ui.graphics.Color

data class DramaShow(
    val id: Int,
    val title: String,
    val troupe: String,
    val village: String,
    val date: String,
    val language: String,
    val price: Int,
    val description: String,
    val bookedSeats: Set<String>
)

data class ApplauseComment(
    val author: String,
    val village: String,
    val message: String,
    val rating: Int
)

data class Ticket(
    val id: String,
    val show: DramaShow,
    val seats: Set<String>,
    val totalAmount: Int,
    val bookingTime: String
)

data class Offer(
    val title: String,
    val description: String,
    val color: Color
)
