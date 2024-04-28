package com.example.main.presentation

sealed class LoadDataState<T> {
    data class Success<T>(val model: T) : LoadDataState<T>()
    class Loading<T>: LoadDataState<T>()
    class Empty<T>(): LoadDataState<T>()
}
