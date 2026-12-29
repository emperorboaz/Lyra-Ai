package com.emperorboaz.lyraai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class OfflineCommandRouterTest {
    @Test
    fun helpReturnsInstructions() {
        val reply = OfflineCommandRouter.route("help")
        assertNotNull(reply.text)
        assert(reply.text.contains("time"))
    }

    @Test
    fun settingsReturnsAction() {
        val reply = OfflineCommandRouter.route("open settings")
        assertEquals(OfflineCommandRouter.Action.OPEN_SETTINGS, reply.action)
    }

    @Test
    fun blankInputGetsPrompt() {
        val reply = OfflineCommandRouter.route("")
        assertEquals("I didn't hear anything. Please try again.", reply.text)
    }
}
