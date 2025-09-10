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
class SingleExhibitDetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val service: IAudioContentService
) : ViewModel() {

    private val navArgs = savedStateHandle.navArgs<SingleExhibitDetailScreenNavArgs>()
    private val _state = MutableStateFlow(SingleExhibitDetailState())

    val state = _state.asStateFlow()

    fun init(onFailure: () -> Unit, onSuccess: (exhibit: Exhibit) -> Unit) {
        LoadingScreenManager.showLoader()
        viewModelScope.launch {
            val exhibitResponse = service.getExhibitDetailById(navArgs.exhibitId)
            if (exhibitResponse.code == 200) {
                val data = exhibitResponse.data
                val exhibit = Exhibit(
                    picUrl = data.picUrl,
                    era = data.era,
                    title = data.title,
                    information = data.information,
                    introduction = data.introduction,
                    exhibitionId = data.exhibitionId,
                    audioUrl = data.audioUrl
                )
                _state.update {
                    it.copy(
                        exhibit = exhibit,
                        exhibitionPicUrl = data.exhibitionPicUrl,
                        exhibitionTitle = data.exhibitionTitle,
                        exhibitionSubTitle = data.exhibitionSubTitle
                    )
                }
                LoadingScreenManager.hideLoader()
                onSuccess.invoke(exhibit)
            } else {
                LoadingScreenManager.hideLoader()
                onFailure.invoke()
            }
        }
    }

}

data class SingleExhibitDetailState(
    val exhibit: Exhibit = Exhibit(),
    val exhibitionPicUrl: String = "",
    val exhibitionTitle: String = "",
    val exhibitionSubTitle: String = "",
)
