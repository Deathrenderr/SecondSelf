package com.example.secondself

import android.content.Context

class LocalDataReader(
    private val context: Context
) {

    fun readDocuments(): String {
        return readAsset("documents.json")
    }

    fun readCalendar(): String {
        return readAsset("calendar.json")
    }

    fun readMessages(): String {
        return readAsset("messages.json")
    }

    fun readNotes(): String {
        return readAsset("notes.json")
    }

    private fun readAsset(fileName: String): String {
        return context.assets
            .open(fileName)
            .bufferedReader()
            .use { it.readText() }
    }
}