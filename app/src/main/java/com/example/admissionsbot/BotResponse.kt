package com.example.admissionsbot

object BotResponse {
    fun basicResponses(message: String): String {
        val msg = message.lowercase()

        return when {
            msg.contains("hello") -> "Hello, SHUBHAM! How can I help with admissions today?"
            msg.contains("deadline") -> "Deadlines are important! Which university are you asking about?"
            msg.contains("fees") -> "I can help you track tuition and application fees."
            msg.contains("thanks") -> "You're welcome 🙂"
            else -> "I'm not sure about that yet, but I'm learning!"
        }
    }
}


