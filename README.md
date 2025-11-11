# Webhook Solver - Spring Boot Application

## 📋 Project Overview
This Spring Boot application automatically solves a SQL challenge on startup by:
1. Generating a webhook with user credentials
2. Determining the question based on registration number
3. Solving the SQL problem
4. Submitting the solution with JWT authentication

---

## 🛠️ Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- Git
- Text editor or IDE (IntelliJ IDEA, VS Code, Eclipse)

---

## 📁 Project Structure
```
webhook-solver/
├── src/
│   └── main/
│       ├── java/com/webhooksolver/
│       │   ├── WebhookSolverApplication.java
│       │   ├── config/
│       │   │   └── AppStartupRunner.java
│       │   ├── model/
│       │   │   ├── WebhookRequest.java
│       │   │   ├── WebhookResponse.java
│       │   │   └── SolutionRequest.java
│       │   └── service/
│       │       └── WebhookService.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

---

## 🚀 Setup Instructions

### Step 1: Create Project Directory
```bash
mkdir webhook-solver
cd webhook-solver
```

### Step 2: Create Maven Project Structure
```bash
mkdir -p src/main/java/com/webhooksolver/{config,model,service}
mkdir -p src/main/resources
```

### Step 3: Copy All Code Files
Copy each artifact file to its respective location as shown in the project structure above.

### Step 4: Update Your Registration Details
Open `src/main/resources/application.properties` and update:
```properties
app.user.name=Your Full Name
app.user.regno=YOUR_REG_NUMBER
app.user.email=your.email@example.com
```

### Step 5: Download Your Question
1. Check the last two digits of your registration number
2. **ODD** → Download Question 1: https://drive.google.com/file/d/1IeSI6l6KoSQAFfRihIT9tEDICtoz-G/view?usp=sharing
3. **EVEN** → Download Question 2: https://drive.google.com/file/d/143MR5cLFrlNEuHzzWJ5RHnEWuijuM9X/view?usp=sharing

### Step 6: Update SQL Query
Open `src/main/java/com/webhooksolver/service/WebhookService.java`

Find the `solveSQLProblem()` method and replace the placeholder queries with your actual SQL solution:

```java
public String solveSQLProblem(String questionType) {
    logger.info("Solving SQL problem for: {}", questionType);

    String sqlQuery;

    if ("QUESTION_1".equals(questionType)) {
        // YOUR ACTUAL QUERY FOR QUESTION 1 (ODD)
        sqlQuery = "YOUR_ACTUAL_SQL_QUERY_HERE";
        
    } else {
        // YOUR ACTUAL QUERY FOR QUESTION 2 (EVEN)
        sqlQuery = "YOUR_ACTUAL_SQL_QUERY_HERE";
    }

    logger.info("Generated SQL Query: {}", sqlQuery);
    return sqlQuery;
}
```

---

## 🔨 Build Instructions

### Method 1: Using Maven (Recommended)

```bash
# Clean and build the project
mvn clean package

# The JAR file will be created at:
# target/webhook-solver.jar
```

### Method 2: Using Maven Wrapper (if included)
```bash
./mvnw clean package
```

---

## ▶️ Running the Application

### Run from JAR:
```bash
java -jar target/webhook-solver.jar
```

### Run using Maven:
```bash
mvn spring-boot:run
```

### Expected Console Output:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.1.5)

INFO  Application started - Executing webhook solver...
INFO  Starting webhook generation...
INFO  User Details - Name: John Doe, RegNo: REG12347, Email: john@example.com
INFO  Webhook generated successfully!
INFO  Last two digits of RegNo: 47
INFO  RegNo ends with ODD number - Solving Question 1
INFO  Solving SQL problem for: QUESTION_1
INFO  Generated SQL Query: YOUR_SQL_QUERY
INFO  Submitting solution to webhook...
INFO  Solution submitted successfully!
INFO  Response Status: 200 OK
INFO  === Execution Completed Successfully ===
```

---

## 📦 Creating JAR for Submission

```bash
# Build the JAR
mvn clean package

# Verify JAR creation
ls -lh target/webhook-solver.jar

# Test the JAR
java -jar target/webhook-solver.jar
```

---

## 🌐 GitHub Repository Setup

### Step 1: Initialize Git
```bash
git init
```

### Step 2: Create .gitignore
Create `.gitignore` file:
```
target/
.idea/
*.iml
.DS_Store
*.log
```

### Step 3: Commit Code
```bash
git add .
git commit -m "Initial commit: Webhook solver application"
```

### Step 4: Create GitHub Repository
1. Go to https://github.com/new
2. Create a new repository (e.g., `webhook-solver`)
3. **Don't** initialize with README (we already have one)

### Step 5: Push to GitHub
```bash
git remote add origin https://github.com/YOUR_USERNAME/webhook-solver.git
git branch -M main
git push -u origin main
```

### Step 6: Upload JAR File
```bash
# Copy JAR to root for easy access
cp target/webhook-solver.jar .

# Add and commit
git add webhook-solver.jar
git commit -m "Add JAR file"
git push
```

### Step 7: Get RAW JAR Download Link
The raw download link format:
```
https://github.com/YOUR_USERNAME/webhook-solver/raw/main/webhook-solver.jar
```

Example:
```
https://github.com/johndoe/webhook-solver/raw/main/webhook-solver.jar
```

---

## 📝 Submission Checklist

Submit at: https://forms.office.com/r/2cSHMsAbgr

✅ **GitHub Repository:**
- Public repository
- All source code files
- README.md
- pom.xml
- JAR file in repository

✅ **GitHub Link Format:**
```
https://github.com/your-username/webhook-solver.git
```

✅ **RAW JAR Download Link:**
```
https://github.com/your-username/webhook-solver/raw/main/webhook-solver.jar
```

---

## 🔍 Troubleshooting

### Issue: Maven not found
```bash
# Install Maven
# Ubuntu/Debian:
sudo apt install maven

# macOS:
brew install maven

# Windows: Download from https://maven.apache.org/download.cgi
```

### Issue: Java version mismatch
```bash
# Check Java version
java -version

# Should be 17 or higher
# Update JAVA_HOME if needed
```

### Issue: Connection timeout
- Check internet connection
- Verify API URLs are correct
- Check if firewall is blocking requests

### Issue: 401 Unauthorized
- Ensure JWT token is properly set in Authorization header
- Token format should be exactly as received (no "Bearer " prefix unless required)

### Issue: Application starts but doesn't execute
- Check logs for errors
- Verify `AppStartupRunner` is in the correct package
- Ensure `@Component` annotation is present

---

## 🧪 Testing

### Test Step by Step:
```bash
# 1. Build
mvn clean package

# 2. Run and check logs
java -jar target/webhook-solver.jar

# 3. Look for:
# - "Webhook generated successfully!"
# - "Solution submitted successfully!"
# - "Response Status: 200 OK"
```

---

## 📚 Key Components Explained

### AppStartupRunner
- Implements `ApplicationRunner` interface
- Runs automatically on application startup
- No controller needed - executes immediately

### WebhookService
- Handles all business logic
- Generates webhook credentials
- Determines question type
- Solves SQL problem
- Submits solution with JWT

### RestTemplate
- Spring's HTTP client
- Used for POST requests
- Handles JSON serialization/deserialization

---

## 💡 Tips

1. **Test locally first** before submitting
2. **Check logs** for any errors
3. **Verify your SQL query** is correct
4. **Ensure registration details** are accurate
5. **Test JAR file** independently before uploading
6. **Make repository public** before submission

---

## 📞 Support

If you encounter issues:
1. Check the console logs
2. Verify all configuration values
3. Test API endpoints manually using Postman
4. Review the requirements document

---

## ✅ Final Verification

Before submission, verify:
- [ ] Code compiles without errors
- [ ] JAR file runs successfully
- [ ] Application completes execution
- [ ] GitHub repository is public
- [ ] README is included
- [ ] RAW JAR link is accessible
- [ ] All personal details are updated

---

**Good Luck! 🚀**