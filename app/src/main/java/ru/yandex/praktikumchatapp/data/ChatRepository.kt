package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.retryWhen

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {
    private val delayMinMs = 100L
    private val delayMaxMs = 8000L
    private val delayMultiplier = 2

    private var retryDelayMs = delayMinMs

    fun getReplyMessage(): Flow<String> {
        return api.getReply()
            .onEach { retryDelayMs = delayMinMs }
            .retryWhen { cause, _ ->
                if (cause is Exception) {
                    delay(retryDelayMs)
                    retryDelayMs *= delayMultiplier
                    retryDelayMs = retryDelayMs.coerceAtMost(delayMaxMs)
                    true
                } else {
                    false
                }
            }
    }
}