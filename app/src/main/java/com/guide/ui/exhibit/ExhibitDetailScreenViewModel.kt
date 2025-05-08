package com.guide.ui.exhibit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.guide.data.remote.IAudioContentService
import com.guide.model.Exhibit
import com.guide.ui.loading.LoadingScreenManager
import com.guide.ui.navArgs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ExhibitDetailScreenViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val audioContentService: IAudioContentService
) : ViewModel() {

    val navArgs = savedStateHandle.navArgs<ExhibitDetailScreenNavArgs>()
    private val _state = MutableStateFlow(ExhibitDetailScreenState())
    val state = _state.asStateFlow()

    fun init(callback: () -> Unit) {
        viewModelScope.launch {
            LoadingScreenManager.showLoader()
            val response = audioContentService.listAllExhibitsByExhibitionId(navArgs.exhibitionId)
            if (response.code == 200) {
                _state.update {
                    it.copy(
                        exhibits = response.rows,
                        currentExhibitIndex = navArgs.initPage,
                        exhibitionId = navArgs.exhibitionId,
                        exhibitionPicUrl = navArgs.exhibitionPicUrl,
                        exhibitionTitle = navArgs.exhibitionTitle,
                        exhibitionSubTitle = navArgs.exhibitionSubTitle,
                    )
                }
                LoadingScreenManager.hideLoader()
            } else {
                LoadingScreenManager.hideLoader()
                callback.invoke()
            }
        }
    }

    fun updateCurrentExhibitIndex(index: Int) {
        val newIndex = index % _state.value.exhibits.size
        _state.update {
            it.copy(currentExhibitIndex = newIndex)
        }
    }

}

data class ExhibitDetailScreenState(
    val exhibits: List<Exhibit> = emptyList(),
    val currentExhibitIndex: Int = -1,
    val exhibitionId: Int = 0,
    val exhibitionPicUrl: String = "",
    val exhibitionTitle: String = "",
    val exhibitionSubTitle: String = "",
)