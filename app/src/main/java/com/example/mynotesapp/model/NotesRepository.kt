package com.example.mynotesapp.model

import android.content.Context
import androidx.room.Room
import javax.inject.Inject

class NotesRepository @Inject constructor(val db: NotesDao) {
    suspend fun getAllNotes() = db.getAllNotes()
    suspend fun deleteNote(note: Note) : Int = db.deletNote(note)
    suspend fun insertNote(note: Note) : Long = db.insertNote(note)
}