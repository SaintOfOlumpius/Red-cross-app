package com.example.redcrossfoundation.data.dao

import androidx.room.*
import com.example.redcrossfoundation.data.entity.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserById(userId: Long): Flow<User?>
    
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?
    
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): User?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User): Long
    
    @Update
    suspend fun updateUser(user: User)
    
    @Delete
    suspend fun deleteUser(user: User)
    
    @Query("UPDATE users SET totalDonations = totalDonations + :amount, donationCount = donationCount + 1 WHERE id = :userId")
    suspend fun addDonationToUser(userId: Long, amount: Double)
    
    @Query("UPDATE users SET volunteerHours = volunteerHours + :hours WHERE id = :userId")
    suspend fun addVolunteerHours(userId: Long, hours: Int)
}

