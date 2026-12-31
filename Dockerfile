# Only the Java runtime, not the full JDK: a smaller image has fewer things that can be vulnerable.
FROM eclipse-temurin:21-jre-alpine

# The base image can be older than the latest security fixes, so install them during the build.
RUN apk upgrade --no-cache

# Run as an ordinary user instead of root, to limit the damage if the program is compromised.
RUN adduser -D -H app
USER app

WORKDIR /app
COPY target/dog-register.jar dog-register.jar
ENTRYPOINT ["java", "-jar", "dog-register.jar"]
