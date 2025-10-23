# 🏥 Red Cross Foundation - Android App

A modern, compassionate Android application for the Red Cross humanitarian organization, built with **Jetpack Compose**, **Material3**, and **Room Database**. This app enables users to discover relief campaigns, make donations, volunteer, and track their humanitarian impact.

---

## 📱 **App Overview**

The Red Cross Foundation app connects donors and volunteers with humanitarian campaigns across South Africa. Users can browse active relief efforts, blood donation drives, medical aid programs, and volunteer opportunities - all while tracking their personal impact on communities in need.

### **Mission Statement**
> "Together, we save lives. Alleviating human suffering, protecting life and health, and upholding human dignity - especially during emergencies, natural disasters, and conflicts."

---

## ✨ **Key Features**

### 🎯 **Core Functionality**
- ✅ **Campaign Discovery** - Browse 8+ active humanitarian campaigns
- ✅ **Real-Time Search** - Find campaigns by title, description, or keywords
- ✅ **Category Filtering** - Blood Drives, Disaster Relief, Medical Aid, Volunteer Programs
- ✅ **Urgent Alerts** - Priority indicators for time-sensitive campaigns
- ✅ **Impact Tracking** - View lives touched, volunteer hours, and donations
- ✅ **Campaign Details** - Comprehensive information with progress tracking
- ✅ **User Profiles** - Personal donation history and volunteer statistics
- ✅ **Donation System** - Full-featured donation flow with South African Rands (ZAR)

### 🎨 **Design Excellence**
- ✅ **Official Red Cross Branding** - Authentic color scheme (#E30613)
- ✅ **Material3 Design** - Modern, accessible, professional UI
- ✅ **Responsive Layout** - Optimized for all Android screen sizes
- ✅ **Smooth Animations** - Professional transitions and interactions
- ✅ **Accessibility-First** - High contrast, clear typography, touch-friendly

### 🗄️ **Technical Features**
- ✅ **Room Database** - Local persistence with auto-initialization
- ✅ **MVVM Architecture** - Clean separation of concerns
- ✅ **Kotlin Coroutines** - Asynchronous data handling
- ✅ **StateFlow** - Reactive UI updates
- ✅ **Repository Pattern** - Abstracted data layer
- ✅ **Navigation Component** - Seamless screen transitions

---

## 🏗️ **Architecture**

### **Tech Stack**

```
┌─────────────────────────────────────┐
│         Presentation Layer          │
│   (Jetpack Compose + Material3)    │
├─────────────────────────────────────┤
│          ViewModel Layer            │
│   (CampaignViewModel, UserViewModel)│
├─────────────────────────────────────┤
│         Repository Layer            │
│      (RedCrossRepository)           │
├─────────────────────────────────────┤
│          Data Layer                 │
│    (Room Database + DAOs)           │
├─────────────────────────────────────┤
│         Entity Models               │
│  (Campaign, User, Donation)         │
└─────────────────────────────────────┘
```

### **Technologies Used**

| Category | Technology | Version |
|----------|-----------|---------|
| Language | Kotlin | 2.0.21 |
| UI Framework | Jetpack Compose | 2024.10.01 BOM |
| Material Design | Material3 | Latest |
| Database | Room | 2.6.1 |
| Async | Coroutines + Flow | Built-in |
| DI | Manual (Application class) | - |
| Navigation | Navigation Compose | 2.8.3 |
| Build Tool | Gradle (KTS) | 8.13.0 |
| Min SDK | 24 (Android 7.0) | - |
| Target SDK | 36 (Android 15) | - |

---

## 📂 **Project Structure**

```
RedCrossFoundation/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/redcrossfoundation/
│   │   │   │   ├── data/
│   │   │   │   │   ├── entity/
│   │   │   │   │   │   ├── Campaign.kt         # Campaign data model
│   │   │   │   │   │   ├── User.kt             # User data model
│   │   │   │   │   │   └── Donation.kt         # Donation data model
│   │   │   │   │   ├── dao/
│   │   │   │   │   │   ├── CampaignDao.kt      # Campaign database operations
│   │   │   │   │   │   ├── UserDao.kt          # User database operations
│   │   │   │   │   │   └── DonationDao.kt      # Donation database operations
│   │   │   │   │   ├── repository/
│   │   │   │   │   │   └── RedCrossRepository.kt # Data repository
│   │   │   │   │   └── RedCrossDatabase.kt      # Room database setup
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/
│   │   │   │   │   │   ├── LoginScreen.kt      # Authentication screen
│   │   │   │   │   │   ├── SignUpScreen.kt     # Registration screen
│   │   │   │   │   │   ├── HomeScreen.kt       # Main dashboard
│   │   │   │   │   │   ├── DonorsPage.kt       # Campaign details
│   │   │   │   │   │   └── DonationScreen.kt   # Donation processing
│   │   │   │   │   ├── theme/
│   │   │   │   │   │   ├── Theme.kt            # App theme & colors
│   │   │   │   │   │   └── Type.kt             # Typography definitions
│   │   │   │   │   └── viewmodel/
│   │   │   │   │       ├── CampaignViewModel.kt # Campaign logic
│   │   │   │   │       └── UserViewModel.kt     # User logic
│   │   │   │   ├── RedCrossApplication.kt       # Application class
│   │   │   │   └── MainActivity.kt              # Entry point
│   │   │   ├── res/
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── mipmap-*/                    # App icons
│   │   │   └── AndroidManifest.xml
│   │   └── test/                                 # Unit tests
│   └── build.gradle.kts                          # App-level Gradle
├── gradle/
│   └── libs.versions.toml                        # Dependency versions
├── build.gradle.kts                              # Project-level Gradle
├── README.md                                     # This file
└── DATABASE_README.md                            # Database documentation
```

---

## 🚀 **Getting Started**

### **Prerequisites**

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK 17** or higher
- **Android SDK** with API 24+ (Android 7.0+)
- **Gradle 8.0+** (included with Android Studio)
- **Minimum 4GB RAM** (8GB recommended)

### **Installation Steps**



#### 2. **Open in Android Studio**
- Launch Android Studio
- Select "Open an existing project"
- Navigate to the cloned directory
- Click "OK"

#### 3. **Sync Gradle Dependencies**
- Android Studio will automatically prompt to sync
- Click **"Sync Now"** in the banner
- Wait for dependencies to download (2-5 minutes)

#### 4. **Configure SDK**
- Ensure Android SDK 36 is installed
- File → Settings → Appearance & Behavior → System Settings → Android SDK
- Check SDK 36 and click "Apply"

#### 5. **Build the Project**
```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Or use Android Studio: Build → Make Project
```

#### 6. **Run the App**
- Connect Android device or start emulator
- Click **Run** (▶️) button in Android Studio
- Or use: `./gradlew installDebug`

---

## 📖 **How It Works**

### **1. Application Launch**

```kotlin
RedCrossApplication (extends Application)
    ↓
Initializes Room Database
    ↓
Creates Repository (Singleton)
    ↓
MainActivity launches
    ↓
Creates ViewModels with Repository
    ↓
Navigation starts at LoginScreen
```

**Database Auto-Population:**
- On first launch, `RoomDatabase.Callback.onCreate()` triggers
- Populates 8 campaigns, 2 users, 6 donations
- Data persists across app sessions

---

### **2. Screen Flow**

```
LoginScreen
    ↓ (Sign In)
HomeScreen (Main Dashboard)
    ↓ (Select Campaign)
DonorsPage (Campaign Details)
    ↓ (Donate Now)
DonationScreen (Process Donation)
    ↓ (Success)
Back to HomeScreen

OR

LoginScreen
    ↓ (Sign Up Link)
SignUpScreen
    ↓ (Create Account)
HomeScreen
```

---

### **3. Data Flow Architecture**

#### **Read Operations (UI ← Database)**
```
UI Composable
    ↓ observes
ViewModel (StateFlow)
    ↓ collects
Repository (Flow)
    ↓ queries
DAO (Room)
    ↓ reads
SQLite Database
```

#### **Write Operations (UI → Database)**
```
UI Composable (User Action)
    ↓ calls
ViewModel (suspend function)
    ↓ invokes
Repository (suspend function)
    ↓ executes
DAO (suspend function)
    ↓ writes
SQLite Database
    ↓ emits update
Flow → StateFlow → UI (Reactive Update)
```

---

### **4. Key Components Explained**

#### **HomeScreen - Main Dashboard**

**What it does:**
- Displays all active humanitarian campaigns
- Shows user's personal impact statistics
- Provides search and filter functionality
- Horizontal scrollable campaign cards with arrows

**Data Sources:**
```kotlin
campaignViewModel.filteredCampaigns.collectAsState()
    → Reactive list of campaigns

userViewModel.currentUser.collectAsState()
    → Current user's profile & stats

campaignViewModel.searchQuery.collectAsState()
    → Current search text
```

**User Interactions:**
- **Search** → `campaignViewModel.searchCampaigns(query)`
- **Filter** → `campaignViewModel.filterByCategory(category)`
- **Click Campaign** → `navController.navigate("donors/${campaign.id}")`

**UI Features:**
- Profile section with greeting
- Impact stats card (donations, campaigns, volunteer hours)
- Category filter chips
- Campaign carousel with navigation arrows
- Real-time search

---

#### **DonationScreen - Donation Processing**

**What it does:**
- Provides a complete donation flow with South African Rands (ZAR)
- Shows preset donation amounts (R50, R100, R250, R500, R1000, R2500)
- Allows custom donation amounts
- Offers multiple payment methods (Card, EFT, Mobile Payment)
- Includes anonymous donation option
- Allows donors to add personal messages
- Processes donation and updates database
- Shows success confirmation

**Data Sources:**
```kotlin
campaignViewModel.selectedCampaign.collectAsState()
    → Campaign being donated to

userViewModel.currentUser.collectAsState()
    → Current user making donation
```

**User Interactions:**
- **Select Preset Amount** → Quick donation buttons
- **Enter Custom Amount** → Custom ZAR input field
- **Choose Payment Method** → Card/EFT/Mobile selection
- **Toggle Anonymous** → Hide/show donor name
- **Add Message** → Optional encouragement message
- **Complete Donation** → Process and update database

**Features:**
- Campaign summary card with goal and raised amounts
- 6 preset amounts in a responsive grid
- Custom amount input with ZAR currency formatting
- 3 payment method options with icons
- Anonymous donation checkbox
- Message input field (optional)
- Donation summary with total amount
- Secure payment indicator
- Success dialog with confirmation
- Real-time database updates

**Database Updates:**
```kotlin
// On successful donation:
1. Create Donation record
2. Update Campaign.raisedAmount
3. Update Campaign.donorsCount
4. Update User.totalDonations
5. Update User.donationCount
6. Emit updates to all observers
```

---

#### **DonorsPage - Campaign Details**

**What it does:**
- Displays comprehensive campaign information
- Shows fundraising progress
- Lists impact statistics
- Provides donation and volunteer options

**Data Sources:**
```kotlin
campaignViewModel.selectedCampaign.collectAsState()
    → Current campaign details

LaunchedEffect(campaignId) {
    campaignViewModel.selectCampaign(campaignId)
}
    → Loads campaign on page load
```

**Displayed Information:**
- Campaign title, subtitle, location
- Raised amount vs. goal
- Progress bar with percentage
- Days left, donors count, families helped
- Full campaign description
- Call-to-action buttons

---

#### **Campaign Entity - Data Model**

```kotlin
@Entity(tableName = "campaigns")
data class Campaign(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,                    // "Flood Relief - Eastern Cape"
    val subtitle: String,                 // "Emergency Disaster Response"
    val description: String,              // Full campaign description
    val category: String,                 // "Disaster Relief"
    val location: String,                 // "Eastern Cape"
    val targetAmount: Double,             // 70000.0
    val raisedAmount: Double,             // 45000.0
    val startDate: Long,                  // Unix timestamp
    val endDate: Long,                    // Unix timestamp
    val isUrgent: Boolean = false,        // Priority flag
    val isActive: Boolean = true,         // Campaign status
    val beneficiariesCount: Int = 0,      // Families helped
    val donorsCount: Int = 0,             // Total donors
    val volunteersNeeded: Int = 0,        // Volunteer goal
    val imageUrl: String = ""             // Campaign image
)
```

**Computed Properties:**
```kotlin
val progress: Float
    get() = (raisedAmount / targetAmount).toFloat()  // 0.64 (64%)

val daysLeft: Int
    get() = ((endDate - now) / millisPerDay).toInt()  // 15 days
```

---

### **5. Database Operations**

#### **Campaign Queries**

```kotlin
// Get all active campaigns
campaignDao.getAllActiveCampaigns(): Flow<List<Campaign>>
    → SELECT * FROM campaigns WHERE isActive = 1 
       ORDER BY isUrgent DESC, startDate DESC

// Search campaigns
campaignDao.searchCampaigns(query): Flow<List<Campaign>>
    → SELECT * FROM campaigns 
       WHERE title LIKE '%query%' OR description LIKE '%query%'

// Filter by category
campaignDao.getCampaignsByCategory(category): Flow<List<Campaign>>
    → SELECT * FROM campaigns 
       WHERE category = 'Disaster Relief' AND isActive = 1
```

#### **User Queries**

```kotlin
// Login
userDao.login(email, password): User?
    → SELECT * FROM users 
       WHERE email = 'john@example.com' AND password = 'password123'

// Get user details
userDao.getUserById(userId): Flow<User?>
    → SELECT * FROM users WHERE id = 1
```

#### **Donation Tracking**

```kotlin
// Record donation
repository.makeDonation(campaignId, amount, donation) {
    1. Insert donation record
    2. Update campaign.raisedAmount += amount
    3. Update campaign.donorsCount += 1
    4. Update user.totalDonations += amount
    5. Update user.donationCount += 1
    6. Emit updates to UI via Flow
}
```

---

## 🎨 **Design System**

### **Color Palette**

```kotlin
// Official Red Cross Colors
RedCrossRed       = #E30613  // Primary brand color
RedCrossDark      = #B30510  // Dark accent
RedCrossLight     = #FF6B6B  // Light highlights
RedCrossAccent    = #E30613  // Consistency with primary

// Neutral Colors
WhitePrimary      = #FFFFFF  // Backgrounds
WhiteSecondary    = #FAFAFA  // Subtle backgrounds
GrayLight         = #F5F5F5  // Card backgrounds
GrayMedium        = #E0E0E0  // Borders
GrayDark          = #757575  // Secondary text

// Text Colors
TextPrimary       = #1A1A1A  // Headings
TextSecondary     = #666666  // Body text

// Status Colors
SuccessGreen      = #27AE60  // Success indicators
WarningOrange     = #F39C12  // Urgent alerts
```

### **Typography Scale**

| Style | Size | Weight | Usage |
|-------|------|--------|-------|
| displayLarge | 57sp | Bold | Hero text |
| headlineMedium | 28sp | SemiBold | Page titles |
| titleLarge | 22sp | SemiBold | Section headers |
| bodyLarge | 16sp | Normal | Main content |
| bodyMedium | 14sp | Normal | Supporting text |
| labelSmall | 11sp | Medium | Tags, badges |

### **Spacing System**

```kotlin
Micro   = 4.dp    // Icon padding
Small   = 8.dp    // Element spacing
Medium  = 16.dp   // Section spacing
Large   = 24.dp   // Screen padding
XLarge  = 32.dp   // Major sections
```

### **Component Patterns**

**Buttons:**
- Primary: Red background, white text, 56dp height
- Secondary: White background, red border, red text
- Shape: RoundedCornerShape(12.dp)
- Elevation: 4dp on press

**Cards:**
- Shape: RoundedCornerShape(16-24.dp)
- Elevation: 4-8dp
- Background: White
- Padding: 16-24dp

**Text Fields:**
- Shape: RoundedCornerShape(12.dp)
- Border: Red on focus, Gray default
- Icons: Red accent color
- Background: White with subtle shadow

---

## 📊 **Sample Data**

### **8 Pre-Generated Campaigns**

| Campaign | Category | Raised | Goal | Progress | Urgent |
|----------|----------|--------|------|----------|--------|
| Flood Relief - Eastern Cape | Disaster Relief | R45,000 | R70,000 | 64% | ✅ |
| Blood Donation Drive - JHB | Blood Drive | 230 units | 500 units | 46% | ✅ |
| Medical Supplies - Rural Clinics | Medical Aid | R60,000 | R100,000 | 60% | ❌ |
| Volunteer Training Program | Volunteer | 45 trained | 100 | 45% | ❌ |
| Winter Warmth Initiative | Disaster Relief | R35,000 | R50,000 | 70% | ❌ |
| Child Nutrition Program | Medical Aid | R42,000 | R80,000 | 53% | ❌ |
| Wildfire Emergency Relief | Disaster Relief | R68,000 | R120,000 | 57% | ✅ |
| Mobile Health Clinic | Medical Aid | R89,000 | R150,000 | 59% | ❌ |

### **Demo User Accounts**

| User | Email | Password | Donations | Campaigns | Hours |
|------|-------|----------|-----------|-----------|-------|
| John Doe | john@example.com | password123 | R1,250 | 3 | 12 |
| Sarah Johnson | sarah@example.com | password123 | R2,500 | 5 | 24 |

---

## 🧪 **Testing**

### **Manual Testing Checklist**

✅ **Authentication**
- [ ] Login with valid credentials
- [ ] Login with invalid credentials
- [ ] Sign up new account
- [ ] Navigate between Login/SignUp

✅ **Home Screen**
- [ ] View all campaigns
- [ ] Search campaigns
- [ ] Filter by category
- [ ] Scroll campaign carousel
- [ ] Click campaign to view details

✅ **Campaign Details**
- [ ] View campaign information
- [ ] See correct progress percentage
- [ ] View donor statistics
- [ ] Navigate back to home

✅ **Donation Flow**
- [ ] Open donation screen from campaign
- [ ] Select preset amounts
- [ ] Enter custom amounts
- [ ] Choose payment method
- [ ] Toggle anonymous donation
- [ ] Add donation message
- [ ] Complete donation
- [ ] View success confirmation
- [ ] Verify database updates

✅ **Database**
- [ ] Data persists after app restart
- [ ] Search returns correct results
- [ ] Filters work properly
- [ ] User stats display correctly

---

## 🔧 **Configuration**

### **Build Variants**

```gradle
buildTypes {
    debug {
        applicationIdSuffix = ".debug"
        debuggable = true
    }
    release {
        minifyEnabled = true
        proguardFiles(...)
    }
}
```

### **Database Configuration**

```kotlin
// Database name
"red_cross_database"

// Version
version = 1

// Auto-populate on first launch
addCallback(DatabaseCallback())
```

### **Navigation Routes**

```kotlin
"login"          → LoginScreen
"signup"         → SignUpScreen
"home"           → HomeScreen
"donors/{id}"    → DonorsPage with campaign ID
"donate/{id}"    → DonationScreen with campaign ID
```

---

## 📱 **Screenshots**

### Login Screen
- Red Cross logo badge
- Email and password fields
- "Together, we save lives" tagline
- Clean, professional layout

### Home Screen
- User greeting with profile
- Total contributions card
- Search bar
- Category filter chips
- Horizontal campaign carousel
- Navigation arrows

### Campaign Details
- Campaign title and location
- Fundraising progress bar
- Impact statistics (donors, families, days)
- Full description
- Donate Now button
- Share button

### Donation Screen
- Campaign info summary
- Preset amount buttons (R50-R2500)
- Custom amount input field
- Payment method selection
- Anonymous donation option
- Personal message field
- Donation summary
- Secure payment confirmation
- Success dialog with thank you message

---

## 🐛 **Troubleshooting**

### **Common Issues**

**Problem:** Gradle sync fails
```
Solution:
1. File → Invalidate Caches / Restart
2. Check internet connection
3. Verify Gradle JDK is 17+
4. Delete .gradle folder and sync again
```

**Problem:** Room database errors
```
Solution:
1. Clean project: Build → Clean Project
2. Rebuild: Build → Rebuild Project
3. Uninstall app from device/emulator
4. Fresh install
```

**Problem:** Compose preview not showing
```
Solution:
1. Build → Make Project
2. Invalidate Caches
3. Check @Preview annotation syntax
4. Update Compose version
```

**Problem:** Navigation not working
```
Solution:
1. Check route strings match exactly
2. Verify NavHost setup
3. Check parameter passing for donors/{id}
```

---

## 🚢 **Deployment**

### **Generate Release APK**

```bash
# Build release APK
./gradlew assembleRelease

# Output location:
app/build/outputs/apk/release/app-release-unsigned.apk
```

### **Sign APK**

```bash
# Generate keystore (first time only)
keytool -genkey -v -keystore red-cross.keystore \
  -alias red-cross -keyalg RSA -keysize 2048 -validity 10000

# Sign APK
jarsigner -verbose -sigalg SHA256withRSA -digestalg SHA-256 \
  -keystore red-cross.keystore \
  app-release-unsigned.apk red-cross
```

### **Generate Bundle (AAB)**

```bash
# For Google Play Store
./gradlew bundleRelease

# Output:
app/build/outputs/bundle/release/app-release.aab
```

---

## 📈 **Future Enhancements**

### **Planned Features**

- [x] **Donation System** - ✅ Complete donation flow with ZAR currency
- [ ] **Payment Gateway Integration** - Real payment processing (Stripe/PayFast)
- [ ] **Push Notifications** - Campaign updates and alerts
- [ ] **Social Sharing** - Share campaigns on social media
- [ ] **Image Upload** - Campaign and profile photos
- [ ] **Donation History** - Detailed transaction records
- [ ] **Volunteer Schedule** - Calendar integration
- [ ] **Blood Donation Reminders** - Eligibility tracking
- [ ] **Offline Mode** - Cache and sync
- [ ] **Multi-language** - English, Afrikaans, Zulu, Xhosa
- [ ] **Dark Mode** - Theme customization
- [ ] **Analytics** - Firebase tracking
- [ ] **Authentication** - OAuth, biometric login
- [ ] **Maps Integration** - Campaign locations
- [ ] **Donation Receipts** - Tax certificate generation

---

## 🤝 **Contributing**

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

### **Code Style**

- Follow Kotlin coding conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep functions small and focused
- Use Jetpack Compose best practices

---

## 📄 **License**

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👥 **Authors**

- **Your Name** - Initial work - [GitHub](https://github.com/yourusername)

---

## 🙏 **Acknowledgments**

- **Red Cross** - For their incredible humanitarian work worldwide
- **Android Team** - For Jetpack Compose and modern Android tools
- **Material Design** - For comprehensive design guidelines
- **Open Source Community** - For inspiration and support

---

## 📞 **Support**

For questions or support:
- **Email**: support@redcross-app.com
- **Issues**: [GitHub Issues](https://github.com/yourusername/RedCrossFoundation/issues)
- **Discussions**: [GitHub Discussions](https://github.com/yourusername/RedCrossFoundation/discussions)

---

## 🌟 **Show Your Support**

Give a ⭐️ if this project helped you learn Android development or inspired you to contribute to humanitarian causes!

---

<div align="center">
  <p><strong>Built with ❤️ for humanitarian causes</strong></p>
  <p><em>"Together, we save lives"</em></p>
</div>

