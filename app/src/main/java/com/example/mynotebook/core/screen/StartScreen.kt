package com.example.mynotebook.core.screen

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mynotebook.core.viewModel.StartViewModel
import com.example.mynotebook.core.component.InputDialog
import com.example.mynotebook.core.component.SortDialog
import com.example.mynotebook.core.model.Note
import com.example.mynotebook.core.navigation.NavigationScreenList
import com.example.mynotebook.core.navigation.Navigator
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject

@Composable
fun StartScreen(
    startViewModel: StartViewModel = koinViewModel(),
) {
    LaunchedEffect(Unit) {
        Log.d("start","star12t")
    }
    val notes by startViewModel.filteredAndSortedNotes.collectAsState(emptyList())

    if(startViewModel.showInputDialogBoolean.value) {
        InputDialog(
            setShowDialogBoolean = {
                startViewModel.setShowInputDialog(it)
            },
            confirm = {
                startViewModel.addNote(it)
            },
        )
    }
    if(startViewModel.showSortDialogBoolean.value) {
        SortDialog(
            onDismissRequest = {
                startViewModel.setShowSortDialog(false)
            },
            setSortOption = {
                startViewModel.updateSortOption(it)
            }
        )
    }

    StartScreenContent(
        setShowInputDialog = {
            startViewModel.setShowInputDialog(it)
        },
        setShowSearchDialog = {
            startViewModel.setShowSearchDialog(it)
        },
        setShowFilterDialog = {
            startViewModel.setShowSortDialog(it)
        },
        noteList = notes,
        showSearchDialog = startViewModel.showSearchDialogBoolean.value
    )
}

@Composable
private fun StartScreenContent(
    setShowInputDialog: (Boolean) -> Unit,
    setShowSearchDialog: (Boolean) -> Unit,
    setShowFilterDialog: (Boolean) -> Unit,
    showSearchDialog: Boolean,
    navigator: Navigator = koinInject(),
    noteList: List<Note>
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredList = noteList.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if(!showSearchDialog) {
                        IconButton(onClick = { setShowSearchDialog(true) }) {
                            Icon(
                                tint = MaterialTheme.colorScheme.secondary,
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )
                        }
                    } else {
                        IconButton(
                            onClick = {
                                searchQuery = ""
                                setShowSearchDialog(false)
                            }
                        ) {
                            Icon(
                                tint = MaterialTheme.colorScheme.secondary,
                                imageVector = Icons.Default.Close,
                                contentDescription = null
                            )
                        }
                        TextField(
                            textStyle = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier
                                .heightIn(max = 50.dp)
                                .padding(0.dp),
                            value = searchQuery,
                            onValueChange = {
                                searchQuery = it
                            },
                        )
                    }
                }
                IconButton(onClick = { setShowFilterDialog(true) }) {
                    Icon(
                        tint = MaterialTheme.colorScheme.secondary,
                        imageVector = Icons.Default.List,
                        contentDescription = null
                    )
                }
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(onClick = { setShowInputDialog(true) }) {
                    Icon(
                        tint = MaterialTheme.colorScheme.secondary,
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.secondary)
        ) {
            items(filteredList) { note ->
                NoteCard(
                    note = note,
                    goToNote = {
                        navigator.goTo("${NavigationScreenList.NoteScreen.route}/${note.id}")
                    }
                )
            }
        }
    }
}
@Composable
fun NoteCard(
    note: Note,
    goToNote: () -> Unit,
) {
    OutlinedCard(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .clickable {
                goToNote()
            }
            .fillMaxWidth()
            .height(100.dp)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.secondary
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(0.4f)
            ) {
                Text(
                    text = note.name,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = note.editDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(
                modifier = Modifier
                    .weight(0.6f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = if (note.content.length > 70) note.content.take(70) + "…" else note.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}