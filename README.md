# Login Automation (Selenium + Java)

A **ready-to-run** Selenium automation project for a demo login flow.
- **Language:** Java 17+
- **Build:** Maven
- **Driver:** Managed automatically via WebDriverManager (no manual ChromeDriver download needed)
- **IDE:** VS Code or IntelliJ (works in both)

## What it does
- Launches Chrome
- Opens demo site: `https://practicetestautomation.com/practice-test-login/`
- Fills in username/password
- Submits the form
- Verifies the success text and prints pass/fail

---

## Requirements
- Java 17 or newer (`java -version`)
- Maven (`mvn -v`)
- Google Chrome installed

> The project uses **WebDriverManager** to download & manage the proper ChromeDriver automatically.

---

## How to Run (Main Program)
From the project folder (where `pom.xml` is):
```bash
mvn -q clean package
mvn -q exec:java
```

If you prefer to run headless (no browser window), open:
`src/main/java/com/example/login/AutomationRunner.java` and uncomment the `--headless=new` line.

---

## How to Run Tests (JUnit)
```bash
mvn -q test
```

---

## VS Code Import
1. Open VS Code → **File > Open Folder...** → select this folder.
2. Install recommended extensions if prompted (Java Extension Pack).
3. In the Maven view, you can run:
   - **exec:java** (runs the main class)
   - or **test**

---

## Project Structure
```
login-automation-selenium
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── example
    │               └── login
    │                   └── AutomationRunner.java
    └── test
        └── java
            └── com
                └── example
                    └── login
                        └── LoginTest.java
```

---

## Notes / Troubleshooting
- If Chrome launches but fails with a driver error, ensure your Chrome is up to date. WebDriverManager will match versions automatically.
- Corporate proxies/firewalls may block driver download; if so, run once on a normal network, then rerun.
- To use Firefox instead of Chrome, add `selenium-firefox-driver` dependency and switch to `FirefoxDriver` + `WebDriverManager.firefoxdriver().setup()`.
