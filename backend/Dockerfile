# ==========================================
#   Build the Application
#
#   https://docs.docker.com/build/building/multi-stage/
#   https://spring.io/guides/gs/spring-boot-docker
# ==========================================
FROM eclipse-temurin:25 AS build
WORKDIR /app

# Copy Maven Wrapper files first (for caching)
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Download dependencies
RUN ./mvnw dependency:go-offline

# Copy source code and build
COPY src ./src
RUN ./mvnw clean package -DskipTests

# ==========================================
# Run the Application
# ==========================================

FROM eclipse-temurin:25

WORKDIR /app

#Copy the built JAR from build
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]