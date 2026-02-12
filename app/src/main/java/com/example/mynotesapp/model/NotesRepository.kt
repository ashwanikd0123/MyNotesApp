package com.example.mynotesapp.model

import android.content.Context
import androidx.room.Room

class NotesRepository(context: Context) {
    val db = Room
        .databaseBuilder(context,
            NotesDB::class.java,
            "notes")
        .build()
        .notesDao()

    suspend fun getAllNotes() = db.getAllNotes()
    suspend fun deleteNote(note: Note) : Int = db.deletNote(note)
    suspend fun insertNote(note: Note) : Long = db.insertNote(note)
}