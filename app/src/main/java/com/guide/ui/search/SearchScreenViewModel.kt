package com.guide.ui.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.local.AuthorizationManager
import com.guide.data.remote.IAudioContentService
import com.guide.model.ExhibitSimplifyInfo
import com.guide.model.ExhibitionSimplifyInfo
import com.guide.ui.navArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchScreenViewModel @Inject constructor(
    private val service: IAudioContentService,
    private val savedStateHandle: SavedStateHandle,
    val authorizationManager: AuthorizationManager
) : ViewModel() {

    val navArgs: SearchScreenRouteNavArgs = savedStateHandle.navArgs()

    private val _state = MutableStateFlow(SearchScreenState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val exhibitionResponse = service.listAllExhibitions(
                title = navArgs.searchText,
            )
            _state.update {
                it.copy(exhibitions = exhibitionResponse.rows)
            }
            val exhibitResponse = service.listExhibitSimplifyInfo(title = navArgs.searchText)
            _state.update {
                it.copy(exhibits = exhibitResponse.rows)
            }
        }
    }

}

data class SearchScreenState(
    val exhibitions: List<ExhibitionSimplifyInfo> = emptyList(),
    val exhibits: List<ExhibitSimplifyInfo> = emptyList()
)