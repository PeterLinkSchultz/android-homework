package com.android.main.presentation

import androidx.lifecycle.ViewModel
import com.android.main.data.dto.CharacterDto

class MainActivityViewModel: ViewModel() {

    private var selectedCharacter: CharacterDto? = null

    fun setCharacter(characterDto: CharacterDto) {
        selectedCharacter = characterDto
    }

    fun getCharacter(): CharacterDto {
        return selectedCharacter!!
    }
}