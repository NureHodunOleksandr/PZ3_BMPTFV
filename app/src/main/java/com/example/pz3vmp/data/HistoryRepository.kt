package com.example.pz3vmp.data

interface HistoryRepository {
    fun append(entry: String)
    fun readAll(): List<String>
    fun clear()
}
