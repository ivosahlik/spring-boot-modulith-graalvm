# Spring Modulith Course

This project demonstrates a Spring Boot application using the Spring Modulith approach with PostgreSQL database.

## Running with Docker Compose

To run the entire application stack (PostgreSQL database + Spring Boot application) using Docker Compose:

1. Build the application:
```
mvn clean package
```

2. Build the Docker image:
```
docker build -t modulith:1.0 .
```

3. Start all services using Docker Compose:
```
docker-compose up -d
```

The application will be available at http://localhost:8081 and will automatically connect to the PostgreSQL database.

## Running Locally on Mac with Docker Database

To run the application on your local machine but connect to PostgreSQL running in Docker:

1. Start only the PostgreSQL database with Docker Compose:
```
docker-compose up -d postgres
```

2. Run the Spring Boot application with the 'local' profile:
```
mvn spring-boot:run -Dspring.profiles.active=local
```

This configuration uses the application-local.yml settings, which connects to the PostgreSQL container via localhost:5432.

## GraalVM Native Image

To build a native image with GraalVM:
```
mvn clean -Pnative native:compile -DskipTests
```

### Maven plugin

```
            <plugin>
                <groupId>org.graalvm.buildtools</groupId>
                <artifactId>native-maven-plugin</artifactId>
            </plugin>
```

create java class

```
@Configuration
public class ModulithRegister implements RuntimeHintsRegistrar {

    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        hints.reflection().registerType(UUID[].class);
    }
}

```

## API Example

### Request

POST http://localhost:8081/order
Content-Type: application/json

```json
{
  "customerEmail": "ivosahlik@seznam.cz",
  "customerName": "ivosahlik",
  "inventoryRequestDtoList": [
    {
      "inventoryName": "inventoryName",
      "qty": 0
    }
  ]
}
```

### Response

```json
{
  "message": "Order Currently processed",
  "statusCode": 102
}
```

## Graal VM
https://www.graalvm.org/latest/reference-manual/native-image/guides/build-spring-boot-app-into-native-executable/
