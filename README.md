# 🛡️ CatPoint Security System (Java Deployment Project)

This project is part of the Udacity Java Application Deployment course. It simulates a home security system that monitors sensors and detects potential threats using image recognition.

---

## 🚀 Features

- Sensor-based security system
- Alarm status management
- Image processing service
- Integration with AWS Rekognition (mocked)
- Modular Java + Maven architecture

---

## 🛠️ Tech Stack

- Java
- Maven
- Spring Boot
- AWS Rekognition (simulated)
- JUnit (for testing)

---

## 📂 Project Structure

```
starter/
 └── catpoint-parent/
      ├── image-service/
      ├── security-service/
      ├── pom.xml
```

---

## ⚙️ Setup & Installation

### 1. Clone the repository
```
git clone https://github.com/hemanthgattu92/YOUR-REPO-NAME.git
cd YOUR-REPO-NAME
```

### 2. Build the project
```
mvn clean install
```

---

## ▶️ How to Run

Run the security service:

```
cd starter/catpoint-parent/security-service
mvn spring-boot:run
```

---

## 🧪 Testing

```
mvn test
```

---

## 📊 Future Improvements

- Connect to real AWS Rekognition
- Add database support
- Improve UI/UX

---

## 🤝 Acknowledgements

- Udacity Java Nanodegree Program

---

## 📜 License

This project is for educational purposes only.
