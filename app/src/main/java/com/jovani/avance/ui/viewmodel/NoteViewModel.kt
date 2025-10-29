package com.jovani.avance.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.jovani.avance.data.Multimedia
import com.jovani.avance.data.Note
import com.jovani.avance.data.Reminder
import com.jovani.avance.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val notes: Flow<List<Note>> = repository.getAllNotes()
    val tasks: Flow<List<Note>> = repository.getAllTasks()

    val searchResults: Flow<List<Note>> = searchQuery.combine(repository.searchNotesAndTasks("")) { query, allNotes ->
        if (query.isBlank()) {
            allNotes
        } else {
            allNotes.filter { it.title.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun getNoteById(noteId: Long): Flow<Note?> {
        // This is not the most efficient way, but it works for now.
        // A better approach would be to have a dedicated method in the repository.
        return notes.combine(tasks) { notes, tasks ->
            notes.find { it.id == noteId } ?: tasks.find { it.id == noteId }
        }
    }

    fun getMultimediaForNote(noteId: Long): Flow<List<Multimedia>> {
        return repository.getMultimediaForNote(noteId)
    }

    fun getRemindersForNote(noteId: Long): Flow<List<Reminder>> {
        return repository.getRemindersForNote(noteId)
    }

    fun insertNote(note: Note) = viewModelScope.launch {
        repository.insertNote(note)
    }

    fun updateNote(note: Note) = viewModelScope.launch {
        repository.updateNote(note)
    }

    fun deleteNote(note: Note) = viewModelScope.launch {
        repository.deleteNote(note)
    }

    fun insertMultimedia(multimedia: Multimedia) = viewModelScope.launch {
        repository.insertMultimedia(multimedia)
    }

    fun deleteMultimedia(multimedia: Multimedia) = viewModelScope.launch {
        repository.deleteMultimedia(multimedia)
    }

    fun insertReminder(reminder: Reminder) = viewModelScope.launch {
        repository.insertReminder(reminder)
    }

    fun deleteReminder(reminder: Reminder) = viewModelScope.launch {
        repository.deleteReminder(reminder)
    }
}

class NoteViewModelFactory(private val repository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
