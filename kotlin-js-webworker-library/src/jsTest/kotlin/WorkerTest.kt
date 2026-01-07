import io.kotest.matchers.shouldBe
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class WorkerTest {

    @Test
    fun should_run_worker_and_print_result() = runTest {
        console.log("---: T.00")
        val workerApi = WorkerApi()
        console.log("---: T.01")
        val result = workerApi.runWorkerTask()
        console.log("---: T.02 $result")
        result shouldBe "WORKER RESPONSE"
    }

}