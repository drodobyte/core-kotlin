package drodobyte.core.util

fun <T> Func<T>.or(default: T): T =
    runCatching { this() }.getOrDefault(default)

inline val <T> Func<List<T>>.orEmptyList: List<T> get() = or(emptyList())

private typealias Func<T> = () -> T
