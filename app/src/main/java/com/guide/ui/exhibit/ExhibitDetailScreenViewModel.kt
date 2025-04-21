package com.guide.ui.exhibit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.remote.IAudioContentService
import com.guide.model.Exhibit
import com.guide.ui.navArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ExhibitDetailScreenViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val service: IAudioContentService
) : ViewModel() {

    val navArgs = savedStateHandle.navArgs<ExhibitDetailScreenNavArgs>()
    private val _state = MutableStateFlow(ExhibitDetailScreenState())
    val state = _state.asStateFlow()

    fun init() {
        viewModelScope.launch {
            val response = service.listAllExhibitsByExhibitionId(navArgs.exhibitionId)
            _state.update {
                it.copy(
                    exhibits = response.rows,
                    initPage = navArgs.initPage,
                    exhibitionId = navArgs.exhibitionId,
                    exhibitionPicUrl = navArgs.exhibitionPicUrl,
                    exhibitionTitle = navArgs.exhibitionTitle,
                    exhibitionSubTitle = navArgs.exhibitionSubTitle,
                )
            }
        }
    }

}

data class ExhibitDetailScreenState(
    val exhibits: List<Exhibit> = emptyList(),
    val initPage: Int = 0,
    val exhibitionId: Int = 0,
    val exhibitionPicUrl: String = "",
    val exhibitionTitle: String = "",
    val exhibitionSubTitle: String = "",
)