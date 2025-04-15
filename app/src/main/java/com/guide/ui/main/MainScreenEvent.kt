package com.guide.ui.main

sealed class MainScreenEvent {
    data class OnSearchValueChange(val searchValue: String) : MainScreenEvent()
}