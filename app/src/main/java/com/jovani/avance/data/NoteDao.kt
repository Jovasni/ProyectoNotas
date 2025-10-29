package com.jovani.avance.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note): Long

    @Update
    suspend fun updateNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("SELECT * FROM notes WHERE isTask = 0 ORDER BY creationDate DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE isTask = 1 ORDER BY dueDate ASC")
    fun getAllTasks(): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Long): Note?

    @Query("SELECT * FROM notes WHERE title LIKE :searchQuery OR description LIKE :searchQuery")
    fun searchNotesAndTasks(searchQuery: String): Flow<List<Note>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMultimedia(multimedia: Multimedia)

    @Query("SELECT * FROM multimedia WHERE noteId = :noteId")
    fun getMultimediaForNote(noteId: Long): Flow<List<Multimedia>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: Reminder)

    @Query("SELECT * FROM reminders WHERE noteId = :noteId")
    fun getRemindersForNote(noteId: Long): Flow<List<Reminder>>

    @Delete
    suspend fun deleteMultimedia(multimedia: Multimedia)

    @Delete
    suspend fun deleteReminder(reminder: Reminder)
}
