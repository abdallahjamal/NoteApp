package com.abood.NotesApp.presentaion.note

import com.abood.NotesApp.domain.model.Note
import com.abood.NotesApp.domain.util.NoteOrder
import com.abood.NotesApp.domain.util.OrderType

data class NoteState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false,
)