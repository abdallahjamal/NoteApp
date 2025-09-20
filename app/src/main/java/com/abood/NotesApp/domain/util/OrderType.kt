package com.abood.NotesApp.domain.util

sealed  class OrderType {
    object Ascending: OrderType()
    object Descending: OrderType()
}