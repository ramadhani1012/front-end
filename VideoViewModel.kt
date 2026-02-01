package com.videostreaming.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.videostreaming.app.data.api.RetrofitClient
import com.videostreaming.app.data.models.Category
import com.videostreaming.app.data.models.Comment
import com.videostreaming.app.data.models.Video
import com.videostreaming.app.data.repository.VideoRepository
import kotlinx.coroutines.launch

class VideoViewModel : ViewModel() {

    private val repository = VideoRepository(RetrofitClient.apiService)

    private val _videos = MutableLiveData<List<Video>>()
    val videos: LiveData<List<Video>> = _videos

    private val _categories = MutableLiveData<List<Category>>()
    val categories: LiveData<List<Category>> = _categories

    private val _comments = MutableLiveData<List<Comment>>()
    val comments: LiveData<List<Comment>> = _comments

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _operationSuccess = MutableLiveData<String>()
    val operationSuccess: LiveData<String> = _operationSuccess

    // Videos
    fun loadAllVideos() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.getAllVideos()

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _videos.value = apiResponse.data?.videos ?: emptyList()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to load videos"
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

    fun searchVideos(query: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.searchVideos(query)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _videos.value = apiResponse.data?.videos ?: emptyList()
                    } else {
                        _error.value = apiResponse?.message ?: "Search failed"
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

    fun filterByCategory(categoryId: Int) {
        if (categoryId == 0) {
            loadAllVideos()
            return
        }

        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.filterByCategory(categoryId)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _videos.value = apiResponse.data?.videos ?: emptyList()
                    } else {
                        _error.value = apiResponse?.message ?: "Filter failed"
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

    fun createVideo(title: String, description: String, videoUrl: String, categoryId: Int, thumbnailUrl: String?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.createVideo(title, description, videoUrl, categoryId, thumbnailUrl)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Video created successfully"
                        loadAllVideos()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to create video"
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

    fun updateVideo(videoId: Int, title: String, description: String, categoryId: Int, videoUrl: String?, thumbnailUrl: String?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.updateVideo(videoId, title, description, categoryId, videoUrl, thumbnailUrl)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Video updated successfully"
                        loadAllVideos()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to update video"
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

    fun deleteVideo(videoId: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.deleteVideo(videoId)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Video deleted successfully"
                        loadAllVideos()
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to delete video"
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

    // Categories
    fun loadAllCategories() {
        viewModelScope.launch {
            try {
                val response = repository.getAllCategories()

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _categories.value = apiResponse.data?.categories ?: emptyList()
                    }
                }
            } catch (e: Exception) {
                // Handle silently for category loading
            }
        }
    }

    // Comments
    fun loadComments(videoId: Int) {
        viewModelScope.launch {
            try {
                val response = repository.getCommentsByVideoId(videoId)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _comments.value = apiResponse.data?.comments ?: emptyList()
                    }
                }
            } catch (e: Exception) {
                // Handle silently
            }
        }
    }

    fun addComment(videoId: Int, commentText: String) {
        viewModelScope.launch {
            try {
                val response = repository.createComment(videoId, commentText)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Comment added"
                        loadComments(videoId)
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to add comment"
                    }
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            }
        }
    }

    fun deleteComment(commentId: Int, videoId: Int) {
        viewModelScope.launch {
            try {
                val response = repository.deleteComment(commentId)

                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse?.success == true) {
                        _operationSuccess.value = "Comment deleted"
                        loadComments(videoId)
                    } else {
                        _error.value = apiResponse?.message ?: "Failed to delete comment"
                    }
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Network error"
            }
        }
    }
}
