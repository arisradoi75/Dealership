# Car Rental - Frontend

Interfata web pentru API-ul de inchirieri auto din folderul principal al repo-ului. Construita cu **React 19**, **TypeScript** si **Vite**, cu CSS simplu (tema inchisa), fara biblioteci de UI.

## Functionalitati

* **Autentificare**: register, login, logout; sesiunea ramane salvata in `localStorage`.
* **Masini**: lista, cautare dupa brand, sortare dupa pret (crescator/descrescator).
* **Inchirieri**: formular cu data de inceput si de sfarsit pe fiecare masina; pagina **My bookings** cu returnarea masinii.
* **Admin** (rol `ADMIN`): adaugare si stergere de masini. Rolul se citeste din token-ul JWT, iar securitatea reala o face backend-ul.

## Cerinte

* Node.js 20 sau mai nou, cu `npm`
* Backend-ul pornit pe `http://localhost:8080` (vezi README-ul principal)

## Rulare

```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

Aplicatia ruleaza pe `http://localhost:5173`. CORS-ul din backend accepta originile `http://localhost:5173` si `http://localhost:5174`.

## Variabile de mediu

| Variabila | Rol | Valoare implicita |
| :--- | :--- | :--- |
| `VITE_API_URL` | adresa backend-ului | `http://localhost:8080` |

Fisierul `.env` nu intra in Git; modelul este `.env.example`.

## Comenzi

| Comanda | Ce face |
| :--- | :--- |
| `npm run dev` | server de dezvoltare cu reincarcare automata |
| `npm run build` | verificare TypeScript si build de productie |
| `npm run lint` | verificare ESLint |
| `npm run preview` | porneste local build-ul de productie |

## Structura

```
src/
├── api/         apeluri catre backend (client.ts, authApi.ts, carApi.ts, bookingApi.ts)
├── types/       tipurile TypeScript, oglinda DTO-urilor din backend
├── context/     AuthContext, AuthProvider, useAuth (utilizatorul logat)
├── utils/       jwt.ts (citeste rolul din token)
├── components/  CarCard, RentForm
├── pages/       LoginPage, RegisterPage, CarPage, AdminPage, BookingsPage
└── css/         stilurile, pe subiect (variabile, butoane, formulare, carduri)
```

## Conturi pentru test

Adminul creat automat de backend la pornire: `admin@admin.com` / `1234`. Un user normal se creeaza din pagina Register.
