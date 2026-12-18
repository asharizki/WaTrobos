package com.wmods.wppenhacer.xposed.core.components

import java.io.File

class StatusItemWpp private constructor(
    val fStatus: FStatusWpp?,
    private val directFMessage: FMessageWpp?
) {
    val fMessage: FMessageWpp?
        get() = directFMessage ?: fStatus?.fMessage

    val isFromMe: Boolean
        get() = directFMessage?.key?.isFromMe ?: fStatus?.fStatusKey?.isFromMe ?: false

    val messageID: String
        get() = directFMessage?.key?.messageID ?: fStatus?.fStatusKey?.messageID ?: ""

    val senderJid: FMessageWpp.UserJid?
        get() = directFMessage?.userJid ?: fStatus?.fStatusKey?.senderJid

    val isMediaFile: Boolean
        get() = directFMessage?.isMediaFile ?: fStatus?.isMediaFile ?: false

    fun getMediaFile(): File? {
        val message = fMessage
        return StatusMediaFile.resolve(
            preferred = listOfNotNull(
                runCatching { fStatus?.getMediaFile() }.getOrNull(),
                runCatching { message?.mediaFile }.getOrNull()
            ),
            roots = listOfNotNull(fStatus?.fstatus, message?.getObject())
        )
    }

    companion object {
        @JvmStatic
        fun from(obj: Any?): StatusItemWpp? {
            val value = StatusPlaybackResolver.unwrap(obj, FMessageWpp.TYPE, FStatusWpp.TYPE)
                ?: return null
            return if (FMessageWpp.TYPE.isInstance(value)) {
                StatusItemWpp(null, FMessageWpp(value))
            } else {
                StatusItemWpp(FStatusWpp(value), null)
            }
        }
    }
}