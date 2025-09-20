package com.abood.NotesApp.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.abood.NotesApp.data.data_source.dao.NoteDao
import com.abood.NotesApp.domain.model.Note


@Database(
    entities = [Note::class],
    version = 1
)
abstract class NoteDatabase: RoomDatabase(){
    abstract val noteDao : NoteDao

    companion object {
        const val DATABASE_NAME = "notes_db"
    }
}