package com.example.webservicecontacts.ui

import com.example.webservicecontacts.model.User
import java.io.IOException
import retrofit2.HttpException

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}

sealed interface UserUiState {
    data object Loading : UserUiState
    data class Success(val user: User) : UserUiState
    data class Error(val message: String) : UserUiState
}

fun loadErrorMessage(error: Exception): String = when (error) {
    is IOException -> "Unable to connect. Check your Internet connection and try again."
    is HttpException -> "The service returned error ${error.code()}. Please try again."
    else -> "Unable to load contact data. Please try again."
}
