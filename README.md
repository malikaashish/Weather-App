# Weather Web Application (JSP & Servlet)

A Java-based weather web application developed using **JSP and Servlets** that allows users to search for any city and view real-time, hourly, and weekly weather information.  
The application consumes the **OpenWeather API**, parses JSON responses using **Gson**, and follows the **MVC (Model–View–Controller)** architecture for clean separation of concerns.

---

## Project Objective
The goal of this project is to understand how real-world web applications:
- Handle HTTP requests and responses
- Consume third-party REST APIs
- Process JSON data in Java
- Separate business logic from presentation
- Follow MVC design principles

---

## Technologies Used & Why

### Java
Used as the core backend language due to its robustness, strong ecosystem, and native support for enterprise-level web applications.

### Servlets
Used as the **Controller** layer to:
- Handle GET and POST HTTP requests
- Process user input (city name)
- Communicate with external APIs
- Prepare and forward data to the view

### JSP (JavaServer Pages)
Used as the **View** layer to:
- Dynamically display weather data
- Render HTML using server-side data
- Access request attributes using Expression Language (EL)

### MVC Architecture
Adopted to maintain clear separation:
- **Model** → Holds weather data (`HourlyForecast`, `DailyForecast`)
- **Controller** → Handles logic (`MyServlet`)
- **View** → Displays UI (`index.jsp`)

This improves code readability, maintainability, and scalability.

### OpenWeather API
Used to fetch:
- Current weather conditions
- Hourly forecast
- 5-day weather forecast  

It provides reliable and real-time weather data for any city worldwide.

### Gson Library
Used for JSON parsing because:
- It easily converts JSON responses into Java objects
- It simplifies handling nested JSON data structures

### HTML, CSS & JavaScript
Used to build a clean and responsive user interface:
- HTML for structure
- CSS for styling
- JavaScript for dynamic behaviors (icons, interactions)

### Apache Tomcat
Used as the servlet container because:
- It supports JSP and Servlets
- It is lightweight and widely used in Java web applications

---

## Application Workflow
1. User opens the application in the browser
2. A search form accepts the city name
3. Servlet processes the request
4. OpenWeather API is called using HTTP
5. JSON response is parsed using Gson
6. Weather data is stored as request attributes
7. JSP renders the data dynamically to the user

---

## Project Structure
WeatherApp/
├── src/main/java/MyPackage/
│ ├── MyServlet.java // Controller
│ ├── HourlyForecast.java // Model
│ └── DailyForecast.java // Model
├── src/main/webapp/
│ ├── index.jsp // View
│ ├── index.html
│ ├── style.css
│ ├── images/
│ └── WEB-INF/
│ └── web.xml

---

## Screenshots
<img width="1920" height="1080" alt="Screenshot (216)" src="https://github.com/user-attachments/assets/86488bfd-e0ba-4562-a16c-0668d3549efe" />

<img width="1920" height="1080" alt="Screenshot (217)" src="https://github.com/user-attachments/assets/0e5328e1-7bdb-4bc7-9bb4-6402e8c76f2c" />

<img width="1920" height="1080" alt="Screenshot (218)" src="https://github.com/user-attachments/assets/c841b873-541d-45a2-b83e-31897160bd05" />

<img width="1920" height="1080" alt="Screenshot (219)" src="https://github.com/user-attachments/assets/456e2e34-fbb5-44e5-8d2b-8a1bb4644f0d" />



