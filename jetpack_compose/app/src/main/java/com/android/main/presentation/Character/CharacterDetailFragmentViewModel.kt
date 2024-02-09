package com.android.main.presentation.Character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.android.main.data.EpisodesRepository
import com.android.main.data.dto.EpisodeDto
import com.android.main.data.getEpisodeId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CharacterDetailFragmentViewModel: ViewModel() {

    private val episodesRepository = EpisodesRepository()

    fun getEpisodeList(urls: List<String>): Flow<PagingData<EpisodeDto>> {
        return episodesRepository.getEpisodeList(urls).cachedIn(viewModelScope)
    }

    suspend fun getFirstEpisode(urls: List<String>): EpisodeDto {
        return episodesRepository.getEpisode(urls[0].getEpisodeId())
    }
}