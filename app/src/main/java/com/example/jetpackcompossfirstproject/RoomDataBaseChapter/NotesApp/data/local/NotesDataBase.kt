package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [Note::class], version =1, exportSchema = false)
abstract class NotesDataBase: RoomDatabase() {

    abstract fun notesDao(): NoteDao

    companion object{ //-> Singleton Design Pattern
        @Volatile    //-> ese INSTANCE Varible thread safe rahe ga
        private var INSTANCE : NotesDataBase? =null

        fun getDatabase(context : Context) : NotesDataBase {
            return INSTANCE ?: synchronized(this){
                Room.databaseBuilder(
                    context.applicationContext,
                    NotesDataBase::class.java,
                    "notes_database"
                ).build().also { INSTANCE=it }

            }
        }
    }
}