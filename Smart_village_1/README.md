# SmartGram Bhayale

## Smart Village Management & Citizen Service System

## Project Abstract

SmartGram Bhayale is a digital platform for Bhayale village that connects residents, the Sarpanch, and village administration through a web application. It is intended to support member management, complaint handling, notices, village records, water monitoring, schemes, development tracking, and financial transparency.

## Problem Statement

Rural villages often lack a centralized digital system for citizen services, scheme information, complaints, and village record management. This can create delays in response, limited transparency, and poor coordination between residents and administrators.

## Objectives

- Digitize member and village records.
- Enable faster complaint resolution.
- Manage public notices and events.
- Improve transparency in village funds and development work.
- Support citizen access to schemes and government information.
- Provide agriculture- and water-related assistance for farmers.

## Scope

The project UI covers member registration, authentication, dashboards, complaint management, scheme management, notices, events, water monitoring, funds, development projects, and farmer services.

The currently implemented backend supports member registration and login, member listing, and member approval or rejection. Several other modules are currently UI demonstrations and do not yet have backend persistence or API implementations. See [Current Backend Coverage](#current-backend-coverage).

## Proposed System

The application provides role-based access for members and the Sarpanch. Residents can register, log in, raise complaints, browse schemes, and view updates. The Sarpanch can approve members and, as further modules are implemented, manage village services and monitor village performance.

## Advantages

- Easy access to village information.
- Faster complaint tracking.
- Better governance and transparency.
- Improved citizen participation.
- Support for agriculture and water status.

## Functional Requirements

- Member registration and login.
- Sarpanch approval workflow.
- Complaint creation and tracking.
- Scheme browsing and management.
- Notice and event management.
- Village dashboard and analytics.
- Farmer-related recommendations.
- Water and financial monitoring.

## Non-Functional Requirements

- User-friendly interface.
- Role-based authorization.
- Secure password storage.
- Responsive web design.
- MySQL-backed persistence for implemented backend features.
- REST API-based backend.

## Software Requirements

- Java 25 (see `java.version` in `pom.xml`).
- Spring Boot 3.5.6.
- Apache Maven 3.9 or newer.
- MySQL 8+ or the MariaDB-compatible server bundled with XAMPP.
- Python 3 (for serving the static frontend separately on port 5500).
- A modern web browser.

## Hardware Requirements

- Standard PC or laptop.
- 4 GB RAM minimum.
- MySQL/MariaDB server and Java runtime.
- Internet access for external frontend resources, if used.

## System Architecture

The frontend is built with HTML, CSS, and JavaScript. The backend uses Spring Boot REST APIs with Spring Security and JPA. MySQL stores data for the implemented backend features. The static frontend runs at `http://localhost:5500`; the backend API runs at `http://localhost:8080`.

The frontend sends API requests directly to `http://localhost:8080/api`. The backend's CORS configuration allows the local frontend origins `http://localhost:5500` and `http://127.0.0.1:5500`.

## Use Case Diagram Description

Actors include Member and Sarpanch. Members can register, log in, raise complaints, view schemes, and see notices. The Sarpanch can approve registrations, update complaints, publish notices, and manage village records as those backend features are implemented.

## ER Diagram Description

The planned data model includes entities such as User, Member, Village, Complaint, Scheme, Notice, Event, Bill, Fund, DevelopmentProject, WaterStatus, and EmergencyRequest. Not all planned entities currently have corresponding database tables or backend workflows.

## DFD Description

Login and registration requests pass from the frontend to the backend and then to the database. Other planned data flows, including complaints, notices, schemes, and village records, depend on implementation of their corresponding backend services and repositories.

## Database Schema

The planned schema includes users, members, village, complaints, schemes, notices, events, water bills, payments, funds, development projects, water status, emergency requests, and related mapping tables. The schema is not fully implemented; currently supported data is persisted through the implemented user/member backend.

## Module Description

1. Authentication and user management.
2. Member registration and profile.
3. Complaint management.
4. Schemes and smart recommendations.
5. Notices and events.
6. Panipatti and water billing.
7. Village funds and development tracking.
8. Farmer dashboard and crop advisory.
9. Emergency reporting.
10. Sarpanch dashboard and governance.

## Future Scope

- Real GIS mapping integration.
- SMS and WhatsApp alerts.
- AI-based complaint classification.
- Digital payment integration.
- Mobile application support.
- Advanced village analytics dashboard.
- Backend persistence and APIs for the remaining modules.

## Testing Plan

- Unit tests for service-layer logic.
- Integration tests for REST APIs.
- Authentication and authorization tests.
- Security validation for access restrictions.
- Data validation for member registration and complaint handling.
- Manual UI verification on desktop and mobile.

## Development Approach

1. Frontend UI.
2. MySQL database.
3. Spring Boot REST API.
4. Member authentication.
5. Sarpanch authentication.
6. Member management.
7. Complaint system.
8. Schemes, notices, and events.
9. Panipatti and water management.
10. Funds and development projects.
11. Farmer module.
12. Smart features and analytics.

## Run Instructions (Windows)

The repository is one Maven project. The backend is at the project root, and the static frontend is in `src\main\resources\static`. Run the database, backend, and static frontend in three separate terminals. Keep each terminal open while using the application.

The commands below use the paths configured on the development machine. If your JDK, Maven, XAMPP, or project is installed elsewhere, update those paths to match your installation.

### Option A: Windows PowerShell

#### Terminal 1 - Start the XAMPP MariaDB server

You can start **MySQL** from the XAMPP Control Panel, or run these commands in PowerShell:

```powershell
$mysqlBin = 'C:\xampp\mysql\bin'
$env:Path = "$mysqlBin;$env:Path"
& "$mysqlBin\mysqld.exe" "--defaults-file=$mysqlBin\my.ini" --console
```

Leave this terminal open. If you use a different MySQL/MariaDB installation, start that server instead and update the client path in Terminal 2.

#### Terminal 2 - Create the database and start the Spring Boot backend

```powershell
cd C:\Users\DELL\Desktop\Smart_village_1

$env:JAVA_HOME = 'C:\Users\DELL\AppData\Local\jdks\jdk-25.0.2'
$env:Path = "$env:JAVA_HOME\bin;C:\Users\DELL\.maven\maven-3.9.16\bin;C:\xampp\mysql\bin;$env:Path"

mysql -u root -e "CREATE DATABASE IF NOT EXISTS smartgram_bhayale;"
mysql -u root -e "CREATE USER IF NOT EXISTS 'smartgram_app'@'localhost' IDENTIFIED BY 'smartgram_dev_2026'; GRANT ALL PRIVILEGES ON smartgram_bhayale.* TO 'smartgram_app'@'localhost'; FLUSH PRIVILEGES;"

$env:DB_USERNAME = 'smartgram_app'
$env:DB_PASSWORD = 'smartgram_dev_2026'

mvn clean install
mvn spring-boot:run
```

Leave this terminal open. The backend API listens on `http://localhost:8080`. The database setup commands may be rerun; an existing account's password is not changed by `CREATE USER IF NOT EXISTS`.

#### Terminal 3 - Serve the static frontend on port 5500

```powershell
cd C:\Users\DELL\Desktop\Smart_village_1
python -m http.server 5500 --directory .\src\main\resources\static
```

If `python` is not recognized, use the Windows Python launcher:

```powershell
py -m http.server 5500 --directory .\src\main\resources\static
```

Leave the server running and open **http://localhost:5500** in your browser.

### Option B: Windows Command Prompt (CMD)

#### Terminal 1 - Start the XAMPP MariaDB server

Start **MySQL** from the XAMPP Control Panel, or run these commands in Command Prompt:

```bat
cd /d C:\xampp\mysql\bin
mysqld --defaults-file=C:\xampp\mysql\bin\my.ini --console
```

Leave this terminal open.

#### Terminal 2 - Create the database and start the Spring Boot backend

```bat
cd /d C:\Users\DELL\Desktop\Smart_village_1

set "JAVA_HOME=C:\Users\DELL\AppData\Local\jdks\jdk-25.0.2"
set "PATH=%JAVA_HOME%\bin;C:\Users\DELL\.maven\maven-3.9.16\bin;C:\xampp\mysql\bin;%PATH%"

mysql -u root -e "CREATE DATABASE IF NOT EXISTS smartgram_bhayale;"
mysql -u root -e "CREATE USER IF NOT EXISTS 'smartgram_app'@'localhost' IDENTIFIED BY 'smartgram_dev_2026'; GRANT ALL PRIVILEGES ON smartgram_bhayale.* TO 'smartgram_app'@'localhost'; FLUSH PRIVILEGES;"

set "DB_USERNAME=smartgram_app"
set "DB_PASSWORD=smartgram_dev_2026"

mvn clean install
mvn spring-boot:run
```

Leave this terminal open. The backend API listens on `http://localhost:8080`.

#### Terminal 3 - Serve the static frontend on port 5500

```bat
cd /d C:\Users\DELL\Desktop\Smart_village_1
python -m http.server 5500 --directory src\main\resources\static
```

If `python` is not recognized, use:

```bat
py -m http.server 5500 --directory src\main\resources\static
```

Leave the server running and open **http://localhost:5500** in your browser.

### Important

- Start MariaDB/MySQL first, then the Spring Boot backend, then the frontend server.
- Use `http://localhost:5500` for the website. Do not open the HTML file directly using a `file://` URL.
- The login and registration APIs are sent to `http://localhost:8080/api`; the frontend server on port 5500 only serves static files.
- `WebConfig` permits both frontend origins: `http://localhost:5500` and `http://127.0.0.1:5500`. Open the site using one of these exact URLs.
- The sample database credentials in these instructions are for local development only. Use your own secure credentials outside local development.

## Common Errors

- **`mvn` is not recognized:** Install Apache Maven 3.9 or newer and add its `bin` directory to `PATH`. The commands above add the Maven installation used on this development machine for that terminal only.
- **`mysql` is not recognized:** Add `C:\xampp\mysql\bin` to `PATH`, or use the full path to `mysql.exe`.
- **`java` is not recognized:** Install JDK 25, set `JAVA_HOME` to the JDK folder (not its `bin` subfolder), and add `%JAVA_HOME%\bin` to `PATH`.
- **`python` is not recognized:** Try `py -m http.server ...`, or install Python 3 and enable its PATH option.
- **Unable to connect to server on login or registration:** Confirm that the Spring Boot backend is running at `http://localhost:8080`, the frontend is open at `http://localhost:5500`, and `src\main\resources\static\js\auth.js` points to `http://localhost:8080/api`.
- **CORS error:** Confirm that the backend is running and that `WebConfig` allows the frontend origin (`http://localhost:5500` or `http://127.0.0.1:5500`). Restart Spring Boot after changing backend CORS settings.
- **MySQL connection error:** Confirm the database server is running on port 3306, the `smartgram_bhayale` database exists, and `DB_USERNAME` / `DB_PASSWORD` are set in the backend terminal.
- **Database access denied:** Ensure the configured MySQL user has privileges on `smartgram_bhayale`, then restart Spring Boot.
- **Port 5500 or 8080 is already in use:** Stop the existing server if it is yours, or change the port and update the corresponding frontend/backend settings.

## Current Backend Coverage

The backend currently persists user/member registration and login, member listing, and approval/rejection through MySQL/JPA. Village details, dashboard statistics, and public-page content include example values and are not database-backed.

A Sarpanch account is not created automatically; registration currently creates `MEMBER` accounts.

The complaint, complaint-status, schemes, notices, events, Panipatti, payments, village funds, development projects, farmer, water-management, and emergency workflows do not currently have backend persistence/API implementations.

## Main Files

- `src\main\java\com\smartgram\bhayale\SmartGramBhayaleApplication.java`
- `src\main\java\com\smartgram\bhayale\controller\AuthController.java`
- `src\main\java\com\smartgram\bhayale\controller\MemberController.java`
- `src\main\java\com\smartgram\bhayale\controller\VillageController.java`
- `src\main\resources\static\index.html`
- `src\main\resources\static\login.html`
- `src\main\resources\static\register.html`

## Application URLs

- Frontend: **http://localhost:5500**
- Backend API: **http://localhost:8080**
