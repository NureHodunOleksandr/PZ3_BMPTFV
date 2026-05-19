package com.example.pz3vmp.data

import android.content.Context
import java.io.File

class FileHistoryRepository(
    context: Context,
    fileName: String = "advanced_calculator_history.txt",
) : HistoryRepository {
    private val historyFile = File(context.filesDir, fileName)

    override fun append(entry: String) {
        historyFile.parentFile?.mkdirs()
        historyFile.appendText("$entry\n")
    }

    override fun readAll(): List<String> {
        if (!historyFile.exists()) {
            return emptyList()
        }
        return historyFile.readLines().filter { it.isNotBlank() }
    }

    override fun clear() {
        if (historyFile.exists()) {
            historyFile.writeText("")
        }
    }
}
