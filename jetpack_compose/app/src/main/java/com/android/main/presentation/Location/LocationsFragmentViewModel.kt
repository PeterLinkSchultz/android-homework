package com.android.main.presentation.Location

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.android.main.data.CharactersRepository
import com.android.main.data.LocationsRepository
import com.android.main.data.dto.LocationDetailDto
import kotlinx.coroutines.flow.Flow

class LocationsFragmentViewModel: ViewModel() {

    private val repository = LocationsRepository()

    fun getList(): Flow<PagingData<LocationDetailDto>> {
        return repository.getPagedList().cachedIn(viewModelScope)
    }
}