# Campus360 – Institutional Event Operations Platform

> **Every Event. Every Stage. One Platform.**
>
> Developed under the **Edunet Foundation – Next Gen Employability Program (Java Full Stack & AI Engineering)**
> **Team ID:** `NG_CP_TEAM_10074` | **Institution:** Vaagdevi College of Engineering

**Live Web Prototype:** https://campus-stimulating-event-flow.base44.app

---

## Overview

**Campus360** is a centralized institutional event operations platform that connects **Principals, Heads of Department (HODs), Faculty Coordinators, and Students**. Every campus event is tracked under **one unique Event ID** (e.g., `CAMPUS-CSE-2026-0001`) from initial proposal and multi-level digital approvals to official poster launch, day-wise live progress tracking, automated completion reports, and permanent archiving.

## Four Role-Based Portals

| Role | Responsibilities |
| :--- | :--- |
| **Principal** | Grant final digital permission, verify completion reports, view college-wide analytics |
| **Head of Department (HOD)** | Review faculty event proposals, forward approvals to Principal, verify department reports |
| **Faculty Coordinator** | Create event proposals, request permissions, publish posters, log daily progress & submit reports |
| **Student** | Discover approved campus events, register for sessions, track ongoing events, access archive |

## Event Lifecycle Workflow

1. **Create Event** – Faculty Coordinator submits proposal; system generates unique Event ID (`CAMPUS-<DEPT>-<YEAR>-<SEQ>`).
2. **Request Permission** – Proposal routed digitally to the department HOD.
3. **Get Approved** – HOD reviews and forwards; Principal grants final digital permission with comments.
4. **Launch Poster** – Approved event publishes official poster across Student and staff portals.
5. **Track Progress** – Day-wise updates, session photos, and attendance are logged against the Event ID.
6. **Complete & Submit Report** – Completion report auto-drafts from stored data for HOD and Principal verification.
7. **Permanent Archive** – Verified event is locked into a searchable institutional archive.

## Project Structure

```text
campus360/
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/campus360/
│       │   ├── Campus360Application.java
│       │   ├── config/SecurityConfig.java
│       │   ├── model/
│       │   │   ├── Role.java
│       │   │   ├── EventStatus.java
│       │   │   ├── User.java
│       │   │   ├── CampusEvent.java
│       │   │   ├── ApprovalRecord.java
│       │   │   └── ProgressLog.java
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── EventRepository.java
│       │   │   ├── ApprovalRepository.java
│       │   │   └── ProgressLogRepository.java
│       │   ├── service/EventLifecycleService.java
│       │   └── controller/
│       │       ├── AuthController.java
│       │       └── EventController.java
│       └── resources/
│           ├── application.properties
│           └── schema.sql
├── frontend/
│   ├── index.html
│   ├── styles.css
│   └── app.js
└── README.md
```

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.4, Spring Security, Spring Data JPA (Hibernate)
- **Database:** MySQL 8 (`campus360_db`)
- **Frontend:** Responsive HTML5, CSS3, Vanilla JavaScript (Fetch API)
- **AI Prototype Deployment:** Base44 Cloud (`https://campus-stimulating-event-flow.base44.app`)

## Running Locally

### 1. Database Setup (MySQL 8)
```sql
CREATE DATABASE campus360_db;
```
Run `backend/src/main/resources/schema.sql` and update credentials in `backend/src/main/resources/application.properties`.

### 2. Run Spring Boot Backend
```bash
cd backend
mvn spring-boot:run
```
The REST API starts on `http://localhost:8080/api`.

### 3. Open Frontend
Open `frontend/index.html` with VS Code Live Server (or any static HTTP server).

## Team Members (`NG_CP_TEAM_10074`)

- **Jannu Harsha Vardhan** (Team Leader)
- **Kandala Radhika**
- **Madigela Bhuvan Chandra**
- **Md Abdul Manan**
- **Joshi Karthik**
