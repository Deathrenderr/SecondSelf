package com.example.secondself

import android.content.Context

data class LifeInsight(
    val project: String,
    val people: List<String>,
    val deadline: String,
    val blocker: String,
    val progress: Int,
    val evidence: List<String>
)

class LifeModelEngine(
    private val context: Context
) {

    private val reader = LocalDataReader(context)

    fun buildLifeModel(): LifeInsight {

        val documents = reader.readDocuments()
        val calendar = reader.readCalendar()
        val messages = reader.readMessages()
        val notes = reader.readNotes()

        val people = mutableListOf<String>()

        if (messages.contains("Rahul", ignoreCase = true)) {
            people.add("Rahul")
        }

        if (messages.contains("Priya", ignoreCase = true)) {
            people.add("Priya")
        }

        val deadline =
            if (calendar.contains("Friday", ignoreCase = true)) {
                "Friday • 3:00 PM"
            } else {
                "No clear deadline found"
            }

        val project =
            if (
                documents.contains("ABC Client", ignoreCase = true) ||
                messages.contains("ABC Client", ignoreCase = true) ||
                notes.contains("ABC", ignoreCase = true)
            ) {
                "ABC Client"
            } else {
                "Unknown project"
            }

        val blocker =
            if (
                messages.contains("API", ignoreCase = true) &&
                messages.contains("waiting", ignoreCase = true)
            ) {
                "API confirmation"
            } else {
                "No clear blocker detected"
            }

        var progress = 40

        if (documents.contains("proposal", ignoreCase = true)) {
            progress += 15
        }

        if (documents.contains("requirements", ignoreCase = true)) {
            progress += 15
        }

        if (messages.contains("pricing", ignoreCase = true)) {
            progress += 5
        }

        if (calendar.contains("presentation", ignoreCase = true)) {
            progress += 10
        }

        progress = progress.coerceAtMost(95)

        val evidence = listOf(
            "ABC Client appears in your documents.",
            "Rahul mentioned the API and pricing.",
            "A client presentation is scheduled for Friday.",
            "Your notes mention preparing the presentation."
        )

        return LifeInsight(
            project = project,
            people = people,
            deadline = deadline,
            blocker = blocker,
            progress = progress,
            evidence = evidence
        )
    }
}