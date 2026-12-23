# Calculator CI

A simple Java calculator with JUnit 5 unit tests, built with Maven and tested automatically by a Jenkins pipeline.

## Run the tests locally

```
mvn test
```

## Jenkins pipeline stages

1. **Checkout**: clones the repository
2. **Build**: `mvn clean compile`
3. **Test**: `mvn test`, then publishes the JUnit results in Jenkins
