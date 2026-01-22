package com.example.mynotebook.core.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotebook.NoteDao
import com.example.mynotebook.core.model.Note
import com.example.mynotebook.core.navigation.NavigationScreenList
import com.example.mynotebook.core.navigation.Navigator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class NoteViewModel(
    private val noteDao: NoteDao,
    private val navigator: Navigator,
) : ViewModel() {

    private val _note = MutableStateFlow<Note?>(null)
    val note: StateFlow<Note?> = _note
    val hasFirstLoad = mutableStateOf(false)
    val showDeleteDialogBoolean = mutableStateOf(false)
    val showInputDialogBoolean = mutableStateOf(false)
    val showNoteOptionDialogBoolean = mutableStateOf(false)
    val  editModeBoolean = mutableStateOf(false)

    fun initNote(id: Int) {
        viewModelScope.launch {
            noteDao.getNote(id).collect { loadedNote ->
                _note.value = loadedNote
            }
        }
    }

    fun setShowDeleteDialogBoolean(boolean: Boolean) {
        showDeleteDialogBoolean.value = boolean
    }

    fun setEditModeBoolean(boolean: Boolean) {
        editModeBoolean.value = boolean
    }

    fun setShowNoteOptionDialogBoolean(boolean: Boolean) {
        showNoteOptionDialogBoolean.value = boolean
    }

    fun setShowInputDialogBoolean(boolean: Boolean) {
        showInputDialogBoolean.value = boolean
    }

    fun deleteNote() {
        viewModelScope.launch(Dispatchers.IO) {
            val note = _note.value
            if(note !=null) {
                val id = noteDao.deleteNote(note)
                if (id > 0) {
                    withContext(Dispatchers.Main) {
                        showDeleteDialogBoolean.value = false
                        navigator.goTo(NavigationScreenList.StartScreen.route)
                    }
                }
            }
        }
    }

    fun editName(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.updateNoteName(note.value?.id ?: -1, name)
            showInputDialogBoolean.value = false
        }
    }

    fun updateNote(content: String) {
        viewModelScope.launch {
            val note = note.value
            if(note!=null) {
                noteDao.updateNoteContent(
                    noteId = note.id,
                    content = content,
                    editDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")).toString()
                )
            }
            editModeBoolean.value = false
        }
    }

}
