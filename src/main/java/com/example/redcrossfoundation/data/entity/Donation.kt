package com.example.redcrossfoundation.data.entity

import androidx.room.Entity
import androidx.compose.runtime.Immutable
import androidx.room.PrimaryKey

@Entity(tableName = "donations")
@Immutable
data class Donation(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val campaignId: Long,
    val amount: Double,
    val donorName: String,
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val paymentMethod: String = "Card",
    val isAnonymous: Boolean = false
)

