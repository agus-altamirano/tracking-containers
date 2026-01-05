# Nauta Challenge
Implementation of a containers' tracking service 

## Stack
- Kotlin 1.9+
- Spring Boot 3.x
- Spring Security (JWT)
- Resilience4j
- JPA / Hibernate
- H2 (tests) / PostgreSQL (prod)
- JUnit 5 + MockMvc
- Gradle Kotlin DSL

## Project structure
```
tracking-containers/
├── README.md
├── build.gradle.kts
├── settings.gradle.kts
├── docker-compose.yml
└── src/
  ├── main/
  │ ├── kotlin/com/company/tracking/
  │ │ ├── TrackingApplication.kt
  │ │ ├── controller/
  │ │ │ └── ContainerController.kt
  │ │ ├── model/
  │ │ │ ├── ContainerEntity.kt
  │ │ │ ├── ContainerState.kt
  │ │ │ └── SourceReport.kt
  │ │ ├── repository/
  │ │ │ └── ContainerRepository.kt
  │ │ └── service/
  │ │   ├── ContainerService.kt
  │ │   └── ContainerAggregator.kt
  │ └── resources/
  └── test/
    └── kotlin/com/company/tracking/
      ├── ContainerAggregatorTest.kt
      └── ContainerEndpointTest.kt
```
## How to run the project
### Prerequisites
- Java 17

### First run
This command downloads dependencies and builds the project:

`./gradlew clean build`

### Run the application
`./gradlew bootRun`

The API will be available at:

`GET http://localhost:8080/containers/{containerId}`

## Testing
### Unit Tests
+ Aggregation logic
+ Reports conflicts solving

### Integration Tests
+ Complete endpoint
+ Circuit breaker used by a slow dependence

How to run tests:

`./gradlew test
`

