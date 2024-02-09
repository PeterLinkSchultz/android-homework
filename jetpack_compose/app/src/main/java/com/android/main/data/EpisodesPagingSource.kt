package com.android.main.data

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.main.data.dto.EpisodeDto
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class EpisodesPagingSource(private val urls: List<String>): PagingSource<Int, EpisodeDto>() {
    override fun getRefreshKey(state: PagingState<Int, EpisodeDto>): Int = FIRST_PAGE

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, EpisodeDto> {
        val page = params.key ?: FIRST_PAGE

        return kotlin.runCatching {
            coroutineScope {
                delay(1000)
                val requestList: MutableList<Deferred<EpisodeDto>> = mutableListOf()
                val lastIndex = if (urls.size > page * PAGE_SIZE) page * PAGE_SIZE else urls.size
                val subUrls = urls.subList((page - 1) * PAGE_SIZE, lastIndex)

                subUrls.map {
                    url -> val id = url.substringAfter("episode/").toInt()

                    requestList.add(async { Network.api.getEpisode(id) })
                }

                requestList.awaitAll()
            }
        }.fold(
            onSuccess = {
                LoadResult.Page(
                    data = it,
                    prevKey = null,
                    nextKey = if (urls.size < page * PAGE_SIZE) null else page + 1,
                )
            },
            onFailure = {
                LoadResult.Error(it)
            }
        )
    }


    private companion object {
        const val FIRST_PAGE = 1
        const val PAGE_SIZE = 10
    }
}