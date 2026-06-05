# Electronic Voting System

A simple Spring Boot REST API with a plain HTML/CSS/JavaScript dashboard for managing users, elections, candidates, votes, and election results.

## Technologies

- Java 17
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- HTML
- CSS
- JavaScript


## Main Features

- Health check endpoint
- User management
- Election management
- Candidate management
- Voting system
- Prevent duplicate voting in the same election
- Results calculation
- Winner detection
- Simple static frontend dashboard

## How to Run

From the project root, run:

```bash
mvnw.cmd spring-boot:run
```

Then open:

```text
http://localhost:8080/
```

## H2 Console

Open:

```text
http://localhost:8080/h2-console
```

## Main API Endpoints

### Health

```text
GET /api/health
```

### Users

```text
POST   /api/users
GET    /api/users
GET    /api/users/{id}
DELETE /api/users/{id}
```

### Elections

```text
POST   /api/elections
GET    /api/elections
GET    /api/elections/{id}
PUT    /api/elections/{id}
DELETE /api/elections/{id}
```

### Candidates

```text
POST   /api/candidates
GET    /api/candidates
GET    /api/candidates/{id}
GET    /api/candidates/election/{electionId}
DELETE /api/candidates/{id}
```

### Votes

```text
POST /api/votes
GET  /api/votes
GET  /api/votes/election/{electionId}
```

### Results

```text
GET /api/results/election/{electionId}
GET /api/results/election/{electionId}/winner
```

## Example Workflow

1. Create a voter using `POST /api/users`.
2. Create an election using `POST /api/elections`.
3. Create candidates for the election using `POST /api/candidates`.
4. Submit a vote using `POST /api/votes`.
5. View election results using `GET /api/results/election/{electionId}`.
6. View the winner using `GET /api/results/election/{electionId}/winner`.

## Notes

- This is an academic/simple project.
- No authentication or Spring Security is included.
- Passwords are not encrypted because this is a simple educational version.
