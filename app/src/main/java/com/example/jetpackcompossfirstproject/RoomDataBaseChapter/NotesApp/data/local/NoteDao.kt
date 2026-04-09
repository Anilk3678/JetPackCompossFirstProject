package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// @Dao (Data Access Object) ka Annotation lagana must hai or hum jitne be Operation (work) karane hote hai wo hum yha karate hai
// Like :- Create , Read , Update , Delete, Search etc.
//Or Hum Interface es liye create karte hai ki hum ese kai se bee Access kar sake
@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
   suspend fun insertNote(note: Note)  // Note Data Class Se le ke aaye ge note ko Or For Add New Notes

   @Query("SELECT * FROM notes_table ORDER BY id DESC")
    fun getAllNote() : Flow<List<Note>> // To Find All Notes<Note?> // TO Find All Notes


}