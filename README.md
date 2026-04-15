Prerequisites
JDK 17 or higher

Maven 3.6+

MySQL or PostgreSQL Database

Installation
Clone the repository:

Bash
git clone [https://github.com/Sheoran46/OnlineSeatBookingSystem.git](https://github.com/Sheoran46/OnlineSeatBookingSystem.git)
cd OnlineSeatBookingSystem
Configure the Database and Payment Gateway:
Update your src/main/resources/application.yml or application.properties:

YAML
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/booking_db
    username: root
    password: yourpassword
  jpa:
    hibernate:
      ddl-auto: update

payment:
  gateway:
    key: your_api_key_here
    secret: your_api_secret_here

jwt:
  secret: your_jwt_secret_key_here
  expiration: 86400000
Build and Run the application:

Bash
mvn clean install
mvn spring-boot:run
🔗 Core API Endpoints
Authentication
POST /api/auth/register - Register a new user

POST /api/auth/login - Authenticate and receive JWT

Booking
GET /api/seats - Retrieve available seats

POST /api/bookings - Create a new seat booking (Requires Bearer Token)

GET /api/bookings/{userId} - View user booking history

Payment
POST /api/payments/checkout - Initiate payment for a booking

POST /api/payments/verify - Verify payment webhook/callback

🛡️ Exception Handling
This project implements a robust global exception handler to ensure clients receive meaningful HTTP status codes and error messages, 
instead of raw stack traces. Expected errors like SeatAlreadyBookedException or PaymentFailedException are seamlessly intercepted and formatted.

🤝 Contributing
Contributions, issues, and feature requests are welcome!
Feel free to check the issues page.

