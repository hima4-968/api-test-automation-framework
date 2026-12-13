# TestForge

TestForge is the repository-level Copilot workflow for generating and debugging RestAssured/TestNG API tests.

## Files

- `.github/copilot-instructions.md` — repository-wide rules and validation commands.
- `.github/agents/testforge.agent.md` — persona shown in the VS Code agent dropdown.
- `.github/prompts/testforge.prompt.md` — the 8-step workflow for new tests and endpoints.

## Use it

Select **TestForge** in the VS Code agent picker, or run `/TestForge` from Copilot Chat.

Describe:

- The endpoint and HTTP method
- Authentication requirements
- Request payload or query parameters
- Expected status and response fields
- Whether the scenario is positive, negative, contractual or stateful
- Existing documentation or a sample request/response, when available

## Workflow

1. Intake — inspect existing code and API details.
2. Plan — identify tests and files to change.
3. Approval — wait before editing.
4. Build — implement the smallest framework-compliant change.
5. Compile — verify the project compiles.
6. Run — execute the narrowest relevant test.
7. Smoke — run smoke coverage after shared-file changes.
8. Report — summarize results and wait for explicit approval before commit or push.

## Validation commands

### Windows

```powershell
.\mvnw.cmd -DskipTests compile
.\mvnw.cmd -Dtest=ClassName test
.\mvnw.cmd clean test -Dsuite=smoke
.\mvnw.cmd clean test -Dsuite=regression
.\mvnw.cmd allure:serve
```

### macOS/Linux

```bash
./mvnw -DskipTests compile
./mvnw -Dtest=ClassName test
./mvnw clean test -Dsuite=smoke
./mvnw clean test -Dsuite=regression
./mvnw allure:serve
```

## Safety rules

- TestForge waits for plan approval before editing files.
- It never invents missing API contracts.
- It never weakens or disables assertions to make tests pass.
- It stops after three fix attempts on a failure and explains what was tried.
- It never commits or pushes without explicit user approval.
