package com.abood.NotesApp.domain.use_case

import com.abood.NotesApp.domain.model.Note
import com.abood.NotesApp.domain.repository.NoteRepository

class DeleteNoteUseCase (
    private val repository: NoteRepository
){

    suspend operator fun invoke(note: Note){
        repository.deleteNote(note)
    }
}