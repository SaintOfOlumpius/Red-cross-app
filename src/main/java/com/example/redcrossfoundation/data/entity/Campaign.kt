package com.example.redcrossfoundation.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "campaigns")
data class Campaign(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val subtitle: String,
    val description: String,
    val category: String, // Blood Drive, Disaster Relief, Medical Aid, Volunteer
    val location: String,
    val targetAmount: Double,
    val raisedAmount: Double,
    val startDate: Long,
    val endDate: Long,
    val isUrgent: Boolean = false,
    val isActive: Boolean = true,
    val beneficiariesCount: Int = 0,
    val donorsCount: Int = 0,
    val volunteersNeeded: Int = 0,
    val imageUrl: String = ""
) {
    val progress: Float
        get() = if (targetAmount > 0) (raisedAmount / targetAmount).toFloat() else 0f
    
    val daysLeft: Int
        get() = ((endDate - System.currentTimeMillis()) / (1000 * 60 * 60 * 24)).toInt()
}

