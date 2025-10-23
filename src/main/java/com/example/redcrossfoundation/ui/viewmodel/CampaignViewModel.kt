package com.example.redcrossfoundation.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.redcrossfoundation.data.entity.Campaign
import com.example.redcrossfoundation.data.repository.RedCrossRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CampaignViewModel(
    private val repository: RedCrossRepository
) : ViewModel() {
    
    private val _campaigns = MutableStateFlow<List<Campaign>>(emptyList())
    val campaigns: StateFlow<List<Campaign>> = _campaigns.asStateFlow()
    
    private val _selectedCampaign = MutableStateFlow<Campaign?>(null)
    val selectedCampaign: StateFlow<Campaign?> = _selectedCampaign.asStateFlow()
    
    private val _filteredCampaigns = MutableStateFlow<List<Campaign>>(emptyList())
    val filteredCampaigns: StateFlow<List<Campaign>> = _filteredCampaigns.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    init {
        loadCampaigns()
    }
    
    private fun loadCampaigns() {
        viewModelScope.launch {
            repository.getAllActiveCampaigns().collect { campaignList ->
                _campaigns.value = campaignList
                if (_searchQuery.value.isEmpty()) {
                    _filteredCampaigns.value = campaignList
                }
            }
        }
    }
    
    fun selectCampaign(campaignId: Long) {
        viewModelScope.launch {
            repository.getCampaignById(campaignId).collect { campaign ->
                _selectedCampaign.value = campaign
            }
        }
    }
    
    fun filterByCategory(category: String) {
        viewModelScope.launch {
            repository.getCampaignsByCategory(category).collect { campaignList ->
                _filteredCampaigns.value = campaignList
            }
        }
    }
    
    fun searchCampaigns(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            _filteredCampaigns.value = _campaigns.value
        } else {
            viewModelScope.launch {
                repository.searchCampaigns(query).collect { results ->
                    _filteredCampaigns.value = results
                }
            }
        }
    }
    
    fun getUrgentCampaigns() {
        viewModelScope.launch {
            repository.getUrgentCampaigns().collect { campaignList ->
                _filteredCampaigns.value = campaignList
            }
        }
    }
    
    suspend fun makeDonation(campaignId: Long, amount: Double, donation: com.example.redcrossfoundation.data.entity.Donation) {
        repository.makeDonation(campaignId, amount, donation)
        // Refresh the selected campaign to show updated amounts
        selectCampaign(campaignId)
    }
}

class CampaignViewModelFactory(
    private val repository: RedCrossRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CampaignViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CampaignViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

