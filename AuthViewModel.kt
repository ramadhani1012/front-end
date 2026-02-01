package com.videostreaming.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.videostreaming.app.data.api.RetrofitClient
import com.videostreaming.app.data.models.ApiResponse
import com.videostreaming.app.data.models.LoginResponse
import com.videostreaming.app.data.repository.VideoRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = VideoRepository(RetrofitClient.apiService)

    private val _loginResult = MutableLiveData<Result<LoginResponse>>()
    val loginResult: LiveData<Result<LoginResponse>> = _loginResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.login(username, password)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true && apiResponse.data != null) {
                        _loginResult.value = Result.success(apiResponse.data)
                    } else {
                        _loginResult.value = Result.failure(
                            Exception(apiResponse?.message ?: "Login failed")
                        )
                    }
                } else {
                    _loginResult.value = Result.failure(
                        Exception("Server error: ${response.code()}")
                    )
                }
            } catch (e: Exception) {
                _loginResult.value = Result.failure(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            try {
                repository.logout()
            } catch (e: Exception) {
                // Handle logout error silently
            }
        }
    }
}
