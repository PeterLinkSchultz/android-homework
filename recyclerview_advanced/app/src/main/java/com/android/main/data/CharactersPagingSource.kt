package com.android.main.data

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.main.data.dto.CharacterDto

class CharactersPagingSource: PagingSource<Int, CharacterDto>() {
    override fun getRefreshKey(state: PagingState<Int, CharacterDto>): Int = FIRST_PAGE
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterDto> {
        val page = params.key ?: FIRST_PAGE

//        val response = Network.api.getList(page)
//        Log.i("load response", response.toString())
        return kotlin.runCatching {
            Log.i("load get list", page.toString())
            Network.api.getList(page)
        }.fold(
            onSuccess = {
                Log.i("loaded", it.info.toString())
                LoadResult.Page(
                    data = it.results,
                    prevKey = null,
                    nextKey = if (it.info.next != null) null else page + 1
                )
            },
            onFailure = {
                Log.i("load Error", it.toString())
                LoadResult.Error(it)
            }
        )
    }

    private companion object {
        const val FIRST_PAGE = 1
    }
}