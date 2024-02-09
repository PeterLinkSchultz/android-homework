package com.android.main.data

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.main.data.dto.CharacterDto

class CharactersPagingSource: PagingSource<Int, CharacterDto>() {
    override fun getRefreshKey(state: PagingState<Int, CharacterDto>): Int = FIRST_PAGE
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterDto> {
        val page = params.key ?: FIRST_PAGE

        return kotlin.runCatching {
            Network.api.getCharacterList(page)
        }.fold(
            onSuccess = {
                Log.i("Response", it.results.toString())
                LoadResult.Page(
                    data = it.results,
                    prevKey = null,
                    nextKey = if (it.info.next != null) page + 1 else null
                )
            },
            onFailure = {
                Log.i("Response error", it.stackTraceToString())
                LoadResult.Error(it)
            }
        )
    }

    private companion object {
        const val FIRST_PAGE = 1
    }
}