package com.jovani.avance.data.repository

import com.jovani.avance.data.Multimedia
import com.jovani.avance.data.Note
import com.jovani.avance.data.NoteDao
import com.jovani.avance.data.Reminder
import kotlinx.coroutines.flow.Flow

class NoteRepositoryImpl(private val noteDao: NoteDao) : NoteRepository {

    override fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()

    override fun getAllTasks(): Flow<List<Note>> = noteDao.getAllTasks()

    override suspend fun getNoteById(noteId: Long): Note? = noteDao.getNoteById(noteId)

    override fun searchNotesAndTasks(searchQuery: String): Flow<List<Note>> = noteDao.searchNotesAndTasks(searchQuery)

    override suspend fun insertNote(note: Note): Long = noteDao.insertNote(note)

    override suspend fun updateNote(note: Note) = noteDao.updateNote(note)

    override suspend fun deleteNote(note: Note) = noteDao.deleteNote(note)

    override fun getMultimediaForNote(noteId: Long): Flow<List<Multimedia>> = noteDao.getMultimediaForNote(noteId)

    override suspend fun insertMultimedia(multimedia: Multimedia) = noteDao.insertMultimedia(multimedia)

    override suspend fun deleteMultimedia(multimedia: Multimedia) = noteDao.deleteMultimedia(multimedia)

    override fun getRemindersForNote(noteId: Long): Flow<List<Reminder>> = noteDao.getRemindersForNote(noteId)

    override suspend fun insertReminder(reminder: Reminder) = noteDao.insertReminder(reminder)

    override suspend fun deleteReminder(reminder: Reminder) = noteDao.deleteReminder(reminder)
}
