console.log("====== WORKER IS LOADED ======")

onmessage = (event) => {
    postMessage(["WORKER RESPONSE"]);
}