package drodobyte.core.util

import java.util.logging.Level
import java.util.logging.Level.FINE
import java.util.logging.Level.INFO
import java.util.logging.Level.SEVERE
import java.util.logging.Level.WARNING
import java.util.logging.Logger.getGlobal
import java.util.logging.Logger.getLogger

class Log(
    domain: String? = null,
    private val tag: String? = null
) {
    private val logger by lazy { domain?.let { getLogger(it) } ?: getGlobal() }

    fun s(message: String, e: Throwable? = null) = l(SEVERE, tag, message, e)
    fun w(message: String) = l(WARNING, tag, message)
    fun i(message: String) = l(INFO, tag, message)
    fun f(message: String) = l(FINE, tag, message)

    private fun l(level: Level, tag: String? = null, message: String, e: Throwable? = null) =
        logger.logp(level, null, null, "${tag?.let { "$it: " } ?: ""}$message", e)

    companion object {
        val global = Log()
    }
}
