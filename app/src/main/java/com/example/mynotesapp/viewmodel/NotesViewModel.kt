package com.example.mynotesapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mynotesapp.model.Note
import com.example.mynotesapp.model.NotesRepository
import kotlinx.coroutines.launch


class NotesViewModel(val noteRepo: NotesRepository) : ViewModel() {
    private var counter = 0

    private val _notes = mutableListOf<Note>()
    val notes: List<Note> = _notes

    private val _addedNote = MutableLiveData<Note>()
    val addedNote: LiveData<Note> = _addedNote

    private val _deletedNote = MutableLiveData<Note>()
    val deletedNote: LiveData<Note> = _deletedNote

    private val _listUpdated = MutableLiveData<Boolean>()
    val listUpdated: LiveData<Boolean> = _listUpdated

    init {
        viewModelScope.launch {
            _notes.addAll(noteRepo.getAllNotes())
            _listUpdated.value = true
        }
    }

    fun addNote(title: String, description: String)  {
        var note = Note(title = title, description = description)
        viewModelScope.launch {
            val id = noteRepo.insertNote(note)
            note = Note(id.toInt(), title, description)
            _notes.add(note)
            _addedNote.value = note
            _listUpdated.value = true
        }
    }

    fun removeNote(note: Note) {
        viewModelScope.launch {
            val count = noteRepo.deleteNote(note)
            if (count == 0) return@launch
            _notes.remove(note)
            _deletedNote.value = note
            _listUpdated.value = true
        }
    }

    class Factory(val noteRepo: NotesRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return NotesViewModel(noteRepo) as T
        }
    }
}