package com.example.redcrossfoundation.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.redcrossfoundation.data.dao.CampaignDao
import com.example.redcrossfoundation.data.dao.DonationDao
import com.example.redcrossfoundation.data.dao.UserDao
import com.example.redcrossfoundation.data.entity.Campaign
import com.example.redcrossfoundation.data.entity.Donation
import com.example.redcrossfoundation.data.entity.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

@Database(
    entities = [Campaign::class, User::class, Donation::class],
    version = 1,
    exportSchema = false
)
abstract class RedCrossDatabase : RoomDatabase() {
    
    abstract fun campaignDao(): CampaignDao
    abstract fun userDao(): UserDao
    abstract fun donationDao(): DonationDao
    
    companion object {
        @Volatile
        private var INSTANCE: RedCrossDatabase? = null
        
        fun getDatabase(context: Context): RedCrossDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RedCrossDatabase::class.java,
                    "red_cross_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
    
    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database)
                }
            }
        }
        
        suspend fun populateDatabase(database: RedCrossDatabase) {
            val campaignDao = database.campaignDao()
            val userDao = database.userDao()
            val donationDao = database.donationDao()
            
            // Get current time
            val now = System.currentTimeMillis()
            val oneDay = TimeUnit.DAYS.toMillis(1)
            
            // Create sample users
            val sampleUsers = listOf(
                User(
                    id = 1,
                    fullName = "John Doe",
                    email = "john@example.com",
                    password = "password123",
                    phoneNumber = "+27 11 123 4567",
                    totalDonations = 1250.0,
                    donationCount = 3,
                    volunteerHours = 12,
                    livesImpacted = 8,
                    isVolunteer = true,
                    isDonor = true
                ),
                User(
                    id = 2,
                    fullName = "Sarah Johnson",
                    email = "sarah@example.com",
                    password = "password123",
                    phoneNumber = "+27 11 234 5678",
                    totalDonations = 2500.0,
                    donationCount = 5,
                    volunteerHours = 24,
                    livesImpacted = 15,
                    isVolunteer = true,
                    isDonor = true
                )
            )
            
            userDao.insertUser(sampleUsers[0])
            userDao.insertUser(sampleUsers[1])
            
            // Create sample campaigns with realistic Red Cross data
            val sampleCampaigns = listOf(
                Campaign(
                    id = 1,
                    title = "Flood Relief - Eastern Cape",
                    subtitle = "Emergency Disaster Response",
                    description = "Severe flooding has devastated communities in the Eastern Cape, leaving thousands of families without shelter, clean water, or basic necessities. The Red Cross is on the ground providing emergency shelter, food, water, medical care, and psychosocial support. Your donation helps restore hope and dignity to affected families.",
                    category = "Disaster Relief",
                    location = "Eastern Cape",
                    targetAmount = 70000.0,
                    raisedAmount = 45000.0,
                    startDate = now - (10 * oneDay),
                    endDate = now + (15 * oneDay),
                    isUrgent = true,
                    isActive = true,
                    beneficiariesCount = 180,
                    donorsCount = 250,
                    volunteersNeeded = 30
                ),
                Campaign(
                    id = 2,
                    title = "Blood Donation Drive - JHB",
                    subtitle = "Critical Blood Shortage",
                    description = "Hospitals across Johannesburg are experiencing a critical blood shortage. Blood donations save lives every day - for accident victims, surgery patients, cancer treatments, and emergencies. Join us at our mobile donation center and become a lifesaver today.",
                    category = "Blood Drive",
                    location = "Johannesburg",
                    targetAmount = 500.0, // 500 units
                    raisedAmount = 230.0,  // 230 units donated
                    startDate = now - (5 * oneDay),
                    endDate = now + (10 * oneDay),
                    isUrgent = true,
                    isActive = true,
                    beneficiariesCount = 0,
                    donorsCount = 230,
                    volunteersNeeded = 15
                ),
                Campaign(
                    id = 3,
                    title = "Medical Supplies - Rural Clinics",
                    subtitle = "Healthcare Support Program",
                    description = "Rural health clinics in underserved communities desperately need medical supplies, equipment, and medications. Your contribution helps provide essential healthcare to thousands of people who would otherwise go without treatment.",
                    category = "Medical Aid",
                    location = "KwaZulu-Natal",
                    targetAmount = 100000.0,
                    raisedAmount = 60000.0,
                    startDate = now - (20 * oneDay),
                    endDate = now + (40 * oneDay),
                    isUrgent = false,
                    isActive = true,
                    beneficiariesCount = 500,
                    donorsCount = 180,
                    volunteersNeeded = 20
                ),
                Campaign(
                    id = 4,
                    title = "Volunteer Training Program",
                    subtitle = "Community First Responders",
                    description = "Train community members in first aid, disaster preparedness, and emergency response. These volunteers become the first line of defense during crises, saving lives in their own communities. Support includes training materials, certification, and equipment.",
                    category = "Volunteer",
                    location = "Nationwide",
                    targetAmount = 100.0, // 100 volunteers
                    raisedAmount = 45.0,   // 45 trained
                    startDate = now - (15 * oneDay),
                    endDate = now + (75 * oneDay),
                    isUrgent = false,
                    isActive = true,
                    beneficiariesCount = 1000,
                    donorsCount = 45,
                    volunteersNeeded = 100
                ),
                Campaign(
                    id = 5,
                    title = "Winter Warmth Initiative",
                    subtitle = "Blanket & Clothing Drive",
                    description = "Winter is harsh for homeless families and vulnerable communities. We distribute blankets, warm clothing, hot meals, and temporary shelter. Every contribution provides warmth and comfort to someone in desperate need during the coldest months.",
                    category = "Disaster Relief",
                    location = "Gauteng",
                    targetAmount = 50000.0,
                    raisedAmount = 35000.0,
                    startDate = now - (7 * oneDay),
                    endDate = now + (60 * oneDay),
                    isUrgent = false,
                    isActive = true,
                    beneficiariesCount = 300,
                    donorsCount = 120,
                    volunteersNeeded = 25
                ),
                Campaign(
                    id = 6,
                    title = "Child Nutrition Program",
                    subtitle = "Fighting Child Malnutrition",
                    description = "Thousands of children suffer from malnutrition in impoverished areas. Our program provides nutritious meals, supplements, and education to families. Help us ensure every child has access to the nutrition they need to grow healthy and strong.",
                    category = "Medical Aid",
                    location = "Limpopo",
                    targetAmount = 80000.0,
                    raisedAmount = 42000.0,
                    startDate = now - (30 * oneDay),
                    endDate = now + (90 * oneDay),
                    isUrgent = false,
                    isActive = true,
                    beneficiariesCount = 450,
                    donorsCount = 95,
                    volunteersNeeded = 18
                ),
                Campaign(
                    id = 7,
                    title = "Wildfire Emergency Relief",
                    subtitle = "Urgent Disaster Response",
                    description = "Wildfires have destroyed homes and displaced hundreds of families in the Western Cape. Immediate assistance needed for emergency shelter, food, water, medical care, and rebuilding support. Time is critical - every donation helps families start over.",
                    category = "Disaster Relief",
                    location = "Western Cape",
                    targetAmount = 120000.0,
                    raisedAmount = 68000.0,
                    startDate = now - (3 * oneDay),
                    endDate = now + (20 * oneDay),
                    isUrgent = true,
                    isActive = true,
                    beneficiariesCount = 220,
                    donorsCount = 340,
                    volunteersNeeded = 40
                ),
                Campaign(
                    id = 8,
                    title = "Mobile Health Clinic",
                    subtitle = "Healthcare on Wheels",
                    description = "Our mobile health clinic brings medical care to remote areas with no access to hospitals. Services include check-ups, vaccinations, chronic disease management, and maternal health. Fund this essential service reaching thousands monthly.",
                    category = "Medical Aid",
                    location = "Northern Cape",
                    targetAmount = 150000.0,
                    raisedAmount = 89000.0,
                    startDate = now - (45 * oneDay),
                    endDate = now + (120 * oneDay),
                    isUrgent = false,
                    isActive = true,
                    beneficiariesCount = 800,
                    donorsCount = 210,
                    volunteersNeeded = 35
                )
            )
            
            campaignDao.insertCampaigns(sampleCampaigns)
            
            // Create sample donations
            val sampleDonations = listOf(
                Donation(userId = 1, campaignId = 1, amount = 500.0, donorName = "John Doe", message = "Stay strong!"),
                Donation(userId = 1, campaignId = 3, amount = 250.0, donorName = "John Doe", message = "For healthcare"),
                Donation(userId = 1, campaignId = 5, amount = 500.0, donorName = "John Doe", message = "Winter warmth"),
                Donation(userId = 2, campaignId = 1, amount = 1000.0, donorName = "Sarah Johnson", message = "Sending love and support"),
                Donation(userId = 2, campaignId = 2, amount = 500.0, donorName = "Sarah Johnson", message = "Save lives"),
                Donation(userId = 2, campaignId = 7, amount = 1000.0, donorName = "Sarah Johnson", message = "Urgent help needed")
            )
            
            donationDao.insertDonations(sampleDonations)
        }
    }
}

