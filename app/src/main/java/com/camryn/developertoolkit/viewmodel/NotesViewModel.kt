package com.camryn.developertoolkit.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import com.camryn.developertoolkit.model.Note

class NotesViewModel : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private var nextId = 0

    fun addNote(text: String) {
        _notes.update {
            it + Note(nextId++, text)
        }
    }

    fun deleteNote(id: Int) {
        _notes.update { list -> list.filterNot { it.id == id } }
    }
}