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

## Arhitectura (module Maven)

Proiectul e împărțit în module; fiecare are o singură responsabilitate și știe doar de modulele „sub” el.

```
exposition-web ──► app-jar ──► domain ◄── infrastructure
   (HTTP)        (servicii)   (reguli)     (baza de date)
                     │
                     └──► domain-event            data-migration (Flyway)      pca-batch (joburi)
```

| Modul | Rol |
| :--- | :--- |
| `domain` | Entități și reguli de business, în Java pur (fără Spring, fără JPA). Agregate: `Car`, `Booking`, `User`, `RefreshToken`. Conține și „porturile” (`CarRepository` etc.). |
| `app-jar` | Serviciile (cazurile de utilizare): încarcă agregatele, lasă domeniul să decidă, salvează, anunță evenimente. |
| `infrastructure` | Mapările XML (`META-INF/orm/*.orm.xml`) și adaptoarele care implementează porturile cu Spring Data. |
| `data-migration` | Scripturile Flyway (`db/migration/V*__*.sql`). Hibernate doar validează schema. |
| `domain-event` | Evenimentele (`BookingCreatedEvent` etc.) și `DomainEventPublisher`. Acum circulă în aplicație; aici s-ar adăuga Kafka. |
| `pca-batch` | Joburi programate (`OverdueBookingsJob`, zilnic la 08:00; se oprește cu `app.batch.enabled=false`). |
| `exposition-web` | Controllere, DTO-uri, securitate și clasa care pornește aplicația. Din acest modul rezultă jar-ul final. |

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
./mvnw install -DskipTests            # o singură dată (și după ce schimbi alte module)
SECRET_KEY=$(grep SECRET_KEY .env | cut -d= -f2-) ./mvnw -pl exposition-web spring-boot:run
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

Schema bazei de date e creată de Flyway la pornire. O bază existentă (creată înainte de Flyway) e preluată automat ca punct de plecare.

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
