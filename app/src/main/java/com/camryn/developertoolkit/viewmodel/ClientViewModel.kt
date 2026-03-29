package com.camryn.developertoolkit.viewmodel

import androidx.lifecycle.ViewModel
import com.camryn.developertoolkit.model.Client
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class ClientViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(Client())
    val uiState: StateFlow<Client> = _uiState

    fun setName(value: String) = _uiState.update { it.copy(name = value) }
    fun setSurname(value: String) = _uiState.update { it.copy(surname = value) }
}