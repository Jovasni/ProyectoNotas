package com.jovani.avance.data.repository

import com.jovani.avance.data.Multimedia
import com.jovani.avance.data.Note
import com.jovani.avance.data.Reminder
import kotlinx.coroutines.flow.Flow

interface NoteRepository {

    fun getAllNotes(): Flow<List<Note>>

    fun getAllTasks(): Flow<List<Note>>

    suspend fun getNoteById(noteId: Long): Note?

    fun searchNotesAndTasks(searchQuery: String): Flow<List<Note>>

    suspend fun insertNote(note: Note): Long

    suspend fun updateNote(note: Note)

    suspend fun deleteNote(note: Note)

    fun getMultimediaForNote(noteId: Long): Flow<List<Multimedia>>

    suspend fun insertMultimedia(multimedia: Multimedia)

    suspend fun deleteMultimedia(multimedia: Multimedia)

    fun getRemindersForNote(noteId: Long): Flow<List<Reminder>>

    suspend fun insertReminder(reminder: Reminder)

    suspend fun deleteReminder(reminder: Reminder)
}
