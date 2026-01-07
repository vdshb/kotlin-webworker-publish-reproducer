## Steps to reproduce

### Check WorkerApi works correctly and publish it to mavenLocal:

1) Run:
```bash
cd kotlin-js-webworker-library
./gradlew clean check publishToMavenLocal
cd ..
```


### Check WorkerApi is not working as a dependency:

> **_NOTE:_** Do it after publishing from previous step is finished

1) Run:
```bash
cd kotlin-js-webworker-consumer
./gradlew clean jsBrowserTest
cd ..
```

In test output check that "WORKER RESPONSE" and "====== WORKER IS LOADED ======" are not in the output.

Test is failed

2) Run:
```bash
cd kotlin-js-webworker-consumer
./gradlew clean jsBrowserDevelopmentRun
cd ..
``` 

a) 'test-worker.js' is not found exception (404)
b) In browser console check that "WORKER RESPONSE" and "====== WORKER IS LOADED ======" messages are NOT in console output.
