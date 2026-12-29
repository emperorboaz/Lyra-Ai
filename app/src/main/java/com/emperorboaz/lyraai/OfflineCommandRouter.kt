package com.emperorboaz.lyraai

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object OfflineCommandRouter {
    fun route(rawText: String): Reply {
        val text = rawText.trim().lowercase(Locale.US)
        if (text.isBlank()) return Reply("I didn't hear anything. Please try again.")

        return when {
            text.contains("time") -> {
                val time = LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a"))
                Reply("The time is $time.")
            }
            text.contains("date") || text.contains("day") -> {
                val date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d"))
                Reply("Today is $date.")
            }
            text.contains("setting") -> Reply(
                "I can open Android Settings.",
                action = Action.OPEN_SETTINGS
            )
            text.contains("help") || text.contains("what can") -> Reply(
                "You can ask me for the time or date, say open settings, or type a message."
            )
            text.contains("hello") || text.contains("hi") || text.contains("hey lyra") ->
                Reply("Hello. How can I help?")
            else -> Reply("I heard \"$rawText\", but I am not connected to an AI service yet.")
        }
    }

    data class Reply(val text: String, val action: Action? = null)
    enum class Action { OPEN_SETTINGS }
}
