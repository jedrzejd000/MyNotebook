package com.example.mynotebook.core.screen

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mynotebook.core.component.ConfirmDialog
import com.example.mynotebook.core.component.InputDialog
import com.example.mynotebook.core.component.NoteOptionDialog
import com.example.mynotebook.core.model.Note
import com.example.mynotebook.core.navigation.NavigationScreenList
import com.example.mynotebook.core.navigation.Navigator
import com.example.mynotebook.core.viewModel.NoteViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@Composable
fun NoteScreen(
    noteId: Int,
    noteViewModel: NoteViewModel = koinViewModel(),
    navigator: Navigator = koinInject()
) {

    val note by noteViewModel.note.collectAsState(
        Note(
            id = -1,
            name = "",
            content = "",
            editDate = ""
        )
    )
    LaunchedEffect(Unit) {
        if (!noteViewModel.hasFirstLoad.value) {
            noteViewModel.initNote(noteId)
        }
    }

    if (noteViewModel.showNoteOptionDialogBoolean.value) {
        NoteOptionDialog(
            setShowInputDialogBoolean = {
                noteViewModel.setShowNoteOptionDialogBoolean(false)
                noteViewModel.setShowInputDialogBoolean(true)
            },
            setEditMode = {
                noteViewModel.setShowNoteOptionDialogBoolean(false)
                noteViewModel.setEditModeBoolean(true)
            },
            deleteNote = {
                noteViewModel.setShowNoteOptionDialogBoolean(false)
                noteViewModel.setShowDeleteDialogBoolean(true)
            },
            onDismissRequest = {
                noteViewModel.setShowNoteOptionDialogBoolean(false)
            }
        )
    }
    if (noteViewModel.showInputDialogBoolean.value) {
        InputDialog(
            setShowDialogBoolean = {
                noteViewModel.setShowInputDialogBoolean(it)
            },
            confirm = {
                noteViewModel.editName(it)
            }
        )
    }
    if (noteViewModel.showDeleteDialogBoolean.value) {
        ConfirmDialog(
            message = "Czy chcesz usunąć notatke?",
            confirm = {
                noteViewModel.deleteNote()
            },
            cancel = {
                noteViewModel.setShowDeleteDialogBoolean(false)
            }
        )
    }
    if (note != null && note?.id != -1) {
        NoteScreenContent(
            note = note!!,
            goToStartScreen = {
                navigator.goTo(NavigationScreenList.StartScreen.route)
            },
            setShowNoteOptionDialogBoolean = {
                noteViewModel.setShowNoteOptionDialogBoolean(true)
            },
            editModeBoolean = noteViewModel.editModeBoolean.value,
            saveNote = {
                noteViewModel.updateNote(it)
            }
        )
    }
}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun NoteScreenContent(
    note: Note,
    goToStartScreen: () -> Unit,
    setShowNoteOptionDialogBoolean: () -> Unit,
    editModeBoolean: Boolean,
    saveNote: (s: String) -> Unit,
) {
    val content = remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        if(content.value.isEmpty()) {
            content.value = note.content
        }
    }
    Scaffold(
        topBar = {
            if (editModeBoolean) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primary),
                    horizontalArrangement = Arrangement.Start
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                saveNote(content.value)
                            }
                        ) {
                            Icon(
                                tint = MaterialTheme.colorScheme.secondary,
                                imageVector = Icons.Default.Check,
                                contentDescription = null
                            )
                        }
                        Text(
                            text = "Zapisz",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primary),
                    horizontalArrangement = Arrangement.Start
                ) {
                    IconButton(
                        onClick = {
                            goToStartScreen()
                        }
                    ) {
                        Icon(
                            tint = MaterialTheme.colorScheme.secondary,
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                    Column(
                        modifier = Modifier.padding(5.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = note.name,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "data edycji: " + note.editDate,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.End
                    ) {
                        IconButton(
                            onClick = {
                                setShowNoteOptionDialogBoolean()
                            }
                        ) {
                            Icon(
                                tint = MaterialTheme.colorScheme.secondary,
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = null
                            )
                        }
                    }
                }
            }
        },
    ) {
        Column(modifier = Modifier.padding(it)) {
            if(editModeBoolean) {
                TextField(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.secondary)
                        .padding(5.dp),
                    value = content.value,
                    onValueChange = { s ->
                        Log.d("start","s "+s)
                        content.value = s
                    },
                    textStyle = MaterialTheme.typography.bodyMedium
                )
            } else {
                Text(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp),
                    text = content.value,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}