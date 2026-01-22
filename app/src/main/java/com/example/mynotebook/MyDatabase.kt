package com.example.mynotebook

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.RoomDatabase
import com.example.mynotebook.core.model.Note
import kotlinx.coroutines.flow.Flow


@Database(entities = [Note::class], version = 1)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
@Dao
interface NoteDao {

    @Insert
    suspend fun addNote(note: Note): Long

    @Query("SELECT * FROM notes")
    fun getNoteList(): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun getNote(id: Int): Flow<Note>

    @Delete
    suspend fun deleteNote(note: Note): Int

    @Query("UPDATE notes SET name = :newName WHERE id = :noteId")
    suspend fun updateNoteName(noteId: Int, newName: String): Int

    @Query("UPDATE notes SET editDate = :editDate, content = :content WHERE id = :noteId")
    suspend fun updateNoteContent(noteId: Int, content: String, editDate: String): Int
}