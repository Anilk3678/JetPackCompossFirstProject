package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Room DataBase ke liye Ek Annotaion lagana hota hai @Entity ke naam se Annotaion ke liye hume Dependency add karni hogi
@Entity(tableName = "notes_table") // For table name
data class Note(
    @PrimaryKey(autoGenerate = true) val id : Int=0,
    val title : String,
    val content : String
)