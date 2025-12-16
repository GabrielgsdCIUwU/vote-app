# AppVotes - Voting System

**AppVotes** is a web-based voting application built with Java and Spring Boot. It allows users to register, authenticate, and cast a secure vote for predefined options. The system ensures data integrity by allowing only one vote per registered user and provides real-time visualization of results.

## Features

*   **User Authentication:** Secure registration and login system using Spring Security.
*   **Voting Mechanism:** Users can view options and cast a vote.
*   **Vote Integrity:** Enforces a "one user, one vote" policy.
*   **Results Visualization:** View voting statistics and percentages.
*   **Responsive UI:** Frontend built with Thymeleaf and styled with Tailwind CSS (via CDN).
*   **Data Initialization:** Pre-loaded with sample voting options and users for testing.

## Tech Stack

*   **Backend:** Java 17, Spring Boot (Web, Security, Data JPA).
*   **Frontend:** HTML5, JavaScript, Thymeleaf, Tailwind CSS.
*   **Database:** H2 (In-memory database for development/testing).
*   **Build Tool:** Maven.

## Prerequisites

Before you begin, ensure you have the following installed on your machine:
*   [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/downloads/) or higher.
*   [Git](https://git-scm.com/).

## Installation & Running

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/GabrielgsdCIUwU/vote-app
    cd appvotes
    ```

2.  **Run the application:**
    You don't need to install Maven manually; the project includes a Maven Wrapper.

    *   **On Windows:**
        ```cmd
        mvnw.cmd spring-boot:run
        ```
    *   **On Linux/macOS:**
        ```bash
        ./mvnw spring-boot:run
        ```

3.  **Access the application:**
    Open your browser and navigate to:
    ```
    http://localhost:8080
    ```

## Default Credentials (for Testing)

The application initializes with dummy data (defined in `DataInit.java`). You can use these accounts to test the login immediately:

| Email | Password | Role |
| :--- | :--- | :--- |
| `test@test.com` | `123456` | User |
| `usuario@ejemplo.com` | `password` | User |

*Or feel free to register a new account via the "Register" page.*

## Database Console

The project uses an in-memory H2 database. You can access the database console directly to inspect tables (`users`, `vote`, `option_vote`):

*   **URL:** `http://localhost:8080/h2-console`
*   **Driver Class:** `org.h2.Driver`
*   **JDBC URL:** `jdbc:h2:mem:votesdb`
*   **User Name:** `sa`
*   **Password:** `sa`

## Project Structure

```text
src/main/java/edu/estatuas/appvotes
├── config/           # Security and Data initialization
├── controller/       # REST and View controllers
├── dto/              # Data Transfer Objects (Requests/Responses)
├── model/            # JPA Entities (User, Vote, OptionVote)
├── repository/       # Database access interfaces
└── service/          # Business logic
```

## API Endpoints

While the application serves HTML views, it also exposes REST endpoints used by the frontend JavaScript:

### Authentication
*   `POST /api/auth/register` - Register a new user.
*   `POST /api/auth/login` - Authenticate user (handled by Spring Security).
*   `GET /api/auth/current` - Check current session status.

### Voting
*   `GET /api/votacion` - Get all voting options and current counts.
*   `POST /api/votacion/{id}/votar` - Cast a vote for a specific option ID.
*   `POST /api/votacion` - Create a new voting option (Admin/Internal).



## Business Rules

1.  **Registration Required:** You cannot view the voting dashboard without logging in.
2.  **Single Vote:** Once a user casts a vote, the `has_voted` flag in the database is set to true. Subsequent attempts to vote will return an error.
3.  **Visual Feedback:** The UI updates dynamically to show the new vote count and notifies the user of success or failure.

## Contributing

1.  Fork the project.
2.  Create your feature branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.
