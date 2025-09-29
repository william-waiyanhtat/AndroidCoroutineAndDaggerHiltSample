package com.trio.couroutinesample

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UserState>(UserState.Loading)
    val uiState: StateFlow<UserState> = _uiState

    init{
        fetchUser()
    }

     fun fetchUser() {
         _uiState.value = UserState.Loading

         viewModelScope.launch {
             try{
                 val userName = repository.loadUserName()
                 _uiState.value = UserState.Loaded(userName)
             }catch (e: Exception){
                 _uiState.value = UserState.Error
             }
         }
     }
}

sealed class UserState{
    object Loading: UserState()
    data class Loaded(val name: String): UserState()
    object Error: UserState()
}