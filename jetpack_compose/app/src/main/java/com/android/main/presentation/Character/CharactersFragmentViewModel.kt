package com.android.main.presentation.Character

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.android.main.data.CharactersRepository
import com.android.main.data.dto.CharacterDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.stateIn

class CharactersFragmentViewModel: ViewModel() {

    private val repository = CharactersRepository()

    fun getList(): Flow<PagingData<CharacterDto>> {
        return repository.getPagedList().cachedIn(viewModelScope)
    }
}