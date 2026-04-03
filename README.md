# FSAD Skill-5: Spring Autowiring using @Autowired

## 📌 Objective

To demonstrate Spring Autowiring using the `@Autowired` annotation for automatic dependency injection.

---

## 🛠️ Technologies Used

* Java
* Spring Core Framework
* Maven

---

## 📂 Project Description

This project represents a student system where a Student object contains a Certification object.
Spring automatically injects the Certification object using `@Autowired`.

---

## 📁 Components

* `Certification.java` → Certification details
* `Student.java` → Student class with autowired Certification
* `AppConfig.java` → Configuration class using @ComponentScan
* `MainApp.java` → Main execution class

---

## ⚙️ Features

* Uses `@Component` for bean creation
* Uses `@Autowired` for dependency injection
* No manual object creation using `new`
* Annotation-based configuration

---

## ▶️ How to Run

1. Import project into STS/Eclipse
2. Run `MainApp.java`

---

## ✅ Sample Output

101 Yashwanth Male
Certification: 1 Java Certification 2026

---

## 📌 Conclusion

Autowiring reduces manual dependency management and allows Spring to automatically inject required objects.
