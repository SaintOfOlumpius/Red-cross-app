package com.example.redcrossfoundation.data.dao

import androidx.room.*
import com.example.redcrossfoundation.data.entity.Campaign
import kotlinx.coroutines.flow.Flow

@Dao
interface CampaignDao {
    @Query("SELECT * FROM campaigns WHERE isActive = 1 ORDER BY isUrgent DESC, startDate DESC")
    fun getAllActiveCampaigns(): Flow<List<Campaign>>
    
    @Query("SELECT * FROM campaigns WHERE id = :campaignId")
    fun getCampaignById(campaignId: Long): Flow<Campaign?>
    
    @Query("SELECT * FROM campaigns WHERE category = :category AND isActive = 1 ORDER BY isUrgent DESC, startDate DESC")
    fun getCampaignsByCategory(category: String): Flow<List<Campaign>>
    
    @Query("SELECT * FROM campaigns WHERE isUrgent = 1 AND isActive = 1 ORDER BY endDate ASC")
    fun getUrgentCampaigns(): Flow<List<Campaign>>
    
    @Query("SELECT * FROM campaigns WHERE title LIKE '%' || :searchQuery || '%' OR description LIKE '%' || :searchQuery || '%'")
    fun searchCampaigns(searchQuery: String): Flow<List<Campaign>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCampaign(campaign: Campaign): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCampaigns(campaigns: List<Campaign>)
    
    @Update
    suspend fun updateCampaign(campaign: Campaign)

    @Query("UPDATE campaigns SET raisedAmount = raisedAmount + :amount, donorsCount = donorsCount + 1 WHERE id = :campaignId")
    suspend fun addDonation(campaignId: Long, amount: Double)
}

