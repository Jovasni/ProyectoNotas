package com.jovani.avance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.jovani.avance.data.NoteDatabase
import com.jovani.avance.data.repository.NoteRepositoryImpl
import com.jovani.avance.ui.navigation.AppNavigation
import com.jovani.avance.ui.theme.AvanceTheme
import com.jovani.avance.ui.viewmodel.NoteViewModel
import com.jovani.avance.ui.viewmodel.NoteViewModelFactory

class MainActivity : ComponentActivity() {

    private val database by lazy { NoteDatabase.getDatabase(this) }
    private val repository by lazy { NoteRepositoryImpl(database.noteDao()) }
    private val viewModel: NoteViewModel by viewModels {
        NoteViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvanceTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
