package com.guide.ui.loading

import androidx.compose.runtime.mutableStateOf

object LoadingScreenManager {

    val isLoading = mutableStateOf(false)

    fun showLoader() {
        isLoading.value = true
    }

    fun hideLoader() {
        isLoading.value = false
    }
    
}