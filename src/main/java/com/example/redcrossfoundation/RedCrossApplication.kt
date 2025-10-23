package com.example.redcrossfoundation

import android.app.Application
import com.example.redcrossfoundation.data.RedCrossDatabase
import com.example.redcrossfoundation.data.repository.RedCrossRepository

class RedCrossApplication : Application() {
    
    val database by lazy { RedCrossDatabase.getDatabase(this) }
    
    val repository by lazy {
        RedCrossRepository(
            database.campaignDao(),
            database.userDao(),
            database.donationDao()
        )
    }
}

