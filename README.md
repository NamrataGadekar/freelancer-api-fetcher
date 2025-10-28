# 🌐 External API Integration Service

A Spring Boot project demonstrating how to integrate and consume external REST APIs efficiently.  
This service fetches data from public or private APIs and processes it for internal usage.

---

## 🚀 Features

- ✅ Fetch data from external REST APIs (GET, POST)
- 🔄 JSON parsing and object mapping using Jackson
- 🧩 Modular structure with Service and Controller layers
- ⚙️ Exception handling and custom error responses
- 🧾 Logging and monitoring for API calls
- 🔐 Secure configuration using environment variables

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-------------|----------|
| **Java 17+** | Core language |
| **Spring Boot 3+** | REST API development |
| **Maven** | Build automation |
| **Lombok** | Reduce boilerplate code |
| **SLF4J / Logback** | Logging |
| **Git & GitHub** | Version control |

---

## 📂 Project Structure
external-api-integration-service/
│
├── src/
│ ├── main/
│ │ ├── java/com/example/api/
│ │ │ ├── controller/
│ │ │ ├── service/
│ │ │ └── model/
│ │ └── resources/
│ │ └── application.properties
│ └── test/
│ └── java/
│
├── pom.xml
└── README.md


---

## ⚡ How to Run

1. Clone the repository  
   ```bash
   git clone https://github.com/NamrataGadekar/external-api-integration-service.git
   cd external-api-integration-service
   
2. Build the project

	mvn clean install
	
3. Run the application

	mvn spring-boot:run

4. Test the API using Postman or browser:

	http://localhost:8080/api/fetch
	
	
📡 Example API Call

GET /api/fetch?query=java

Response:

{
  "status": "success",
  "data": [
    {
      "id": 101,
      "title": "Sample API Result"
    }
  ]
}

🧑‍💻 Author

Namrata Gadekar
💼 Java | Spring Boot | REST API | Microservices Developer
