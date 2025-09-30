# Getir Web UI Automation (Selenium + Java + TestNG)

**v1.1** – Adds explicit waits (ExpectedConditions) and page-load checks.

## Features
- Page Object Model (Home, Category, Product)
- Explicit wait with ExpectedConditions on clicks/reads
- Page transition validation via `isLoaded()` methods
- Screenshot on failure (`target/screenshots`)
- Cross-browser run (Chrome/Firefox) via TestNG parameter
- Maven + WebDriverManager (auto driver binaries)

## Run
```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=firefox
```

> Update locators using stable attributes (e.g., `data-testid`) under `src/test/java/pages/*.java`.
