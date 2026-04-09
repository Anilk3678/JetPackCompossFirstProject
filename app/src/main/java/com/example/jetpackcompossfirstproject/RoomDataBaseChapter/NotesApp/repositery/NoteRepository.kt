package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.repositery

import com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local.Note
import com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local.NoteDao
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: NoteDao) {

    // Ek Function Banaye ge Data Ko Add karwane ke liye or Repository ek midle layer hai jo DAO ko use karke ViewModel ko Data deta hai

    suspend fun addNote(note: Note) = dao.insertNote(note)

    fun getAllNotes(): Flow<List<Note>> = dao.getAllNote()


}