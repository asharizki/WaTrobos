package com.wmods.wppenhacer.xposed.utils

import org.junit.Assert.*
import org.junit.Test

class StatusRevokeContractTest {
    private class Key
    private enum class Result { STORED, DIDNT_STORE }
    private class Manager {
        @Suppress("UNUSED_PARAMETER") fun outgoing(key: Key, flag: Boolean) = Unit
        companion object {
            @JvmStatic @Suppress("UNUSED_PARAMETER")
            fun incoming(poster: Any?, envelope: Key?, original: Key, manager: Manager,
                         id: String, remote: Boolean, notify: Boolean): Result = Result.STORED
        }
    }
    @Test fun selectsIncomingInsteadOfFirstKeyOutgoingHelper() {
        assertEquals("incoming", StatusRevokeContract.modernMethod(Manager::class.java, Key::class.java).name)
    }
    @Test fun extractsOriginalRatherThanEnvelopeKey() {
        val method = StatusRevokeContract.modernMethod(Manager::class.java, Key::class.java)
        val envelope = Key(); val original = Key()
        assertSame(original, StatusRevokeContract.targetKey(method,
            arrayOf(null, envelope, original, Manager(), "test", false, true), Key::class.java))
    }
    @Test fun rejectsMissingOrWrongArgumentWithoutCastingOtherTypes() {
        val method = StatusRevokeContract.modernMethod(Manager::class.java, Key::class.java)
        assertNull(StatusRevokeContract.targetKey(method, emptyArray(), Key::class.java))
        assertNull(StatusRevokeContract.targetKey(method, arrayOf(null, Key(), true), Key::class.java))
    }
    @Test fun ownStatusesAndDisabledOrInvalidModesAreNotBlocked() {
        for (mode in listOf(null, "0", "", "3", "bad")) assertFalse(StatusRevokeContract.shouldBlock(mode, false))
        for (mode in listOf("1", "2")) {
            assertTrue(StatusRevokeContract.shouldBlock(mode, false))
            assertFalse(StatusRevokeContract.shouldBlock(mode, true))
        }
    }
}
