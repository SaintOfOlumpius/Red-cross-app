package com.example.redcrossfoundation.data.dao

import androidx.room.*
import com.example.redcrossfoundation.data.entity.Donation
import kotlinx.coroutines.flow.Flow

@Dao
interface DonationDao {
    @Query("SELECT * FROM donations ORDER BY timestamp DESC")
    fun getAllDonations(): Flow<List<Donation>>
    
    @Query("SELECT * FROM donations WHERE campaignId = :campaignId ORDER BY timestamp DESC")
    fun getDonationsByCampaign(campaignId: Long): Flow<List<Donation>>
    
    @Query("SELECT * FROM donations WHERE userId = :userId ORDER BY timestamp DESC")
    fun getDonationsByUser(userId: Long): Flow<List<Donation>>
    
    @Query("SELECT SUM(amount) FROM donations WHERE campaignId = :campaignId")
    fun getTotalDonationsForCampaign(campaignId: Long): Flow<Double?>
    
    @Query("SELECT SUM(amount) FROM donations WHERE userId = :userId")
    fun getTotalDonationsByUser(userId: Long): Flow<Double?>
    
    @Query("SELECT * FROM donations WHERE campaignId = :campaignId ORDER BY timestamp DESC LIMIT 10")
    fun getRecentDonationsForCampaign(campaignId: Long): Flow<List<Donation>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDonation(donation: Donation): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDonations(donations: List<Donation>)
    
    @Delete
    suspend fun deleteDonation(donation: Donation)
}

