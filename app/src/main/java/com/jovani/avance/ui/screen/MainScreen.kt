package com.jovani.avance.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jovani.avance.data.Note
import com.jovani.avance.ui.viewmodel.NoteViewModel

@Composable
fun MainScreen(viewModel: NoteViewModel, navController: NavController) {
    var tabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Notas", "Tareas")

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("note_detail/-1") }) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            TabRow(selectedTabIndex = tabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = tabIndex == index,
                        onClick = { tabIndex = index },
                        text = { Text(text = title) }
                    )
                }
            }
            when (tabIndex) {
                0 -> NotesScreen(viewModel, navController)
                1 -> TasksScreen(viewModel, navController)
            }
        }
    }
}

@Composable
fun NotesScreen(viewModel: NoteViewModel, navController: NavController) {
    val notes by viewModel.notes.collectAsState(initial = emptyList())
    LazyColumn {
        items(notes) { note ->
            NoteItem(note = note, navController = navController)
        }
    }
}

@Composable
fun TasksScreen(viewModel: NoteViewModel, navController: NavController) {
    val tasks by viewModel.tasks.collectAsState(initial = emptyList())
    LazyColumn {
        items(tasks) { task ->
            NoteItem(note = task, navController = navController)
        }
    }
}

@Composable
fun NoteItem(note: Note, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { navController.navigate("note_detail/${note.id}") },
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = note.title)
            Text(text = note.description)
        }
    }
}
