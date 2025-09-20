package com.abood.NotesApp.presentaion.add_edite_note

data class NoteTextFieldState (
    val text: String = "",
    val hint: String = "",
    val isHintVisible: Boolean = true
)