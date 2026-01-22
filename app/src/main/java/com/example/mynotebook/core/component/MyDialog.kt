package com.example.mynotebook.core.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.mynotebook.core.viewModel.SortOption


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputDialog(
    setShowDialogBoolean: (Boolean) -> Unit,
    confirm: (String) -> Unit,
) {
    var text by remember { mutableStateOf("") }

    Dialog(onDismissRequest = { setShowDialogBoolean(false) }) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Wprowadź tytuł",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(16.dp))
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.secondary),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.secondary,
                        unfocusedContainerColor = MaterialTheme.colorScheme.secondary,
                        disabledContainerColor = MaterialTheme.colorScheme.secondary,
                    ),
                )
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    MyButtonText(
                        text = "ok",
                        onClick = {
                            confirm(text)
                        }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    MyButtonText(
                        text = "annuluj",
                        onClick = {
                            setShowDialogBoolean(false)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmDialog(
    message: String,
    confirm: () -> Unit,
    cancel: () -> Unit
) {
    Dialog(onDismissRequest = cancel) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    MyButtonText(
                        text = "Tak",
                        onClick = confirm
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    MyButtonText(
                        text = "Nie",
                        onClick = cancel
                    )
                }
            }
        }
    }
}

@Composable
fun NoteOptionDialog(
    setShowInputDialogBoolean: () -> Unit,
    setEditMode: () -> Unit,
    deleteNote: () -> Unit,
    onDismissRequest: () -> Unit
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .padding(16.dp)
                .wrapContentHeight()
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Wybierz opcje",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Edytuj tytuł",
                        onClick = { setShowInputDialogBoolean() }
                    )
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Edytuj notatke",
                        onClick = { setEditMode() }
                    )
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Usuń notatke",
                        onClick = { deleteNote() }
                    )
                }
            }
        }
    }
}

@Composable
fun SortDialog(
    onDismissRequest: () -> Unit,
    setSortOption: (SortOption) -> Unit,
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .padding(16.dp)
                .wrapContentHeight()
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Sortuj:",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(
                        onClick = {
                            onDismissRequest()
                        }
                    ) {
                        Icon(
                            tint = MaterialTheme.colorScheme.primary,
                            imageVector = Icons.Default.Close,
                            contentDescription = null
                        )
                    }
                }
                Spacer(modifier = Modifier.height(5.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MyButtonText(
                        modifier = Modifier
                            .fillMaxWidth(),
                        text = "Od najnowszej daty edycji",
                        onClick = { setSortOption(SortOption.DATE_NEWEST) }
                    )
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Od najstarszej daty edycji",
                        onClick = { setSortOption(SortOption.DATE_OLDEST) }
                    )
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Alfabetycznie rosnąco",
                        onClick = { setSortOption(SortOption.NAME_ASC) }
                    )
                    MyButtonText(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Alfabetycznie malejąco",
                        onClick = { setSortOption(SortOption.NAME_DESC) }
                    )
                }
            }
        }
    }
}