package com.example.redcrossfoundation.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.redcrossfoundation.data.entity.Donation
import com.example.redcrossfoundation.ui.theme.*
import com.example.redcrossfoundation.ui.viewmodel.CampaignViewModel
import com.example.redcrossfoundation.ui.viewmodel.UserViewModel
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationScreen(
    navController: NavController,
    campaignId: Long,
    campaignViewModel: CampaignViewModel,
    userViewModel: UserViewModel
) {
    val campaign by campaignViewModel.selectedCampaign.collectAsState()
    val currentUser by userViewModel.currentUser.collectAsState()
    var customAmount by remember { mutableStateOf("") }
    var selectedPresetAmount by remember { mutableStateOf<Int?>(null) }
    var selectedPaymentMethod by remember { mutableStateOf("Card") }
    var isAnonymous by remember { mutableStateOf(false) }
    var donationMessage by remember { mutableStateOf("") }
    var showSuccessDialog by remember { mutableStateOf(false) }
    var isProcessing by remember { mutableStateOf(false) }
    
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    // Preset amounts in Rands
    val presetAmounts = listOf(50, 100, 250, 500, 1000, 2500)
    
    // Get final donation amount
    val finalAmount = when {
        selectedPresetAmount != null -> selectedPresetAmount!!.toDouble()
        customAmount.isNotEmpty() -> customAmount.toDoubleOrNull() ?: 0.0
        else -> 0.0
    }

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))

    LaunchedEffect(campaignId) {
        campaignViewModel.selectCampaign(campaignId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Make a Donation",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = RedCrossRed
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = WhitePrimary,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(GrayLight)
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Campaign Info Card
                campaign?.let { camp ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = WhitePrimary),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    Icons.Default.Favorite,
                                    contentDescription = null,
                                    tint = RedCrossRed,
                                    modifier = Modifier.size(32.dp)
                                )
                                Column {
                                    Text(
                                        text = camp.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = camp.location,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                }
                            }
                            
                            Divider(color = GrayMedium, modifier = Modifier.padding(vertical = 8.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "Goal",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                    Text(
                                        text = currencyFormat.format(camp.targetAmount),
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "Raised",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                    Text(
                                        text = currencyFormat.format(camp.raisedAmount),
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = RedCrossRed
                                    )
                                }
                            }
                        }
                    }
                }

                // Preset Amount Selection
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WhitePrimary),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Choose Amount",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        
                        // Preset amounts grid
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            presetAmounts.chunked(3).forEach { row ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    row.forEach { amount ->
                                        PresetAmountButton(
                                            amount = amount,
                                            isSelected = selectedPresetAmount == amount,
                                            onClick = {
                                                selectedPresetAmount = amount
                                                customAmount = ""
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    // Fill empty slots
                                    repeat(3 - row.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                        
                        // Custom amount input
                        Text(
                            text = "Or enter custom amount",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        
                        OutlinedTextField(
                            value = customAmount,
                            onValueChange = {
                                customAmount = it.filter { char -> char.isDigit() }
                                if (it.isNotEmpty()) selectedPresetAmount = null
                            },
                            label = { Text("Custom Amount (ZAR)") },
                            leadingIcon = {
                                Text(
                                    "R",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = RedCrossRed
                                )
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RedCrossRed,
                                unfocusedBorderColor = GrayMedium,
                                focusedLabelColor = RedCrossRed
                            )
                        )
                    }
                }

                // Payment Method Selection
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WhitePrimary),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Payment Method",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        
                        PaymentMethodOption(
                            title = "Credit/Debit Card",
                            icon = Icons.Default.CreditCard,
                            isSelected = selectedPaymentMethod == "Card",
                            onClick = { selectedPaymentMethod = "Card" }
                        )
                        
                        PaymentMethodOption(
                            title = "EFT/Bank Transfer",
                            icon = Icons.Default.AccountBalance,
                            isSelected = selectedPaymentMethod == "EFT",
                            onClick = { selectedPaymentMethod = "EFT" }
                        )
                        
                        PaymentMethodOption(
                            title = "Mobile Payment",
                            icon = Icons.Default.PhoneAndroid,
                            isSelected = selectedPaymentMethod == "Mobile",
                            onClick = { selectedPaymentMethod = "Mobile" }
                        )
                    }
                }

                // Donation Options
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WhitePrimary),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Donation Options",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        
                        // Anonymous donation checkbox
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { isAnonymous = !isAnonymous }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isAnonymous,
                                onCheckedChange = { isAnonymous = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = RedCrossRed,
                                    uncheckedColor = GrayMedium
                                )
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Donate Anonymously",
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Your name won't be displayed publicly",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                        }
                        
                        // Message to campaign
                        OutlinedTextField(
                            value = donationMessage,
                            onValueChange = { donationMessage = it },
                            label = { Text("Message (Optional)") },
                            placeholder = { Text("Share words of encouragement...") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            minLines = 3,
                            maxLines = 5,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RedCrossRed,
                                unfocusedBorderColor = GrayMedium,
                                focusedLabelColor = RedCrossRed
                            )
                        )
                    }
                }

                // Donation Summary
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = RedCrossLight.copy(alpha = 0.1f)),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Donation Summary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        
                        Divider(color = GrayMedium)
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Donation Amount:",
                                style = MaterialTheme.typography.bodyLarge,
                                color = TextSecondary
                            )
                            Text(
                                text = currencyFormat.format(finalAmount),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = RedCrossRed
                            )
                        }
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Payment Method:",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                            Text(
                                text = selectedPaymentMethod,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = TextPrimary
                            )
                        }
                    }
                }

                // Complete Donation Button
                Button(
                    onClick = {
                        if (finalAmount > 0 && currentUser != null && campaign != null) {
                            isProcessing = true
                            scope.launch {
                                try {
                                    val donorName = if (isAnonymous) "Anonymous" else currentUser!!.fullName
                                    
                                    val donation = Donation(
                                        userId = currentUser!!.id,
                                        campaignId = campaign!!.id,
                                        amount = finalAmount,
                                        donorName = donorName,
                                        message = donationMessage,
                                        timestamp = System.currentTimeMillis(),
                                        paymentMethod = selectedPaymentMethod,
                                        isAnonymous = isAnonymous
                                    )
                                    
                                    // Add donation to database
                                    campaignViewModel.makeDonation(
                                        campaign!!.id,
                                        finalAmount,
                                        donation
                                    )
                                    
                                    isProcessing = false
                                    showSuccessDialog = true
                                } catch (e: Exception) {
                                    isProcessing = false
                                }
                            }
                        }
                    },
                    enabled = finalAmount > 0 && !isProcessing,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedCrossRed,
                        disabledContainerColor = GrayMedium
                    )
                ) {
                    if (isProcessing) {
                        CircularProgressIndicator(
                            color = WhitePrimary,
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 3.dp
                        )
                    } else {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Favorite,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = if (finalAmount > 0) "Donate ${currencyFormat.format(finalAmount)}" else "Enter Amount",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Security info
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = null,
                        tint = SuccessGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Secure payment processed by Red Cross",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // Success Dialog
    if (showSuccessDialog) {
        DonationSuccessDialog(
            amount = finalAmount,
            campaignName = campaign?.title ?: "",
            onDismiss = {
                showSuccessDialog = false
                navController.popBackStack()
            }
        )
    }
}

@Composable
fun PresetAmountButton(
    amount: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))
    
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) RedCrossRed else WhitePrimary,
            contentColor = if (isSelected) WhitePrimary else TextPrimary
        ),
        border = if (!isSelected) androidx.compose.foundation.BorderStroke(1.dp, GrayMedium) else null,
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = if (isSelected) 4.dp else 0.dp
        )
    ) {
        Text(
            text = currencyFormat.format(amount).replace("ZAR", "R"),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
fun PaymentMethodOption(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 2.dp,
                color = if (isSelected) RedCrossRed else GrayMedium,
                shape = RoundedCornerShape(12.dp)
            )
            .background(if (isSelected) RedCrossRed.copy(alpha = 0.05f) else WhitePrimary)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (isSelected) RedCrossRed else TextSecondary,
                modifier = Modifier.size(28.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) RedCrossRed else TextPrimary
            )
        }
        
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = RedCrossRed,
                unselectedColor = GrayMedium
            )
        )
    }
}

@Composable
fun DonationSuccessDialog(
    amount: Double,
    campaignName: String,
    onDismiss: () -> Unit
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))
    
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                Icons.Default.CheckCircle,
                contentDescription = null,
                tint = SuccessGreen,
                modifier = Modifier.size(64.dp)
            )
        },
        title = {
            Text(
                text = "Thank You!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = TextPrimary
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Your donation of ${currencyFormat.format(amount)} has been successfully processed.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = TextSecondary
                )
                
                Divider(color = GrayMedium, modifier = Modifier.padding(vertical = 8.dp))
                
                Text(
                    text = "Campaign: $campaignName",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = RedCrossRed
                )
                
                Text(
                    text = "Your compassion is making a real difference in people's lives.",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RedCrossRed
                )
            ) {
                Text(
                    "Done",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        shape = RoundedCornerShape(20.dp),
        containerColor = WhitePrimary
    )
}

