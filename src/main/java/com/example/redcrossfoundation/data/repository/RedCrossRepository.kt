package com.example.redcrossfoundation.data.repository

import com.example.redcrossfoundation.data.dao.CampaignDao
import com.example.redcrossfoundation.data.dao.DonationDao
import com.example.redcrossfoundation.data.dao.UserDao
import com.example.redcrossfoundation.data.entity.Campaign
import com.example.redcrossfoundation.data.entity.Donation
import com.example.redcrossfoundation.data.entity.User
import kotlinx.coroutines.flow.Flow

class RedCrossRepository(
    private val campaignDao: CampaignDao,
    private val userDao: UserDao,
    private val donationDao: DonationDao
) {
    
    // Campaign Operations
    fun getAllActiveCampaigns(): Flow<List<Campaign>> = campaignDao.getAllActiveCampaigns()
    
    fun getCampaignById(campaignId: Long): Flow<Campaign?> = campaignDao.getCampaignById(campaignId)
    
    fun getCampaignsByCategory(category: String): Flow<List<Campaign>> =
        if (category == "All") campaignDao.getAllActiveCampaigns()
        else campaignDao.getCampaignsByCategory(category)
    
    fun getUrgentCampaigns(): Flow<List<Campaign>> = campaignDao.getUrgentCampaigns()
    
    fun searchCampaigns(query: String): Flow<List<Campaign>> = campaignDao.searchCampaigns(query)
    
    suspend fun insertCampaign(campaign: Campaign) = campaignDao.insertCampaign(campaign)
    
    suspend fun updateCampaign(campaign: Campaign) = campaignDao.updateCampaign(campaign)
    
    suspend fun makeDonation(campaignId: Long, amount: Double, donation: Donation) {
        donationDao.insertDonation(donation)
        campaignDao.addDonation(campaignId, amount)
        userDao.addDonationToUser(donation.userId, amount)
    }
    
    // User Operations
    fun getUserById(userId: Long): Flow<User?> = userDao.getUserById(userId)
    
    suspend fun getUserByEmail(email: String): User? = userDao.getUserByEmail(email)
    
    suspend fun login(email: String, password: String): User? = userDao.login(email, password)
    
    suspend fun registerUser(user: User): Long = userDao.insertUser(user)
    
    suspend fun updateUser(user: User) = userDao.updateUser(user)
    
    // Donation Operations
    fun getAllDonations(): Flow<List<Donation>> = donationDao.getAllDonations()
    
    fun getDonationsByCampaign(campaignId: Long): Flow<List<Donation>> =
        donationDao.getDonationsByCampaign(campaignId)
    
    fun getDonationsByUser(userId: Long): Flow<List<Donation>> =
        donationDao.getDonationsByUser(userId)
    
    fun getRecentDonationsForCampaign(campaignId: Long): Flow<List<Donation>> =
        donationDao.getRecentDonationsForCampaign(campaignId)
    
    fun getTotalDonationsForCampaign(campaignId: Long): Flow<Double?> =
        donationDao.getTotalDonationsForCampaign(campaignId)
}

