# API Test Automation Framework

![API Tests](https://github.com/hima4-968/api-test-automation-framework/actions/workflows/tests.yml/badge.svg)

A layered API test automation framework in **Java + RestAssured + TestNG**, covering **five public APIs**: REST and SOAP, three different auth styles, JSON, XML and multipart. It also includes a full **end-to-end e-commerce journey**. The suite runs on every push in **GitHub Actions**, with **Allure** reports. It also ships **TestForge**, a GitHub Copilot agent that writes new tests following the framework's rules.

> This project shows how I approach test automation: clear architecture, deliberate test design, data that never collides, secrets kept out of the repo, and real defects found and documented along the way.

---

## Highlights

- **5 APIs, 1 framework**: Restful Booker, GoRest, Swagger Petstore, a SOAP calculator and the Toolshop e-commerce API
- **3 auth styles**: cookie token, Bearer token and API-key header
- **REST + SOAP**: JSON, XML content negotiation, multipart file upload and template-based SOAP envelopes
- **End-to-end journey**: register → login → find a product → cart → checkout → invoice, with every id chained from the previous call
- **Test design**: positive, negative, data-driven (`@DataProvider`), JSON-schema contract checks and boundary cases
- **CI**: GitHub Actions with the Maven Wrapper, Temurin JDK 25, secrets management, HTTP timeouts and a job timeout
- **Reporting**: Allure dashboard with every request and response attached, locally and in CI
- **TestForge** 🔨: a GitHub Copilot agent that turns an endpoint description into framework-compliant tests, then compiles, self-corrects, runs smoke and asks before pushing (see [docs/TESTFORGE.md](docs/TESTFORGE.md))
- **Real findings**: 14 defects and documentation gaps discovered while testing (see [Findings](#findings))

---

## Tech stack

| Area | Tool |
|---|---|
| Language | Java 17+ (CI runs on Temurin JDK 25) |
| HTTP / assertions | RestAssured 6, Hamcrest |
| Test runner | TestNG 7 (groups, dependencies, data providers) |
| Serialization | Jackson (POJOs, naming strategies) |
| Test data | DataFaker |
| Contract checks | JSON Schema Validator |
| Reporting | Allure (TestNG listener + RestAssured filter) |
| AI assistance | GitHub Copilot (Agent mode) with repository instructions |
| Build | Maven + Maven Wrapper |
| CI | GitHub Actions |

---

## APIs under test

| API | Style | Auth | What is covered |
|---|---|---|---|
| **Restful Booker** | REST / JSON | Cookie token | Health check, full booking CRUD with auth for update and delete |
| **GoRest** | REST / JSON | Bearer token (env var / CI secret) | User CRUD, negative auth (no token, invalid token), data-driven validation (422), JSON schema |
| **Swagger Petstore** | REST / JSON + XML | `api_key` header | Pet CRUD, XML content negotiation, multipart image upload |
| **DNE Calculator** | SOAP / XML | None | Add, subtract, multiply, divide (data-driven), SOAP fault on divide by zero |
| **Toolshop** | REST / JSON | Bearer token (login per run) | Register and login, product selection, cart, **end-to-end checkout to invoice** |

---

## Architecture

```
tests        →  what to verify (assertions only)
  ↓
clients      →  how to call an endpoint (one client per resource)
  ↓
specs · routes · config   →  shared base URL, headers, timeouts, paths, settings
models (POJOs) · data (DataFactory) · utils (TemplateLoader)
```

```
src/test/java/com/apiframework/
├── config/        ConfigManager: properties file + system-property override + env-var secrets
├── routes/        Routes: every endpoint path in one place
├── specs/         Specs: one RequestSpecification per API, global HTTP timeouts and the Allure filter
├── models/
│   ├── request/   Request POJOs (Booking, Pet, RegisterRequest, InvoiceRequest, …)
│   └── response/  Response POJOs only where the shape differs from the request
├── data/          DataFactory: unique, realistic test data on every call
├── clients/       BookingClient, UserClient, PetClient, CalculatorClient, CartClient, …
├── utils/         TemplateLoader: loads XML/JSON templates from the classpath
└── tests/         booker · gorest · petstore · soap · toolshop

src/test/resources/
├── config.properties   Non-secret settings (base URLs, demo values)
├── allure.properties   Allure results location
├── suites/             smoke.xml · regression.xml
├── schemas/            JSON schemas for contract tests
├── soap/               Parameterized SOAP envelope template
└── files/              Upload fixtures

.github/
├── workflows/tests.yml           CI pipeline
├── copilot-instructions.md       Framework rulebook for GitHub Copilot (used by TestForge)
├── agents/testforge.agent.md     TestForge persona (Copilot agents dropdown)
└── prompts/testforge.prompt.md   TestForge workflow

docs/TESTFORGE.md                 TestForge user guide
```

---

## Design decisions

| Decision | Why |
|---|---|
| **Layered: tests → clients → specs** | Tests read like specifications. When an endpoint changes, one client changes, not twenty tests |
| **Happy-path methods return POJOs and check the status inside; failure-path methods return `Response`** | Happy tests stay short. Negative tests can assert on 401, 404 or 422 without the client failing first |
| **Reuse a model when the response shape matches the request** (`Pet`, `Booking`) | No duplicate classes drifting apart. A separate DTO only when the shape differs (`UserResponse`, `CreateBookingResponse`) |
| **Wrapper types + `@JsonInclude(NON_NULL)`** | Unset fields are omitted, not sent as `0` or `false` (safe for PATCH, no accidental ids) |
| **`@JsonNaming(SnakeCaseStrategy)`** | Java stays camelCase while the API contract stays snake_case |
| **Unique data per run** (timestamps, 10-digit ids, fresh customers) | Shared public environments never cause collisions or "already exists" failures |
| **Select test data by condition, not position** (`data.find { it.in_stock }`) | Tests survive catalog and stock changes after database resets |
| **One parameterized SOAP template + typed client methods** | No XML strings in Java. Tests cannot pass a misspelled operation name |
| **Secrets only in environment variables / CI secrets** | No credentials in the repo or its history |
| **Global HTTP timeouts + CI job timeout** | An unresponsive third-party API fails fast and is named, instead of hanging the pipeline |
| **Global Allure filter** | Every request and response is attached to the report, so failures can be diagnosed without rerunning |
| **Framework rules written down for AI** (`copilot-instructions.md`) | Generated tests follow the same architecture, naming and guardrails as hand-written ones, and stay reviewable |
| **Maven Wrapper committed** | The same Maven version on every machine, including CI |

---

## Test strategy

| Layer | Purpose | Run with |
|---|---|---|
| **Smoke** (`groups = "smoke"`) | Fast health gate: one critical path per API | `-Dsuite=smoke` |
| **Regression** | Everything: CRUD, negative, data-driven, schema, SOAP, end-to-end | default |
| **End-to-end** (`groups = "e2e"`) | Business-critical journey: a new customer can buy a product | part of regression |

Techniques used: positive and negative testing, boundary values (integer division, rounding), data-driven tests, JSON-schema contract validation, test-ordering with explicit dependencies, and characterization testing to identify undocumented behaviour.

---

## How to run

**Prerequisites:** JDK 17+ (`JAVA_HOME` set). Maven is **not** needed because the wrapper downloads it.

```bash
# GoRest needs a token (get one at gorest.co.in). Never commit it.
export GOREST_TOKEN=your-token          # PowerShell: $env:GOREST_TOKEN = "your-token"

./mvnw clean test                       # full regression   (Windows: .\mvnw.cmd clean test)
./mvnw clean test -Dsuite=smoke         # smoke only
./mvnw clean test -Dtest=CalculatorTests  # a single class
./mvnw allure:serve                     # open the Allure report in the browser
```

Settings can be overridden at runtime, e.g. `-Dbooker.baseUrl=https://...`.

---

## CI

`.github/workflows/tests.yml` runs on every push and pull request to `main` that changes code (docs-only changes such as `*.md` and `docs/` are skipped), and on demand:

1. Checks out the code and sets up **Temurin JDK 25** with a Maven cache
2. Runs the regression suite through the **Maven Wrapper**
3. Injects `GOREST_TOKEN` from **GitHub Secrets**
4. Uploads the Surefire/TestNG reports as an artifact, **even when tests fail**
5. Builds the **Allure report** and uploads it as an artifact

**What CI surfaced** (that local runs had hidden):
- The first run **hung** on an unresponsive API → added connection/socket timeouts and a 15-minute job timeout
- A GoRest test **passed locally but failed in CI**: a delete test could run before a schema test that needed the same user → fixed with an explicit dependency chain
- Toolshop returned **500s in CI only** while passing locally → identified as an environment issue, not a test defect

---

## TestForge: AI test-writing agent 🔨

TestForge is a **GitHub Copilot agent configuration** (VS Code and IntelliJ, Agent mode). You describe an endpoint, and it produces tests that follow this framework's rules.

**Start it:** open Copilot Chat in **Agent** mode and type `activate TestForge` (or `/TestForge`, or pick **TestForge** in the agents dropdown in VS Code).

**Workflow:**
1. **Intake**: asks for the API, method + path, body, auth, a sample response and the coverage wanted
2. **Plan**: lists every file and test, then waits for approval
3. **Build**: Routes → models → DataFactory → client → tests, reusing existing code and the per-API naming rules
4. **Compile and run** the new tests, classifying and fixing failures (max 3 attempts)
5. **Run smoke** every time, which must stay green
6. **Report and ask**: files, findings and `git status`, then pushes only after an explicit "yes"

**Guardrails:** it never weakens or deletes assertions to pass, reports API behaviour that differs from the docs as a finding, never hardcodes environment ids, never prints or commits secrets, and never pushes without approval.

**Status:** trialled on a new API (JSONPlaceholder). The trial led to a new per-API naming rule; further evaluation is ongoing.

Details: [docs/TESTFORGE.md](docs/TESTFORGE.md) · Rules: [.github/copilot-instructions.md](.github/copilot-instructions.md) · Workflow: [.github/prompts/testforge.prompt.md](.github/prompts/testforge.prompt.md) · Persona: [.github/agents/testforge.agent.md](.github/agents/testforge.agent.md)

---

## Findings

Defects and documentation gaps found while building this suite.

### Restful Booker
- Invalid login returns **200** (with an error message) instead of 401
- `DELETE /booking/{id}` returns **201 Created** instead of 200/204

### Swagger Petstore
- Creating a pet with `id: 0` assigns `Long.MAX_VALUE` and **silently overwrites** whichever pet already has it → tests send unique 10-digit ids
- The `api_key` header is documented as required for delete but is **not enforced**

### SOAP Calculator
- `Divide` uses **banker's rounding** (7 ÷ 2 = 4, 5 ÷ 2 = 2), identified with paired boundary cases
- Divide by zero returns an **`OverflowException`** instead of a divide-by-zero error (it computes in floating point, then converts to int, the same root cause as the rounding)
- **Security**: SOAP faults expose the stack trace, server file path and source line (information disclosure)

### Toolshop
- The shared demo account gets **locked (423)** by other users' failed logins → tests register their own customer each run
- **Docs vs reality**: register and checkout return **201**, while the docs say 200
- The checkout response **omits `invoicelines`**, which the docs example shows
- **Register accepts** addresses that **checkout rejects** → a customer could sign up but be unable to buy
- Checkout validates the billing address against a **mocked postcode lookup**, so genuine addresses (e.g. Bengaluru 560049) are rejected
- **Database resets** regenerate every product id and change stock → ids are fetched fresh and products are selected by `in_stock`

### Process
- A journey test **without assertions passed while checkout returned 422** (a false positive) → assertions now cover status, invoice number format, total and billing data
