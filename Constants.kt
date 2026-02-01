package com.videostreaming.app.utils

object Constants {
    // TODO: Replace with your actual backend URL
    // Example: "https://your-domain.com/ramadhani/"
    const val BASE_URL = "https://your-backend-url.com/"

    // Shared Preferences
    const val PREF_NAME = "video_streaming_prefs"
    const val KEY_USER_ID = "user_id"
    const val KEY_USERNAME = "username"
    const val KEY_EMAIL = "email"
    const val KEY_FULL_NAME = "full_name"
    const val KEY_ROLE = "role"
    const val KEY_AUTH_TOKEN = "auth_token"
    const val KEY_IS_LOGGED_IN = "is_logged_in"

    // User Roles
    const val ROLE_ADMIN = "admin"
    const val ROLE_USER = "user"

    // Request Codes
    const val REQUEST_ADD_VIDEO = 1001
    const val REQUEST_EDIT_VIDEO = 1002
    const val REQUEST_MANAGE_CATEGORIES = 1003

    // Intent Extras
    const val EXTRA_VIDEO = "extra_video"
    const val EXTRA_VIDEO_ID = "extra_video_id"
    const val EXTRA_CATEGORY = "extra_category"
    const val EXTRA_IS_EDIT_MODE = "extra_is_edit_mode"

    // Pagination
    const val PAGE_SIZE = 20
    
    // Timeouts
    const val SPLASH_DELAY = 2000L // milliseconds
}
