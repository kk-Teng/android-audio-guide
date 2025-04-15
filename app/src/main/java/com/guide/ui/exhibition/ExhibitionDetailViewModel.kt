package com.guide.ui.exhibition

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.remote.IAudioContentService
import com.guide.model.Exhibit
import com.guide.model.Exhibition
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
    private val service: IAudioContentService
) : ViewModel() {

    private val navArg = savedStateHandle.navArgs<ExhibitionDetailScreenNavArg>()

    private val _state = MutableStateFlow(ExhibitionDetailScreenState())

    val state = _state.asStateFlow()

    fun init() {
        _state.update {
            val exhibition = navArg
            it.copy(
                exhibition = Exhibition(
                    exhibitionId = exhibition.id,
                    picUrl = exhibition.picUrl,
                    title = exhibition.title,
                    subTitle = exhibition.subTitle,
                    hours = exhibition.hours,
                    spend = exhibition.spend,
                    description = exhibition.description
                )
            )
        }
        viewModelScope.launch {
            val response = service.listAllExhibitsByExhibitionId(navArg.id)
            _state.update {
                it.copy(exhibits = response.rows)
            }
        }
    }


}

data class ExhibitionDetailScreenState(
    val exhibition: Exhibition = Exhibition(),
    val exhibits: List<Exhibit> = Exhibit.samples
)