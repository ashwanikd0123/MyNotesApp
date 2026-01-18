package com.example.mynotesapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mynotesapp.model.Note


class NotesViewModel : ViewModel() {
    private var counter = 0

    private val _notes = mutableListOf<Note>()
    val notes: List<Note> = _notes

    private val _addedNote = MutableLiveData<Note>()
    val addedNote: LiveData<Note> = _addedNote

    private val _deletedNote = MutableLiveData<Note>()
    val deletedNote: LiveData<Note> = _deletedNote

    fun addNote(title: String, description: String)  {
        val note =Note(counter++, title, description)
        _notes.add(note)
        _addedNote.value = note
    }

    fun removeNote(title: String, description: String)  {
        notes.filter {
            it.title == title && it.description == description
        }.forEach {
            _notes.remove(it)
            _deletedNote.value = it
        }
    }

    fun removeNote(note: Note) {
        _notes.remove(note)
        _deletedNote.value = note
    }

    class Factory : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return NotesViewModel() as T
        }
    }
}