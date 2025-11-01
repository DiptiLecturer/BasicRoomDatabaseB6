package org.freedu.basicroomb6.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import org.freedu.basicroomb6.entity.Note

@Dao
interface NoteDao {
    @Insert
    suspend fun insertNote(note: Note)

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<Note>
}