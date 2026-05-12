# IPL 2026 Winner Prediction Voting System

## Project Structure (where to place files)

```
IPLVotingSystem/
├── index.html                    ← Place in project root
├── VoteServlet.java              ← Compile this, put .class in WEB-INF/classes/
└── WEB-INF/
    ├── web.xml                   ← Servlet mapping config
    └── classes/
        └── VoteServlet.class     ← Compiled servlet class goes here
```

---

## Step 1: MySQL Setup

### 1.1 Open MySQL terminal and run:

```sql
CREATE DATABASE poll_system;
USE poll_system;

CREATE TABLE votes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    team VARCHAR(50)
);
```

### 1.2 Verify the table:

```sql
DESCRIBE votes;
SELECT * FROM votes;
```

> **Note:** Default credentials used are `root` / `root`. Change `DB_USER` and `DB_PASS` in `VoteServlet.java` if yours are different.

---

## Step 2: Download MySQL Connector/J (JDBC Driver)

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Download the **Platform Independent** ZIP
3. Extract it and find `mysql-connector-j-9.x.x.jar`
4. Copy this JAR to **TWO places**:
   - `TOMCAT_HOME/lib/` (so the servlet can find it at runtime)
   - Keep a copy for compiling (see Step 3)

---

## Step 3: Compile VoteServlet.java

Open terminal in the project folder and run:

```bash
javac -cp .:TOMCAT_HOME/lib/servlet-api.jar:mysql-connector-j-9.x.x.jar VoteServlet.java
```

- On **Windows** use `;` instead of `:` as classpath separator:
  ```
  javac -cp .;TOMCAT_HOME\lib\servlet-api.jar;mysql-connector-j-9.x.x.jar VoteServlet.java
  ```

This produces `VoteServlet.class`. Move it into `WEB-INF/classes/`.

---

## Step 4: Deploy to Apache Tomcat

### 4.1 Folder structure inside Tomcat:

```
TOMCAT_HOME/
└── webapps/
    └── IPLVotingSystem/
        ├── index.html
        └── WEB-INF/
            ├── web.xml
            └── classes/
                └── VoteServlet.class
```

### 4.2 Copy the entire `IPLVotingSystem` folder into `TOMCAT_HOME/webapps/`

---

## Step 5: Start Tomcat and Run

### 5.1 Start Tomcat:

- **Mac/Linux:** `ThOMCAT_HOME/bin/startup.s`
- **Windows:** `TOMCAT_HOME\bin\startup.bat`

### 5.2 Open browser and go to:

```
http://localhost:8080/IPLVotingSystem/
```

### 5.3 Vote and see results!

---

## Step 6: Stop Tomcat (when done)

- **Mac/Linux:** `TOMCAT_HOME/bin/shutdown.sh`
- **Windows:** `TOMCAT_HOME\bin\shutdown.bat`

---

## Quick Troubleshooting

| Problem | Fix |
|---|---|
| **404 error** | Check folder name in webapps matches URL path |
| **ClassNotFoundException: com.mysql.cj.jdbc.Driver** | MySQL Connector JAR not in `TOMCAT_HOME/lib/` |
| **SQLException: Access denied** | Check DB_USER/DB_PASS in VoteServlet.java |
| **SQLException: Unknown database** | Run `CREATE DATABASE poll_system;` in MySQL first |
| **500 error on submit** | Check Tomcat logs in `TOMCAT_HOME/logs/` |

---

## Viva Questions & Answers

**Q1: What is JDBC?**  
Java Database Connectivity — an API to connect Java applications to databases.

**Q2: Why PreparedStatement?**  
It prevents SQL injection and is more efficient for repeated queries.

**Q3: What does doPost() do?**  
Handles HTTP POST requests — used here to process the vote form.

**Q4: What is web.xml?**  
Deployment descriptor that maps servlet classes to URL patterns.

**Q5: Why not JSP?**  
Project requirement — using PrintWriter to generate HTML from servlet directly.

**Q6: What is Tomcat?**  
Apache Tomcat is a web server and servlet container for running Java servlets.
