package com.android.main.entity

interface Character {
    val id: Int
    val name: String
    val image: String
    val location: Location
    val status: Status
    val species: String
    val episode: List<String>
    val gender: String
}