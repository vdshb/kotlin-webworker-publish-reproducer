import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

val scope = CoroutineScope(Dispatchers.Default)

fun main() {
    scope.launch {
        console.log("---: T.00")
        val workerApi = WorkerApi()
        console.log("---: T.01")
        val result = workerApi.runWorkerTask()
        console.log("---: T.02 $result")
    }
}