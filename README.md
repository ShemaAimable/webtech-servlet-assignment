# WebTech Servlet Assignments

This project contains two servlet assignments.

## Project Structure

```
assignment1/
├── src/main/java/com/servlets/
│   ├── LoginServlet.java
│   └── RedirectServlet.java
├── src/main/webapp/
│   ├── index.html
│   └── WEB-INF/
│       └── web.xml
├── pom.xml
└── README.md
```

## Assignment 1: Login Servlet

**Description:** A login form with username and password validation.

**Features:**
- HTML form with username and password fields
- Servlet validates password length
- If password < 8 characters: displays "Hello <username>, your password is weak. Try a strong one."
- If password >= 8 characters: displays "Welcome <username>"

**How to Test:**
1. Navigate to `index.html` in your browser
2. Fill in the username and password
3. Click Login
4. Check the validation message

**File:**
- `LoginServlet.java` - Handles POST requests from login form

## Assignment 2: Send Redirect

**Description:** A search form that redirects to Google with the user's search query.

**Features:**
- HTML form with a search input field
- Fetch button that submits the form
- Servlet uses `sendRedirect()` to redirect to Google
- Search query is URL-encoded and appended to Google search URL

**How to Test:**
1. Navigate to `index.html` in your browser
2. Enter a search term in the "Search Query" field
3. Click "Fetch (Redirect to Google)"
4. You will be redirected to Google search results

**File:**
- `RedirectServlet.java` - Handles POST requests and performs redirect

## How to Run

### Option 1: Using Tomcat (Recommended for Servlets)

1. **Install Tomcat:**
   - Download Apache Tomcat from https://tomcat.apache.org/
   - Extract to a directory (e.g., C:\apache-tomcat-10.1.x)

2. **Build the WAR file:**
   ```
   mvn clean package
   ```

3. **Deploy:**
   - Copy the generated `target/assignment1-1.0-SNAPSHOT.war` to `TOMCAT_HOME/webapps/`
   - Rename it to `assignment1.war`

4. **Start Tomcat:**
   - Run `TOMCAT_HOME/bin/startup.bat` (Windows)
   - Or `TOMCAT_HOME/bin/startup.sh` (Linux/Mac)

5. **Access the application:**
   - Open browser and go to: `http://localhost:8080/assignment1/`

### Option 2: Using an IDE (Eclipse, IntelliJ, etc.)

1. **Create a Dynamic Web Project**
2. **Copy the files** to your project structure
3. **Configure Tomcat server** in your IDE
4. **Run on Server**

### Option 3: Using Maven with Jetty (Quick Test)

```
mvn jetty:run
```

Then access: `http://localhost:8080/`

## Files Overview

### LoginServlet.java
- Route: `/LoginServlet`
- Method: POST
- Parameters: `username`, `password`
- Validates password length (>= 8 characters)
- Returns HTML response with appropriate message

### RedirectServlet.java
- Route: `/RedirectServlet`
- Method: POST
- Parameters: `searchQuery`
- Uses `response.sendRedirect()` to redirect to Google
- URL encodes the search query

### index.html
- Main entry point with two forms
- Assignment 1 form: username, password → LoginServlet
- Assignment 2 form: search query → RedirectServlet
- Responsive design with CSS styling

## Technologies Used

- Java Servlets (javax.servlet)
- HTML5
- CSS3
- Maven
- Tomcat (recommended server)

## Notes

- Servlets use `@WebServlet` annotation for routing
- Forms submit to servlet endpoints
- Responses are generated dynamically
- URL encoding is used for special characters in search queries
- Web.xml is provided for additional configuration if needed

## Troubleshooting

1. **404 Error**: Make sure the application is deployed correctly and Tomcat is running
2. **Servlet not found**: Check that servlets are in `com.servlets` package with correct names
3. **Form not submitting**: Verify that form action matches servlet URL mapping

## Author Notes

Both assignments follow the Servlet lifecycle:
1. Client submits form (GET/POST)
2. Servlet container creates request/response objects
3. Servlet processes request
4. Servlet returns response
5. Response displayed in browser

This demonstrates core concepts: form handling, parameter extraction, conditional logic, and redirect functionality.
