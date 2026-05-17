FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY . .

RUN chmod +x gradlew

RUN ./gradlew build -x test

EXPOSE 8081

ENTRYPOINT ["java","-jar","build/libs/product-service-0.0.1-SNAPSHOT.jar"]