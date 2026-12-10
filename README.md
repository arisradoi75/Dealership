# Car Rental API

API REST în **Spring Boot 3** pentru o firmă de închirieri auto, cu frontend în **React**.

## Funcționalități

* Înregistrare, login și refresh cu **JWT**.
* Roluri: `ADMIN` (adaugă și șterge mașini) și `USER` (închiriază).
* Listare mașini, filtrare după marcă, sortare după preț.
* Închiriere, returnare și istoricul rezervărilor proprii.
* Preț: zile × preț pe zi, cu 10% reducere la electrice și 50% adaos la cele pe combustibil.

## Tehnologii

Java 21, Spring Boot 3.2.3, Spring Security, JJWT 0.11.5, PostgreSQL 17, Angular.

## Porturi

| Serviciu | Port |
| :--- | :--- |
| API | 8080 |
| PostgreSQL | 5434 |
| Frontend (Angular) | 4200 |

## Rulare

Fișierul `.env` trebuie să conțină `SECRET_KEY` (vezi `.env.example`).

**Totul în containere (baza de date + API):**

```bash
podman compose up -d --build      # sau: docker compose up -d --build
```

**Pentru dezvoltare (API din IDE):**

```bash
podman compose up -d db
SECRET_KEY=$(grep SECRET_KEY .env | cut -d= -f2-) ./mvnw spring-boot:run
```

**Frontend:**

```bash
cd frontend
npm install
npm run dev
```

**Teste** (folosesc H2 în memorie, nu au nevoie de container):

```bash
./mvnw test
```

Profilul `dev` creează contul de administrator `admin@admin.com` / `admin123`
(se schimbă cu `ADMIN_EMAIL` și `ADMIN_PASSWORD`). Nu folosi profilul `dev` în producție.

## Endpoint-uri

Toate, în afară de `/api/v1/auth/**`, cer header-ul `Authorization: Bearer <token>`.
Erorile au forma `{ "status": 409, "detail": "..." }`.

| Metodă | Endpoint | Descriere | Acces |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | `{ name, username, email, password }` | public |
| `POST` | `/api/v1/auth/login` | `{ email, password }` | public |
| `POST` | `/api/v1/auth/refresh` | `{ refreshToken }` | public |
| `GET` | `/api/cars/all` | toate mașinile | autentificat |
| `GET` | `/api/cars/brand/{marca}` | filtrare după marcă | autentificat |
| `GET` | `/api/cars/priceAsc`, `/priceDesc` | sortare după preț | autentificat |
| `POST` | `/api/cars/add` | adaugă o mașină | ADMIN |
| `DELETE` | `/api/cars/delete/{id}` | șterge o mașină fără rezervări | ADMIN |
| `POST` | `/api/bookings/rent` | `{ carId, startDate, endDate }` | autentificat |
| `GET` | `/api/bookings/my` | rezervările mele | autentificat |
| `POST` | `/api/bookings/{id}/return` | returnează mașina | proprietarul rezervării |

Exemplu de mașină:

```json
{
  "licensePlate": "TM-20-ABC",
  "brand": "Tesla",
  "model": "Model 3",
  "color": "White",
  "manufactureYear": 2022,
  "fuelType": "Electric",
  "horsepower": 280,
  "dailyPrice": 100.0,
  "carType": "ELECTRIC"
}
```
