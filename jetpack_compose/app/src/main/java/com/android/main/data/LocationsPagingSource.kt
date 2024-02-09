package com.android.main.data

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.main.data.dto.LocationDetailDto
import kotlinx.coroutines.delay

class LocationsPagingSource: PagingSource<Int, LocationDetailDto>() {
    override fun getRefreshKey(state: PagingState<Int, LocationDetailDto>): Int = FIRST_PAGE
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, LocationDetailDto> {
        val page = params.key ?: FIRST_PAGE

        return kotlin.runCatching {
            Network.api.getLocationList(page)
        }.fold(
            onSuccess = {
                LoadResult.Page(
                    data = it.results,
                    prevKey = null,
                    nextKey = if (it.info.next != null) page + 1 else null
                )
            },
            onFailure = {
                LoadResult.Error(it)
            }
        )
    }

    private companion object {
        const val FIRST_PAGE = 1
    }
}