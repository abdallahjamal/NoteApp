package com.abood.NotesApp.domain.use_case

import com.abood.NotesApp.domain.model.Note
import com.abood.NotesApp.domain.repository.NoteRepository

class GetNoteUseCase (
    private val repository: NoteRepository
) {

    suspend operator fun invoke(id:Int) : Note?{
        return repository.getNoteById(id)
    }
}