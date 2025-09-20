package com.abood.NotesApp.presentaion.note

import com.abood.NotesApp.domain.model.Note
import com.abood.NotesApp.domain.util.NoteOrder

sealed class NotesEvent {
    data class Order(val noteOrder: NoteOrder) : NotesEvent()
    data class DeleteNote(val note: Note) : NotesEvent()
    object  RestoreNote : NotesEvent()
    object  ToggleOrderSection : NotesEvent()

}