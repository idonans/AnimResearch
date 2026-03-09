/**
 * FlexFrameAnimation
 * Copyright (c) 2026 openlongin. All rights reserved.
 * Proprietary and confidential.
 */
package io.github.openlongin.animation.research.util

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract
import kotlin.system.measureNanoTime

@OptIn(ExperimentalContracts::class)
fun measureTimeIfDebug(
    lazyDescription: () -> String? = { null }, block: () -> Unit
) {
    contract {
        callsInPlace(block, InvocationKind.EXACTLY_ONCE)
    }

    measureNanoTime { block() }
        // ns to ms
        .div(1_000_000.0)
        //
        .also { timeMs ->
            LogUtil.d {
                "${lazyDescription()} duration:${timeMs}ms"
            }
        }
}

fun objectTag(obj: Any): String {
    return "${obj.javaClass.simpleName}@${System.identityHashCode(obj)}"
}

fun objectTagOrNull(obj: Any?): String? {
    return if (obj == null) {
        null
    } else {
        objectTag(obj)
    }
}

fun Throwable.defaultLog(lazyMessage: () -> Any?) {
    LogUtil.e {
        "${lazyMessage()} ${LogUtil.getStackTraceString(this)}"
    }
}
