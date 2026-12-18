package com.wmods.wppenhacer.xposed.core.components

import java.lang.reflect.Modifier

/** Handles both direct playback statuses and older wrapper objects. */
internal object StatusPlaybackResolver {
    fun unwrap(obj: Any?, messageType: Class<*>, statusType: Class<*>): Any? {
        if (obj == null) return null
        if (messageType.isInstance(obj) || statusType.isInstance(obj)) return obj
        var type: Class<*>? = obj.javaClass
        while (type != null && type != Any::class.java) {
            for (field in type.declaredFields) {
                if (Modifier.isStatic(field.modifiers)) continue
                if (!messageType.isAssignableFrom(field.type) &&
                    !statusType.isAssignableFrom(field.type)) continue
                val value = runCatching {
                    field.isAccessible = true
                    field.get(obj)
                }.getOrNull()
                if (value != null) return value
            }
            type = type.superclass
        }
        return null
    }

    fun <T> current(items: List<*>, index: Int, adapt: (Any?) -> T?): T? =
        items.getOrNull(index)?.let(adapt)
}
