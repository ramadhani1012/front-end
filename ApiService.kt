package com.videostreaming.app.data.api

import com.videostreaming.app.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Authentication
    @FormUrlEncoded
    @POST("api/auth/login.php")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Response<ApiResponse<LoginResponse>>

    @POST("api/auth/logout.php")
    suspend fun logout(): Response<ApiResponse<Any>>

    // Videos
    @GET("api/videos/read.php")
    suspend fun getAllVideos(): Response<ApiResponse<VideoListResponse>>

    @GET("api/videos/read_single.php")
    suspend fun getVideoById(@Query("id") videoId: Int): Response<ApiResponse<Video>>

    @GET("api/videos/search.php")
    suspend fun searchVideos(@Query("search") query: String): Response<ApiResponse<VideoListResponse>>

    @GET("api/videos/filter.php")
    suspend fun filterByCategory(@Query("category_id") categoryId: Int): Response<ApiResponse<VideoListResponse>>

    @FormUrlEncoded
    @POST("api/videos/create.php")
    suspend fun createVideo(
        @Field("title") title: String,
        @Field("description") description: String,
        @Field("video_url") videoUrl: String,
        @Field("category_id") categoryId: Int,
        @Field("thumbnail_url") thumbnailUrl: String? = null
    ): Response<ApiResponse<Video>>

    @FormUrlEncoded
    @POST("api/videos/update.php")
    suspend fun updateVideo(
        @Field("video_id") videoId: Int,
        @Field("title") title: String,
        @Field("description") description: String,
        @Field("category_id") categoryId: Int,
        @Field("video_url") videoUrl: String? = null,
        @Field("thumbnail_url") thumbnailUrl: String? = null
    ): Response<ApiResponse<Video>>

    @FormUrlEncoded
    @POST("api/videos/delete.php")
    suspend fun deleteVideo(@Field("video_id") videoId: Int): Response<ApiResponse<Any>>

    // Categories
    @GET("api/categories/read.php")
    suspend fun getAllCategories(): Response<ApiResponse<CategoryListResponse>>

    @GET("api/categories/read_single.php")
    suspend fun getCategoryById(@Query("id") categoryId: Int): Response<ApiResponse<Category>>

    @FormUrlEncoded
    @POST("api/categories/create.php")
    suspend fun createCategory(
        @Field("name") name: String,
        @Field("description") description: String?
    ): Response<ApiResponse<Category>>

    @FormUrlEncoded
    @POST("api/categories/update.php")
    suspend fun updateCategory(
        @Field("category_id") categoryId: Int,
        @Field("name") name: String,
        @Field("description") description: String?
    ): Response<ApiResponse<Category>>

    @FormUrlEncoded
    @POST("api/categories/delete.php")
    suspend fun deleteCategory(@Field("category_id") categoryId: Int): Response<ApiResponse<Any>>

    // Comments
    @GET("api/comments/read.php")
    suspend fun getCommentsByVideoId(@Query("video_id") videoId: Int): Response<ApiResponse<CommentListResponse>>

    @FormUrlEncoded
    @POST("api/comments/create.php")
    suspend fun createComment(
        @Field("video_id") videoId: Int,
        @Field("comment_text") commentText: String
    ): Response<ApiResponse<Comment>>

    @FormUrlEncoded
    @POST("api/comments/delete.php")
    suspend fun deleteComment(@Field("comment_id") commentId: Int): Response<ApiResponse<Any>>
}
