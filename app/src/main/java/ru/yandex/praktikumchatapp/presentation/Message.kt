package ru.yandex.praktikumchatapp.presentation

sealed class Message {
    data class MyMessage(val text: String) : Message()
    data class OtherMessage(val text: String) : Message()

    val type get() = if (this is MyMessage) "my_message" else "other_message"
}