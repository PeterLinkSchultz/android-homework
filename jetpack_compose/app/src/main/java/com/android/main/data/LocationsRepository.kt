package com.android.main.data

import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.android.main.data.dto.CharacterDto
import com.android.main.data.dto.LocationDetailDto
import kotlinx.coroutines.flow.Flow

class LocationsRepository {

    fun getPagedList(): Flow<PagingData<LocationDetailDto>> {
        return Pager(
            config = PagingConfig(pageSize = 5),
            pagingSourceFactory = { LocationsPagingSource() }
        ).flow
    }
}