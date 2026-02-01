package com.videostreaming.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.videostreaming.app.data.api.RetrofitClient
import com.videostreaming.app.data.models.Category
import com.videostreaming.app.data.repository.VideoRepository
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val repository = VideoRepository(RetrofitClient.apiService)

    private val _categories = MutableLiveData<List<Category>>()
    val categories: LiveData<List<Category>> = _categories

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _operationSuccess = MutableLiveData<String>()
    val operationSuccess: LiveData<String> = _operationSuccess

    fun loadCategories() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.getAllCategories()

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _categories.value = apiResponse.data?.categories ?: emptyList()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to load categories"
                    }
                } else {
                    _error.value = "Server error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun createCategory(name: String, description: String?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.createCategory(name, description)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Category created successfully"
                        loadCategories()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to create category"
                    }
                } else {
                    _error.value = "Server error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateCategory(categoryId: Int, name: String, description: String?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.updateCategory(categoryId, name, description)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Category updated successfully"
                        loadCategories()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to update category"
                    }
                } else {
                    _error.value = "Server error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteCategory(categoryId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.deleteCategory(categoryId)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Category deleted successfully"
                        loadCategories()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to delete category"
                    }
                } else {
                    _error.value = "Server error: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
