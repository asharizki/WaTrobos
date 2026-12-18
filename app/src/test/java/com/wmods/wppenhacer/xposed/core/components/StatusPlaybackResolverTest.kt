package com.wmods.wppenhacer.xposed.core.components

import org.junit.Assert.*
import org.junit.Test

class StatusPlaybackResolverTest {
    private open class Status
    private class Media : Status()
    private class Message
    private class Wrapped(val status: Status)
    private open class Parent(val message: Message)
    private class Inherited(message: Message) : Parent(message)
    private fun unwrap(value: Any?) = StatusPlaybackResolver.unwrap(value, Message::class.java, Status::class.java)

    @Test fun acceptsDirectStatusesAndMessages() {
        val media = Media(); val message = Message()
        assertSame(media, unwrap(media)); assertSame(message, unwrap(message))
    }
    @Test fun retainsLegacyWrapperSupportIncludingInheritedFields() {
        val media = Media(); val message = Message()
        assertSame(media, unwrap(Wrapped(media)))
        assertSame(message, unwrap(Inherited(message)))
    }
    @Test fun ignoresNullAndUnknownObjects() {
        assertNull(unwrap(null)); assertNull(unwrap(Any()))
    }
    @Test fun selectsOriginalIndexWithoutFilteringEarlierUnknownEntries() {
        val media = Media()
        assertSame(media, StatusPlaybackResolver.current(listOf(Any(), media), 1, ::unwrap))
        assertNull(StatusPlaybackResolver.current(listOf(Any(), media), 0, ::unwrap))
    }
    @Test fun emptyAndStaleIndicesDoNotThrowOrSelectAnotherStatus() {
        assertNull(StatusPlaybackResolver.current(emptyList<Any>(), 0, ::unwrap))
        assertNull(StatusPlaybackResolver.current(listOf(Media()), -1, ::unwrap))
        assertNull(StatusPlaybackResolver.current(listOf(Media()), 1, ::unwrap))
    }
}
