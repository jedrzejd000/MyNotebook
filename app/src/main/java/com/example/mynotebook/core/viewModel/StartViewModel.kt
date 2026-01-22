package com.example.mynotebook.core.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotebook.NoteDao
import com.example.mynotebook.core.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class StartViewModel(
    private val noteDao: NoteDao
) : ViewModel() {

    //    private val _noteList = MutableStateFlow(mutableStateListOf<Note>())
    val noteList: Flow<List<Note>> = noteDao.getNoteList()
    val newNoteName = mutableStateOf("")
    val showInputDialogBoolean = mutableStateOf(false)
    val showSearchDialogBoolean = mutableStateOf(false)
    val showSortDialogBoolean = mutableStateOf(false)

    fun setShowInputDialog(it: Boolean) {
        showInputDialogBoolean.value = it
    }

    fun setShowSearchDialog(it: Boolean) {
        showSearchDialogBoolean.value = it
    }

    fun setShowSortDialog(it: Boolean) {
        showSortDialogBoolean.value = it
    }

    fun addNote(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.addNote(
                Note(
                    name = name,
                    content = "",
                    editDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")).toString()
                )
            )
            showInputDialogBoolean.value = false
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSortOption(option: SortOption) {
        _sortOption.value = option
    }


    private val _searchQuery = MutableStateFlow("")
    private val _sortOption = MutableStateFlow(SortOption.DATE_NEWEST)
    private val _noteList = MutableStateFlow<List<Note>>(emptyList())

    val searchQuery = _searchQuery.asStateFlow()
    val sortOption = _sortOption.asStateFlow()


    val filteredAndSortedNotes = combine(
        noteList, _searchQuery, _sortOption
    ) { notes, query, sort ->
        notes
            .filter { it.name.contains(query, ignoreCase = true) }
            .sortedWith(
                when (sort) {
                    SortOption.NAME_ASC -> compareBy { it.name.lowercase() }
                    SortOption.NAME_DESC -> compareByDescending { it.name.lowercase() }
                    SortOption.DATE_NEWEST -> compareByDescending { it.editDate }
                    SortOption.DATE_OLDEST -> compareBy { it.editDate }
                }
            )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
}


enum class SortOption {
    NAME_ASC,       // A → Z
    NAME_DESC,      // Z → A
    DATE_NEWEST,    // Najnowsze
    DATE_OLDEST     // Najstarsze
}