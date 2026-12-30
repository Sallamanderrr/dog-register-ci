# Dog Register

A console application in Java for registering dogs and their owners. It started as an individual assignment in my first programming course, and I use it to practise CI/CD and container security.

## Pipeline

Every pull request and every push to `main` runs a GitHub Actions workflow that:

1. builds the program with Maven and runs the JUnit tests
2. packages it in a Docker image that runs as a non-root user
3. scans the image with Trivy and fails on serious vulnerabilities that have a fix

The scan also runs every Monday, because new vulnerabilities are found even when the code has not changed. All actions are pinned to a full commit SHA.

## Run it

```
mvn verify
docker build -t dog-register .
docker run -it --rm dog-register
```
