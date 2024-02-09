package com.android.main.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.android.main.data.dto.EpisodeDto
import kotlinx.coroutines.flow.Flow

class EpisodesRepository {

    fun getEpisodeList(urls: List<String>): Flow<PagingData<EpisodeDto>> {
        return Pager(
            config = PagingConfig(pageSize = 1),
            pagingSourceFactory = { EpisodesPagingSource(urls) }
        ).flow
    }

    suspend fun getEpisode(episode: Int): EpisodeDto {
        return Network.api.getEpisode(episode)
    }
}