package com.abood.NotesApp.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.abood.NotesApp.presentaion.ui.theme.BabyBlue
import com.abood.NotesApp.presentaion.ui.theme.LightGreen
import com.abood.NotesApp.presentaion.ui.theme.RedOrange
import com.abood.NotesApp.presentaion.ui.theme.RedPink
import com.abood.NotesApp.presentaion.ui.theme.Violet

@Entity
data class Note(
    val title : String,
    val content : String,
    val timestamp: Long,
    val color : Int,
    @PrimaryKey val id : Int?= null
){
    companion object{
        val noteColors = listOf(RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }
}

class InvalidNoteException(message : String): Exception(message)