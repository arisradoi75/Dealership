# Car Rental API 🚗

A robust RESTful API built with **Spring Boot 3** for managing a car rental company. This application handles user authentication, vehicle management, and booking logic with dynamic pricing based on car types.

## 📋 Features

* **User Authentication**: Secure Registration, Login, and Token Refresh using **JWT (JSON Web Tokens)**.
* **Role-Based Access Control**: Separate permissions for `ADMIN` (manage cars) and `USER` (book cars).
* **Car Management**:
    * Add and remove cars (Admin only).
    * View all cars.
    * Filter cars by brand (Make).
    * Sort cars by price (Ascending/Descending).
* **Booking System**:
    * Rent available cars.
    * Automatic price calculation based on rental duration.
    * **Dynamic Pricing**: 
        * Electric cars: 10% discount.
        * Fuel cars: 50% surcharge.
    * Prevents double-booking of already rented vehicles.
* **Data Persistence**: MySQL integration using Spring Data JPA.

## 🛠️ Tech Stack

* **Java**: 17
* **Framework**: Spring Boot 3.2.3
* **Database**: MySQL
* **Security**: Spring Security, JJWT (0.11.5), BCrypt
* **ORM**: Hibernate / Spring Data JPA
* **Tools**: Maven, Lombok

## ⚙️ Configuration

The application is configured via `src/main/resources/application.properties`.

### Database Setup
Ensure you have MySQL running on port `3306`. The application will automatically create the database `db_cars` if it does not exist.

**Default Credentials (as per code):**
* **Database**: `db_cars`
* **Username**: `root`
* **Password**: `Root1234`

> **Note**: For production environments, strictly avoid hardcoding credentials or JWT keys in the code. Use environment variables.

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 17 or higher.
* Maven.
* MySQL Server.

### Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/car-rental-api.git](https://github.com/your-username/car-rental-api.git)
    cd car-rental-api
    ```

2.  **Update Database Credentials:**
    Open `src/main/resources/application.properties` and update `spring.datasource.username` and `spring.datasource.password` if your local MySQL setup differs.

3.  **Build the project:**
    ```bash
    mvn clean install
    ```

4.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```
    The server will start on `http://localhost:8080`.

## 🔌 API Endpoints

### 1. Authentication (`/api/v1/auth`)

| Method | Endpoint    | Description | Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/register` | Register a new user | `{ "name": "...", "username": "...", "email": "...", "password": "..." }` |
| `POST` | `/login`    | Login and receive Access/Refresh Tokens | `{ "email": "...", "password": "..." }` |
| `POST` | `/refresh`  | Get a new Access Token | `{ "refreshToken": "..." }` |

### 2. Cars (`/api/cars`)

| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `GET` | `/all` | List all cars | Public/Auth |
| `POST` | `/add` | Add a new car | **ADMIN Only** |
| `DELETE` | `/delete/{id}` | Remove a car by ID | **ADMIN Only** |
| `GET` | `/brand/{marca}` | Filter cars by brand | Public/Auth |
| `GET` | `/priceAsc` | Get cars sorted by price (Low -> High) | Public/Auth |
| `GET` | `/priceDesc` | Get cars sorted by price (High -> Low) | Public/Auth |

**Car Object Example:**
```json
{
  "nrInmatriculare": "TM-20-ABC",
  "marca": "Tesla",
  "model": "Model 3",
  "culoare": "White",
  "anFabricatie": 2022,
  "tipCombustibil": "Electric",
  "putere": 280,
  "pret": 100.0,
  "carType": "ELECTRIC"
}
