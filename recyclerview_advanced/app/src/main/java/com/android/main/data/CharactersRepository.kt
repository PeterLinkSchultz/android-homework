package com.android.main.data

import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.android.main.data.dto.CharacterDto
import kotlinx.coroutines.flow.Flow

class CharactersRepository {

    fun getPagedList(): Flow<PagingData<CharacterDto>> {
        return Pager(
            config = PagingConfig(pageSize =  20),
            pagingSourceFactory = { CharactersPagingSource() }
        ).flow
    }
}