package com.android.main.presentation

import com.android.main.data.dto.CharacterDto

interface SelectedCharacterState {
    fun setCharacter(characterDto: CharacterDto)
    fun getCharacter(): CharacterDto
}