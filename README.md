# EEI6369 – Cloud Computing | Lab Assessment

* **Student Name:** W.D.R.R. Rodrigo
* **Student ID:** S22010177
* **Registration No:** 322511203
* **Module:** EEI6369 – Cloud Computing

---

## Project Overview
A containerized **Java 17 / Spring Boot 3.4.4** RESTful Course Enrollment microservice deployed on **AWS (EC2, VPC, RDS PostgreSQL)** and automated via a **GitHub Actions DevSecOps pipeline** featuring **SonarCloud SAST**, **Trivy container vulnerability scanning**, and **Amazon ECR**.

## Repository Structure
* `s22010177_SpringBoot_Application/` – Spring Boot source code, `pom.xml`, `application.yml`, and multi-stage `Dockerfile`
* `.github/workflows/devsecops.yml` – Automated CI/CD & DevSecOps security pipeline

## API Endpoints
* `GET /actuator/health` – Application and PostgreSQL database health check
* `POST /api/courses` – Add a new course
* `GET /api/courses` – Retrieve all courses
* `GET /api/courses/{id}` – Retrieve a specific course by ID
* `PUT /api/courses/{id}` – Update an existing course
* `DELETE /api/courses/{id}` – Delete a course record