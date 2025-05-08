package com.guide.ui.exhibition

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.local.AuthorizationManager
import com.guide.data.remote.IAudioContentService
import com.guide.model.ExhibitSimplifyInfo
import com.guide.model.Exhibition
import com.guide.ui.loading.LoadingScreenManager
import com.guide.ui.navArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExhibitionDetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val service: IAudioContentService,
    val authorizationManager: AuthorizationManager
) : ViewModel() {

    private val navArg = savedStateHandle.navArgs<ExhibitionDetailScreenNavArg>()

    private val _state = MutableStateFlow(ExhibitionDetailScreenState())

    val state = _state.asStateFlow()

    fun init() {
        viewModelScope.launch {
            LoadingScreenManager.showLoader()
            val exhibitionDetailResponse = service.getExhibitionDetailById(navArg.id)
            val exhibition = exhibitionDetailResponse.data
            _state.update {
                it.copy(
                    exhibition = Exhibition(
                        exhibitionId = exhibition.exhibitionId,
                        picUrl = exhibition.picUrl,
                        title = exhibition.title,
                        subTitle = exhibition.subTitle,
                        hours = exhibition.hours,
                        spend = exhibition.spend,
                        description = exhibition.description
                    )
                )
            }
            val exhibitsResponse = service.listExhibitSimplifyInfo(exhibitionId = navArg.id)
            _state.update {
                it.copy(exhibits = exhibitsResponse.rows)
            }
            LoadingScreenManager.hideLoader()
        }
    }


}

data class ExhibitionDetailScreenState(
    val exhibition: Exhibition = Exhibition(),
    val exhibits: List<ExhibitSimplifyInfo> = emptyList()
)