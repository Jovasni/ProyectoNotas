package com.jovani.avance.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val creationDate: Date,
    val isTask: Boolean = false,
    val dueDate: Date? = null,
    val isCompleted: Boolean = false
)
