# Build stage
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# Runtime stage tuned for 512 MB RAM free containers
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S zooniq && adduser -S zooniq -G zooniq
COPY --from=build /app/target/*.jar app.jar
RUN mkdir -p /app/uploads && chown -R zooniq:zooniq /app
USER zooniq

ENV JAVA_OPTS="-Xmx300m -Xss256k -XX:+UseContainerSupport"
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
