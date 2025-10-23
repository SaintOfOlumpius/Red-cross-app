package com.example.redcrossfoundation.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.redcrossfoundation.data.entity.User
import com.example.redcrossfoundation.data.repository.RedCrossRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: RedCrossRepository
) : ViewModel() {
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()
    
    init {
        // Load default user for demo purposes
        loadUser(1L)
    }
    
    fun loadUser(userId: Long) {
        viewModelScope.launch {
            repository.getUserById(userId).collect { user ->
                _currentUser.value = user
                _isLoggedIn.value = user != null
            }
        }
    }
    
    suspend fun login(email: String, password: String): Boolean {
        val user = repository.login(email, password)
        if (user != null) {
            _currentUser.value = user
            _isLoggedIn.value = true
            return true
        }
        return false
    }
    
    suspend fun register(user: User): Boolean {
        return try {
            val userId = repository.registerUser(user)
            loadUser(userId)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    fun logout() {
        _currentUser.value = null
        _isLoggedIn.value = false
    }
}

class UserViewModelFactory(
    private val repository: RedCrossRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

