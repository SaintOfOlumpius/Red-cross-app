package com.example.redcrossfoundation.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fullName: String,
    val email: String,
    val password: String, // In production, this should be hashed
    val phoneNumber: String = "",
    val totalDonations: Double = 0.0,
    val donationCount: Int = 0,
    val volunteerHours: Int = 0,
    val livesImpacted: Int = 0,
    val joinedDate: Long = System.currentTimeMillis(),
    val isVolunteer: Boolean = false,
    val isDonor: Boolean = false,
    val profileImageUrl: String = ""
)

