# Red Cross Foundation - Database Documentation

## ✅ Fully Functional Database with Generated Data

The app now has a complete **Room Database** with **realistic Red Cross campaign data** pre-populated!

---

## 📊 **Database Structure**

### **1. Entities (Tables)**

#### Campaign Entity
```kotlin
- id: Long (Primary Key)
- title: String
- subtitle: String  
- description: String
- category: String (Blood Drive, Disaster Relief, Medical Aid, Volunteer)
- location: String
- targetAmount: Double
- raisedAmount: Double
- startDate: Long
- endDate: Long
- isUrgent: Boolean
- isActive: Boolean
- beneficiariesCount: Int
- donorsCount: Int
- volunteersNeeded: Int
- imageUrl: String
```

**Computed Properties:**
- `progress`: Float - Calculates donation progress percentage
- `daysLeft`: Int - Calculates remaining days

#### User Entity
```kotlin
- id: Long (Primary Key)
- fullName: String
- email: String
- password: String
- phoneNumber: String
- totalDonations: Double
- donationCount: Int
- volunteerHours: Int
- livesImpacted: Int
- joinedDate: Long
- isVolunteer: Boolean
- isDonor: Boolean
- profileImageUrl: String
```

#### Donation Entity
```kotlin
- id: Long (Primary Key)
- userId: Long (Foreign Key)
- campaignId: Long (Foreign Key)
- amount: Double
- donorName: String
- message: String
- timestamp: Long
- paymentMethod: String
- isAnonymous: Boolean
```

---

## 🎯 **DAOs (Data Access Objects)**

### CampaignDao
- `getAllActiveCampaigns()` - Get all active campaigns
- `getCampaignById()` - Get specific campaign
- `getCampaignsByCategory()` - Filter by category
- `getUrgentCampaigns()` - Get urgent campaigns
- `searchCampaigns()` - Search by title/description
- `insertCampaign()` - Add new campaign
- `updateCampaign()` - Update campaign
- `addDonation()` - Record donation

### UserDao
- `getUserById()` - Get user details
- `getUserByEmail()` - Find user by email
- `login()` - Authenticate user
- `insertUser()` - Register new user
- `updateUser()` - Update user info
- `addDonationToUser()` - Update user stats
- `addVolunteerHours()` - Track volunteer time

### DonationDao
- `getAllDonations()` - Get all donations
- `getDonationsByCampaign()` - Campaign donations
- `getDonationsByUser()` - User donation history
- `getTotalDonationsForCampaign()` - Sum donations
- `getRecentDonationsForCampaign()` - Recent donations
- `insertDonation()` - Record donation

---

## 📦 **Pre-Generated Sample Data**

### **8 Active Campaigns:**

1. **Flood Relief - Eastern Cape** (URGENT)
   - Category: Disaster Relief
   - Raised: R45,000 / R70,000 (64%)
   - Beneficiaries: 180 families
   - Donors: 250+
   - 15 days left

2. **Blood Donation Drive - JHB** (URGENT)
   - Category: Blood Drive
   - Units: 230 / 500 (46%)
   - Critical shortage
   - 10 days left

3. **Medical Supplies - Rural Clinics**
   - Category: Medical Aid
   - Raised: R60,000 / R100,000 (60%)
   - Beneficiaries: 500 people
   - Donors: 180

4. **Volunteer Training Program**
   - Category: Volunteer
   - Trained: 45 / 100 (45%)
   - Beneficiaries: 1,000 people
   - Nationwide program

5. **Winter Warmth Initiative**
   - Category: Disaster Relief
   - Raised: R35,000 / R50,000 (70%)
   - Beneficiaries: 300 families
   - Gauteng region

6. **Child Nutrition Program**
   - Category: Medical Aid
   - Raised: R42,000 / R80,000 (53%)
   - Beneficiaries: 450 children
   - Limpopo province

7. **Wildfire Emergency Relief** (URGENT)
   - Category: Disaster Relief
   - Raised: R68,000 / R120,000 (57%)
   - Beneficiaries: 220 families
   - Donors: 340+
   - 20 days left

8. **Mobile Health Clinic**
   - Category: Medical Aid
   - Raised: R89,000 / R150,000 (59%)
   - Beneficiaries: 800 people monthly
   - Northern Cape

### **2 Demo Users:**

**User 1: John Doe**
- Email: john@example.com
- Password: password123
- Total Donations: R1,250.00
- Campaigns: 3
- Volunteer Hours: 12
- Lives Impacted: 8

**User 2: Sarah Johnson**
- Email: sarah@example.com
- Password: password123
- Total Donations: R2,500.00
- Campaigns: 5
- Volunteer Hours: 24
- Lives Impacted: 15

### **6 Sample Donations:**
- John → Flood Relief (R500)
- John → Medical Supplies (R250)
- John → Winter Warmth (R500)
- Sarah → Flood Relief (R1,000)
- Sarah → Blood Drive (R500)
- Sarah → Wildfire Relief (R1,000)

---

## 🏗️ **Architecture**

### Repository Pattern
```
RedCrossRepository
├── Campaign Operations
├── User Operations
└── Donation Operations
```

### ViewModels
```
CampaignViewModel
├── campaigns: StateFlow<List<Campaign>>
├── filteredCampaigns: StateFlow<List<Campaign>>
├── selectedCampaign: StateFlow<Campaign?>
├── searchQuery: StateFlow<String>
└── Methods: filterByCategory(), searchCampaigns()

UserViewModel
├── currentUser: StateFlow<User?>
├── isLoggedIn: StateFlow<Boolean>
└── Methods: login(), register(), logout()
```

---

## 🚀 **How It Works**

### 1. **App Launch**
- `RedCrossApplication` initializes database
- Database auto-populates with sample data (first launch only)
- MainActivity creates ViewModels with Repository

### 2. **HomeScreen**
- Displays real campaigns from database
- Shows current user stats (donations, volunteer hours, impact)
- Filter by category (All, Blood Drive, Disaster Relief, etc.)
- Search campaigns by title/description
- Click campaigns → navigate to details with campaign ID

### 3. **DonorsPage**
- Loads specific campaign by ID
- Displays real campaign data:
  - Title, subtitle, location
  - Raised amount, goal, progress
  - Donors count, beneficiaries, days left
  - Full description

### 4. **Data Flow**
```
Database → DAO → Repository → ViewModel → UI (Composable)
                                    ↓
                              StateFlow (Reactive)
```

---

## 🔄 **Database Auto-Initialization**

The database automatically populates with sample data on first launch using `RoomDatabase.Callback`:

```kotlin
override fun onCreate(db: SupportSQLiteDatabase) {
    // Inserts 8 campaigns
    // Inserts 2 users
    // Inserts 6 donations
}
```

---

## 📱 **Features Enabled**

✅ **Search**: Real-time campaign search  
✅ **Filter**: Category-based filtering  
✅ **Details**: Campaign-specific pages  
✅ **Stats**: User impact tracking  
✅ **Progress**: Live donation progress  
✅ **Urgent Tags**: Priority campaign indicators  
✅ **Reactive UI**: StateFlow updates  

---

## 🛠️ **To Add More Data**

### Add Campaign:
```kotlin
val campaign = Campaign(
    title = "New Campaign",
    subtitle = "Category Name",
    description = "Full description...",
    category = "Disaster Relief",
    location = "Region",
    targetAmount = 50000.0,
    raisedAmount = 0.0,
    startDate = System.currentTimeMillis(),
    endDate = System.currentTimeMillis() + 30.days,
    isUrgent = false
)
repository.insertCampaign(campaign)
```

### Add Donation:
```kotlin
val donation = Donation(
    userId = 1L,
    campaignId = 1L,
    amount = 500.0,
    donorName = "Name",
    message = "Message"
)
repository.makeDonation(campaignId, amount, donation)
```

---

## 🎉 **Database is Fully Functional!**

The app now has:
- ✅ 8 realistic Red Cross campaigns
- ✅ 2 demo users with history
- ✅ 6 sample donations
- ✅ Complete CRUD operations
- ✅ Search & filter functionality
- ✅ Real-time UI updates
- ✅ Professional architecture

**Everything works out of the box!** 🚀

