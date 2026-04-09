package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local.Note
import com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.repositery.NoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository): ViewModel() {

    val notes = repository.getAllNotes()
        .stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(), emptyList())

    fun addNotes(title: String, content: String) = viewModelScope.launch {
        repository.addNote(Note(0,title,content))
    }
}