package com.jovani.avance.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jovani.avance.data.Note
import com.jovani.avance.ui.viewmodel.NoteViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreen(
    noteId: Long,
    viewModel: NoteViewModel,
    navController: NavController
) {
    val isNewNote = noteId == -1L

    val noteState by if (!isNewNote) {
        viewModel.getNoteById(noteId).collectAsState(initial = null)
    } else {
        remember { mutableStateOf(null) }
    }

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isTask by remember { mutableStateOf(false) }
    var isCompleted by remember { mutableStateOf(false) }
    var dueDate by remember { mutableStateOf<Date?>(null) }

    LaunchedEffect(noteState) {
        noteState?.let { note ->
            title = note.title
            description = note.description
            isTask = note.isTask
            isCompleted = note.isCompleted
            dueDate = note.dueDate
        }
    }

    val onSave = {
        val note = if (isNewNote) {
            Note(
                title = title,
                description = description,
                creationDate = Date(),
                isTask = isTask,
                isCompleted = isCompleted,
                dueDate = dueDate
            )
        } else {
            noteState!!.copy(
                title = title,
                description = description,
                isTask = isTask,
                isCompleted = isCompleted,
                dueDate = dueDate
            )
        }

        if (isNewNote) {
            viewModel.insertNote(note)
        } else {
            viewModel.updateNote(note)
        }
        navController.popBackStack()
    }

    val onDelete = {
        if (!isNewNote) {
            viewModel.deleteNote(noteState!!)
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isNewNote) "Nueva Nota" else "Editar Nota") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { onSave() }) {
                        Icon(Icons.Default.Save, contentDescription = "Guardar")
                    }
                    if (!isNewNote) {
                        IconButton(onClick = { onDelete() }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Descripción") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 150.dp)
                )
            }

            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Clasificar como Tarea", modifier = Modifier.weight(1f))
                    Switch(checked = isTask, onCheckedChange = { isTask = it })
                }
            }

            if (isTask) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cumplida", modifier = Modifier.weight(1f))
                        Checkbox(checked = isCompleted, onCheckedChange = { isCompleted = it })
                    }
                }
                item {
                    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy, HH:mm", Locale.getDefault()) }
                    val dateText = dueDate?.let { dateFormat.format(it) } ?: "No asignada"

                    OutlinedButton(
                        onClick = { /* TODO: Implementar selector de fecha y hora */ },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Fecha de vencimiento: $dateText")
                    }
                }
                item {
                     Button(
                        onClick = { /* TODO: Implementar lógica para posponer */ },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isCompleted // Solo se puede posponer si no está cumplida
                    ) {
                        Text("Posponer Tarea")
                    }
                }
            }
            
            item {
                // Sección de Archivos Multimedia
                Column {
                    Text("Archivos Multimedia", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(onClick = { /* TODO: Implementar selección de archivos */ }) {
                        Text("Adjuntar archivo")
                    }
                     OutlinedButton(onClick = { /* TODO: Implementar captura de foto/video */ }) {
                        Text("Capturar foto o video")
                    }
                    // Aquí iría una lista de los archivos adjuntos
                }
            }
            
             item {
                // Sección de Recordatorios
                Column {
                    Text("Recordatorios", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(onClick = { /* TODO: Implementar lógica de recordatorios */ }) {
                        Text("Añadir recordatorio")
                    }
                    // Aquí iría una lista de los recordatorios
                }
            }
        }
    }
}
