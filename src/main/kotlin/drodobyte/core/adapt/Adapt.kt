package drodobyte.core.adapt

import drodobyte.core.case.Case
import drodobyte.core.util.Log
import io.reactivex.Observer
import io.reactivex.disposables.Disposable

/**
 * Helper Adapter for Domain ([drodobyte.core.case.Case]) <-> Details layers
 */
abstract class Adapt {

    protected abstract val case: Case
    private lateinit var disposable: Disposable

    open fun start() {
        case.src.subscribe(object : Observer<Any> {
            override fun onSubscribe(d: Disposable) {
                disposable = d
            }

            override fun onError(e: Throwable) = log.s("[$clazz]", e)

            override fun onComplete() = log.f("complete: [$clazz]")

            override fun onNext(t: Any) = log.f("next=$t: [$clazz]")
        })
    }

    open fun dispose() = disposable.dispose()

    private val clazz = runCatching { case.javaClass.simpleName }.getOrDefault(javaClass.simpleName)

    private companion object {
        val log = Log("drodobyte.core.adapt", "Adapt")
    }
}
