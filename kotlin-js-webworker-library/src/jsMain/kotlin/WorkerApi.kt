import org.w3c.dom.MessageEvent
import org.w3c.dom.Worker
import kotlin.coroutines.Continuation
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class WorkerApi {
    val worker = Worker("test-worker.js")
    var continuation: Continuation<String>? = null
    init {
        worker.onmessage = { event: MessageEvent ->
            console.log("---: onmessage.00")
            continuation?.resume(
                (event.data as Array<dynamic>)[0].toString()
            )
        }
    }
    suspend fun runWorkerTask(): String =
        suspendCoroutine<String> { c ->
            continuation = c
            worker.postMessage(arrayOf(1))
        }
}