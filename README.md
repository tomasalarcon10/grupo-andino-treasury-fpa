# Tesorería Andina: corporate treasury and FP&A for a five-company holding

Tesorería Andina is the CFO's platform for Grupo Andino, a fictional Colombian holding with five subsidiaries. It consolidates budget versus actuals with variance justification, a 13-week cash forecast with minimum-cash alerts and intercompany loan proposals, supplier payments grouped in batches with dual approval and bank-account ownership checks, bank debt with covenants measured every quarter, and FX hedging of dollar imports with forwards marked to market. A simulated service returns the day's official TRM and IBR rates.

![Home](docs/screenshots/home.png)

Demo video: `docs/demo.mp4`.

## What it does

5 modules, 19 entities, 11 business rules (B1-B11) and 9 entities with calculated values:

- **Subsidiaries and budget**: Filial, Presupuesto, LineaPresupuesto, EjecucionMensual.
- **13-week cash forecast**: ProyeccionCaja, FlujoCaja, CuentaBancaria, PrestamoIntercompania.
- **Supplier payments**: Proveedor, FacturaPorPagar, LotePago, AprobacionLote.
- **Debt and covenants**: CreditoBancario, CuotaDeuda, CovenantDeuda, MedicionCovenantDeuda.
- **FX hedging**: Exposicion, Forward, ValoracionForward.

Simulated external services (deterministic, so the project runs offline):

- `tasas`: Daily rates: given a date, returns the official TRM (COP per USD) and the IBR.
- `titularidad`: Account ownership: given a tax ID and an account number, confirms the account belongs to that company.

Every record has a PDF sheet (OpenPDF), every change is written to an audit log, and every screen supports search and filters.

![List](docs/screenshots/list.png)

![Detail](docs/screenshots/detail.png)

## Architecture

```
frontend/  Angular 20, standalone components, Signals, httpResource + HttpClient, reactive forms,
           hash router with a 404 page, notice interceptor, Bootstrap 5 with custom styles
backend/   Java 21, Spring Boot 3.5, layered: Entity -> Repository -> Service (+ BusinessRules) -> DTO (ModelMapper) -> REST Controller
           JPA with H2 in development and a PostgreSQL profile, data.sql seed data in COP,
           Spanish error messages (messages_es.properties), OpenPDF reports
docs/      user stories, UML class diagram, business rules B1-B11, API reference, releases R1-R9, DAKI retrospective
postman/   API collection run by Newman in CI
```

Design decisions:

- **Money is `BigDecimal`**, never `double`, in entities, DTOs and rules.
- **Every write is `@Transactional`** and every entity has a `@Version` column (optimistic locking), so two users editing the same record get a clear 409 instead of a silent overwrite.
- **Business rules live in one place** (`BusinessRules.java`), each with a code that maps to a Spanish message, so the API, the tests and the wiki speak the same language.
- **The frontend is metadata-driven**: one list, detail and form component render every entity from `meta.ts`, so a new attribute is one line instead of a new screen.

## Quality

- JUnit: 8 tests (every endpoint, PDF and calculation; enumerated values; optimistic locking; business rules).
- Postman collection with tests, run by Newman in GitHub Actions.
- Vitest unit tests for the frontend logic and Playwright end-to-end tests on the demo build.
- GitHub Actions CI (`.github/workflows/ci.yml`) and a SonarQube configuration (`sonar-project.properties`).

## Run it

```bash
# backend (http://localhost:8080/api, H2 console at /h2-console)
cd backend && mvn spring-boot:run
# frontend (http://localhost:4200)
cd frontend && npm install && npm start
# frontend alone with the bundled seed data
cd frontend && npm run build:demo
```

## Development process and use of AI

I wrote the client brief (modules, entities, attributes, calculated values and business rules) and decided the architecture, applying what I learned in the Modern Software Engineering course (ISIS2211, Universidad de los Andes). I built the project with Claude (Anthropic) as a coding assistant: it helped me write a small generator that turns the specification into the layered Spring Boot code, the metadata-driven Angular screens, the seed data, the documentation and the tests, and helped write the business rules and this README. The rules, the tests and the screens were reviewed and run by me.
