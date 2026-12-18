package com.wmods.wppenhacer.xposed.utils

import java.lang.reflect.Method
import java.lang.reflect.Modifier

internal object StatusRevokeContract {
    /** Incoming revoke has the revoke-envelope key first and original status key second. */
    fun modernMethod(manager: Class<*>, key: Class<*>): Method =
        manager.declaredMethods.single { method ->
            val p = method.parameterTypes
            Modifier.isStatic(method.modifiers) && method.returnType.isEnum && p.size == 7 &&
                !p[0].isPrimitive && p[1] == key && p[2] == key && p[3] == manager &&
                p[4] == String::class.java && p[5] == Boolean::class.javaPrimitiveType &&
                p[6] == Boolean::class.javaPrimitiveType
        }.apply { isAccessible = true }

    fun targetKey(method: Method, args: Array<out Any?>, key: Class<*>): Any? {
        val index = method.parameterTypes.indexOfLast { key.isAssignableFrom(it) }
        return args.getOrNull(index)?.takeIf(key::isInstance)
    }

    fun shouldBlock(mode: String?, fromMe: Boolean): Boolean =
        !fromMe && (mode == "1" || mode == "2")
}
