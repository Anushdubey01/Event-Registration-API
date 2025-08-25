# Event Registration API (Spring Boot + PostgreSQL)


## Build & Run
- Build: `mvn clean package`
- Run: `mvn spring-boot:run`

## Event CRUD (no auth)
- List: `GET /api/events`
- Get: `GET /api/events/{id}`
- Create: `POST /api/events` body:
  ```json
  { "name":"Conf", "dateTime":"2025-12-25T10:00:00", "location":"Chennai" }
  ```
- Update: `PUT /api/events/{id}` (same body as create)
- Delete: `DELETE /api/events/{id}`

## Registrations (no auth)
- Register: `POST /api/registrations/{eventId}?userId={userId}`
- Unregister: `DELETE /api/registrations/{registrationId}`

## Tests
- Run: `mvn test`

## Main Files
- Application entrypoint: `src/main/java/com/example/demo/DemoApplication.java`
- Configuration: `src/main/resources/application.properties` (PostgreSQL), `src/test/resources/application.properties` (H2 for tests)
- Entities:
  - `src/main/java/com/example/demo/user/User.java`
  - `src/main/java/com/example/demo/event/Event.java`
  - `src/main/java/com/example/demo/registration/Registration.java`
- Repositories:
  - `src/main/java/com/example/demo/user/UserRepository.java`
  - `src/main/java/com/example/demo/event/EventRepository.java`
  - `src/main/java/com/example/demo/registration/RegistrationRepository.java`
- Service (user registration): `src/main/java/com/example/demo/user/UserService.java`
- Controllers (CRUD APIs):
  - Events: `src/main/java/com/example/demo/event/EventController.java`
  - Registrations: `src/main/java/com/example/demo/registration/RegistrationController.java`
- Test example: `src/test/java/com/example/demo/EventControllerTest.java`
