# Login Module With Menu

A Java console application that manages user credentials using a MySQL database.

## Features
- Add new user credentials
- Test login with username and password
- Max 3 login attempts before termination

## Folder Structure
- `.vscode` — VS Code settings
- `src` — Java source files
- `lib` — MySQL connector JAR
- `bin` — compiled class files

## Files
| File | Purpose |
|---|---|
| `Main.java` | Entry point, starts the program |
| `LoginManager.java` | Menu, login, attempt counting |
| `DatabaseManager.java` | All database operations |

## Requirements
- Java JDK 17+
- MySQL running on localhost
- MySQL Connector/J 9.7.0 (inside `lib/`)
- A database engine (see below)

## MySQL Connector/J 9.7.0 Setup (REQUIRED)
Without this the program will not run — Java cannot talk to MySQL without the connector.

1. Download **MySQL Connector/J 9.7.0** from https://dev.mysql.com/downloads/connector/j/
2. Select **Platform Independent** and download the ZIP
3. Extract the ZIP — find the file named `mysql-connector-j-9.7.0.jar`
4. Drag `mysql-connector-j-9.7.0.jar` into the `lib/` folder of this project
5. In VS Code, open the **JAVA PROJECTS** panel on the left sidebar
6. Expand your project → expand **Referenced Libraries**
7. Click the **+** button next to Referenced Libraries
8. Navigate to your `lib/` folder and select `mysql-connector-j-9.7.0.jar`
9. It should now appear under Referenced Libraries — the red errors will disappear

> ⚠️ If you skip step 6-8, the play button will not work even if the jar is in `lib/`.
> The jar must appear under **Referenced Libraries** in the JAVA PROJECTS panel.

## Database Engine Setup

### MAMP (macOS)
1. Download MAMP from https://www.mamp.info
2. Start MAMP and click **Start Servers**
3. Open phpMyAdmin at `http://localhost:8888/phpMyAdmin`
4. Use port `8889` in `DatabaseManager.java`:
```java
private static final String URL = "jdbc:mysql://localhost:8889/javadatabase";
```

### LARAGON (Windows/Linux)
1. Download Laragon from https://laragon.org/download
2. Start Apache and MySQL from the Laragon Control Panel
3. Open phpMyAdmin at `http://localhost/phpMyAdmin`
4. Use port `3306` in `DatabaseManager.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/javadatabase";
```

## Database Setup
Run this in phpMyAdmin before starting the program:

```sql
CREATE DATABASE javadatabase;
USE javadatabase;

CREATE TABLE credentials (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);
```

## How to Run
1. Make sure your database engine is running
2. Make sure `javadatabase` and `credentials` table exist
3. Make sure `mysql-connector-j-9.7.0.jar` is in `lib/` and appears under **Referenced Libraries**
4. Run `Main.java` using the ▶ play button in VS Code