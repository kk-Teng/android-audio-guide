package com.guide.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.local.AuthorizationManager
import com.guide.data.remote.IAudioContentService
import com.guide.model.ExhibitionSimplifyInfo
import com.guide.ui.loading.LoadingScreenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    val authorizationManager: AuthorizationManager,
    remoteService: IAudioContentService,
) : ViewModel() {

    private val _state = MutableStateFlow(MainScreenState())

    val state = _state.asStateFlow()

    fun onEvent(
        event: MainScreenEvent
    ) {
        when (event) {
            is MainScreenEvent.OnSearchValueChange -> {
                _state.update {
                    it.copy(searchValue = event.searchValue)
                }
            }
        }
    }

    init {
        viewModelScope.launch {
            LoadingScreenManager.showLoader()
            val response = remoteService.listAllExhibitions()
            _state.update {
                it.copy(exhibitions = response.rows)
            }
            LoadingScreenManager.hideLoader()
        }
    }

}

data class MainScreenState(
    val searchValue: String = "",
    val exhibitions: List<ExhibitionSimplifyInfo> = emptyList()
)