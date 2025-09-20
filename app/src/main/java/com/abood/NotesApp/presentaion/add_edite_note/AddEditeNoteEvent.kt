package com.abood.NotesApp.presentaion.add_edite_note

import androidx.compose.ui.focus.FocusState

sealed class AddEditeNoteEvent {
    data class EnteredTitle(val value: String): AddEditeNoteEvent()
    data class ChangeTitleFocus(val focusState: FocusState): AddEditeNoteEvent()
    data class EnteredContent(val value: String): AddEditeNoteEvent()
    data class ChangeContentFocus(val focusState: FocusState): AddEditeNoteEvent()
    data class ChangeColor(val color: Int): AddEditeNoteEvent()
    object SaveNote: AddEditeNoteEvent()

}