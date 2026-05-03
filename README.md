# 📘 Restful Booker API Automation Framework

## 📌 Overview

This project is an API Automation Framework built using **Java**, **RestAssured**, and **TestNG** to test the functionalities of the **Restful Booker API**.

It covers end-to-end API testing including:

* GET (Fetch bookings)
* POST (Create booking)
* JSON validation
* Status code verification

---

## 🛠️ Tech Stack

* **Language:** Java
* **Build Tool:** Maven
* **API Library:** RestAssured
* **Test Framework:** TestNG
* **Serialization:** POJO (Java Objects)

---

## 📁 Project Structure

```
src
 └── test
      └── java
           └── API
                ├── GET_Req.java
                ├── POST_Req.java
                ├── Pojo.java
                ├── BookingDates.java
```

---

## ⚙️ Setup Instructions

### 1. Clone Repository

```
git clone <your-repo-url>
cd api-automation
```

### 2. Import in IDE

* Open IntelliJ / Eclipse
* Import as **Maven Project**

---

### 3. Install Dependencies

Maven will auto-download dependencies.

If not:

* Run:

```
mvn clean install
```

---

## 📦 Required Dependencies (pom.xml)

```
<dependencies>

    <!-- Rest Assured -->
    <dependency>
        <groupId>io.rest-assured</groupId>
        <artifactId>rest-assured</artifactId>
        <version>5.4.0</version>
        <scope>test</scope>
    </dependency>

    <!-- JSON Schema Validator -->
    <dependency>
        <groupId>io.rest-assured</groupId>
        <artifactId>json-schema-validator</artifactId>
        <version>5.4.0</version>
        <scope>test</scope>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.10.2</version>
        <scope>test</scope>
    </dependency>

    <!-- Hamcrest -->
    <dependency>
        <groupId>org.hamcrest</groupId>
        <artifactId>hamcrest</artifactId>
        <version>2.2</version>
        <scope>test</scope>
    </dependency>

</dependencies>
```

---

## 🚀 How to Run Tests

### Option 1: From IDE

* Right-click on test class → Run

### Option 2: Using Maven

```
mvn test
```

---

## 🧪 Sample Test Cases

### ✅ GET Booking API

* Endpoint: `/booking`
* Method: GET
* Validation:

    * Status Code = 200

---

### ✅ POST Booking API

* Endpoint: `/booking`
* Method: POST
* Payload:

```
{
  "firstname": "John",
  "lastname": "Doe",
  "totalprice": 123,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2024-01-01",
    "checkout": "2024-01-10"
  },
  "additionalneeds": "Breakfast"
}
```

* Validation:

    * Status Code = 201

---

## 🧩 POJO Usage

This framework uses **POJO classes** for request body creation:

* `Pojo.java` → Main booking object
* `BookingDates.java` → Nested object

This ensures:

* Clean code
* Reusability
* Type safety

---

## 📊 Enhancements (Future Scope)

* Base Test Class (Reusable setup)
* Request/Response Specifications
* Authentication handling
* Logging & Reporting (Extent Reports / Allure)
* CI/CD Integration (Jenkins / GitHub Actions)
* Data-driven testing

---

## 🧑‍💻 Author

Pramod Patil

---

## 📎 Notes

* Ensure internet connectivity (API is public)
* Use Java 8–17 for compatibility
* Always reload Maven after dependency changes

---

## ⭐ Contribution

Feel free to fork and enhance the framework!
