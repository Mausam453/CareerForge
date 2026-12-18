# CareerForge: Full-Stack Placement Preparation & Job Portal Platform

**CareerForge** is a production-grade, full-stack web application designed for engineering students, fresh graduates, and career changers to prepare for campus recruitment and discover high-impact job opportunities.

The project strictly implements a **pure full-stack stack**:
- **Frontend**: HTML5, Modern CSS3, Vanilla JavaScript (No React, Angular, or Vue).
- **Backend**: Clean Layered Java Architecture (Controller, Service, Repository / DAO, Model / Entity, and Database Configuration).
- **Database**: Relational MySQL Database with complete DDL schemas and realistic seed data (16+ Jobs, 12 Companies, 35+ DSA Problems, 90+ MCQs, 15+ Revision Notes).

---

## Key Features & Modules

1. **Job Portal**:
   - Advanced search with multi-faceted filtering (Location, Work Mode, Job Type, Batch, Skills).
   - Detailed job specifications, eligibility, selection processes, and application tracking.
   - Interactive modal to submit job applications (resume links & cover notes) saved into MySQL.
   - Bookmarking / Saved Jobs board.

2. **Placement Preparation Hub**:
   - **Aptitude**: Quantitative Aptitude, Logical Reasoning, Verbal Ability, Data Interpretation.
   - **DSA**: 18 Topic-wise patterns from Two Pointers & Sliding Window to Trees and DP.
   - **Technical**: Core Java 17+, OOPs, DBMS ACID & Normalization, SQL Joins, OS Deadlocks & CPU scheduling, Computer Networks.
   - **HR Interview**: "Tell Me About Yourself", STAR behavioral framework, strengths/weaknesses, 5-year vision.
   - Each topic features **Easy Explanation**, **Important Concepts**, **Examples**, **Interview Tips**, **FAQs**, "Mark as Completed", and Bookmarking.

3. **Dedicated Topic-wise DSA Sheet**:
   - 35+ High-frequency coding problems grouped by topic.
   - Difficulty badges (Easy, Medium, Hard), Company tags (Google, Amazon, TCS, Infosys, Accenture, etc.).
   - Interactive status toggle (`Todo`, `In Progress`, `Solved`).
   - Real-time animated progress bar, completion percentage, and category counters.

4. **Interactive Practice & Assessment System**:
   - Timed MCQ quiz runner across Aptitude, Technical, HR, and Company-specific tracks.
   - Immediate feedback on answer selection (Green for correct, Red for wrong with solution explanation).
   - Automated score calculation, percentage evaluation, and MySQL attempt history tracking.

5. **Company-wise Recruitment Blueprints**:
   - 12 Tier-1 IT & Tech giants (TCS, Infosys, Wipro, Accenture, Capgemini, Cognizant, Deloitte, HCLTech, Tech Mahindra, Hexaware, IBM, LTIMindtree).
   - Step-by-step hiring process pipeline.
   - Section-wise exam pattern tables (questions, duration, marks, negative marking).
   - Tested syllabus checklists and academic eligibility criteria.

6. **Student Dashboard**:
   - Student profile overview with college, degree, graduation year, and skills.
   - Live application tracker with status badges (`APPLIED`, `UNDER_REVIEW`, `SHORTLISTED`, `REJECTED`).
   - Saved jobs board and recommended openings.
   - DSA completion analytics and practice quiz history.
   - Profile editing modal.

7. **Admin Control Center**:
   - Real-time platform analytics (Active Jobs, Companies, Applications, DSA problems).
   - Full CRUD management for Jobs, Companies, DSA Problems, Practice Questions, and Notes.
   - Review submitted student applications with one-click status updates.
   - Registered student directory.

---

## Project Structure

```
careerforge/
├── frontend/
│   ├── index.html              # Landing page (Hero, stats, featured jobs & prep categories)
│   ├── jobs.html               # Job listings with search, multi-filters & pagination
│   ├── job-details.html        # Detailed job specification, eligibility & Apply modal
│   ├── preparation.html        # Preparation Hub (Aptitude, DSA, Technical, HR with notes)
│   ├── dsa.html                # Topic-wise DSA Sheet with status toggles & progress circle
│   ├── companies.html          # Company directory with industry & active job counts
│   ├── company-details.html    # Company overview, hiring process, exam pattern, syllabus
│   ├── practice.html           # Interactive MCQ quiz runner with explanations & scoring
│   ├── login.html              # Student & Admin authentication with 1-click demo logins
│   ├── register.html           # Student registration with college, degree & skills
│   ├── dashboard.html          # User profile, applied/saved jobs, DSA & prep progress
│   ├── admin.html              # Admin CRUD portal (Jobs, Companies, DSA, Questions, Notes, Apps)
│   ├── css/
│   │   └── style.css           # Modern design system (responsive, dark accents, modals, badges)
│   └── js/
│       ├── api.js              # REST client, token handling, toast notification system
│       ├── auth.js             # Login, register & session state management
│       ├── main.js             # Home page counters, quick links & dynamic cards
│       ├── jobs.js             # Job search, multi-filter engine, bookmark & apply handlers
│       ├── job-details.js      # Job view & application submission
│       ├── preparation.js      # Prep categories, notes viewer, completion tracking
│       ├── dsa.js              # DSA Sheet table, topic accordions, status toggle
│       ├── companies.js        # Company directory cards & search
│       ├── company-details.js  # Dynamic hiring pipeline, exam tables & syllabus
│       ├── practice.js         # Interactive question runner, timer, instant feedback
│       ├── dashboard.js        # User stats, saved/applied jobs list, progress charts
│       └── admin.js            # Admin CRUD tables, modals, application review
├── backend/
│   ├── config.properties       # Database credentials (MySQL host, port, db, user, password)
│   ├── pom.xml                 # Maven configuration for IDE integration
│   ├── lib/                    # Pre-packaged JARs (mysql-connector-j, h2, gson)
│   └── src/
│       └── com/careerforge/
│           ├── CareerForgeApp.java              # Main entry point & embedded server setup
│           ├── config/
│           │   ├── DatabaseConfig.java          # Dual-engine connection manager & auto-migrator
│           │   └── AppConfig.java               # Port, JWT secret & static file paths
│           ├── model/                           # 15 Entity models (User, Job, Company, etc.)
│           ├── repository/                      # 8 Repositories / DAOs with prepared statements
│           ├── service/                         # 8 Business logic & scoring services
│           ├── controller/                      # 10 REST API controllers & static handler
│           └── util/                            # JSON, Security (SHA-256 + salt), HTTP helpers
├── database/
│   ├── schema.sql              # Clean DDL with all 19 relational tables & foreign keys
│   └── sample-data.sql         # 16+ Jobs, 12+ Companies, 35+ DSA problems, 90+ MCQs, 15+ Notes
├── run.bat                     # Windows batch script to compile and run in one double-click
├── run.ps1                     # PowerShell automation script
└── README.md                   # Complete documentation
```

---

## Quick Start Guide

### Prerequisites
- **Java Development Kit (JDK)**: Java 17, 21, or 25.
- **MySQL Server** (Optional for local MySQL connection, or uses built-in SQL auto-fallback).

### 1. Launching the Application

#### Option A: One-Click Windows Batch Script
Simply double-click:
```bat
run.bat
```

#### Option B: PowerShell Automation
```powershell
powershell -ExecutionPolicy Bypass -File .\run.ps1
```

#### Option C: Standard Java Command Line
```powershell
# Compile
javac -encoding UTF-8 -cp "backend/lib/*" -d backend/bin (Get-ChildItem -Recurse -Filter *.java backend/src | Select-Object -ExpandProperty FullName)

# Run
java -cp "backend/bin;backend/lib/*" com.careerforge.CareerForgeApp
```

The web server will start immediately at:
👉 **`http://localhost:8080`**

---

## Database Configuration & MySQL Connection

### Automatic Dual-Engine Database Manager
By default, `backend/config.properties` is configured with `db.type=auto`:
1. It attempts to connect to your local MySQL Server on `localhost:3306` with database `careerforge`.
2. If MySQL is reachable, it runs `schema.sql` and `sample-data.sql` automatically.
3. If MySQL credentials are not yet entered or MySQL is offline, it seamlessly activates the built-in embedded SQL database (`./careerforge_data`). This ensures **100% immediate demonstration readiness without any configuration errors!**

### Configuring Your MySQL Server
To connect directly to your local MySQL instance:
1. Open `backend/config.properties`.
2. Update your username and password:
   ```properties
   db.type=mysql
   db.mysql.host=localhost
   db.mysql.port=3306
   db.mysql.database=careerforge
   db.mysql.user=root
   db.mysql.password=YourPasswordHere
   ```
3. Restart the server using `run.bat`.

---

## Pre-configured Demo Accounts

| Role | Email | Password | Access Capabilities |
| :--- | :--- | :--- | :--- |
| **Demo Student** | `student@careerforge.com` | `Student@123` | Apply to jobs, bookmark openings, solve DSA problems, take quizzes, view personal dashboard |
| **Placement Admin** | `admin@careerforge.com` | `Admin@123` | Admin panel, create/edit/delete jobs, companies, DSA problems, review student applications |

*Note: The login page includes 1-click quick login buttons to instantly fill and test these credentials.*

---

## Resume & Final-Year Project Highlights

**Project Title**: CareerForge – Full-Stack Placement Preparation & Campus Recruitment Platform

**Key Resume Bullets**:
- Designed and built an end-to-end placement preparation and campus hiring platform using **Vanilla JavaScript, HTML5, CSS3**, and a clean **Layered Java Architecture** (Controller-Service-DAO).
- Implemented a **Dual-Engine Relational Database System** with 19 normalized MySQL tables supporting high-performance searches, student application workflows, and automated test scoring.
- Engineered an interactive **Topic-wise DSA Roadmap** and **Timed MCQ Quiz Assessment Runner** with immediate solution feedback, difficulty categorization, and dynamic percentage tracking.
- Developed an **Administrator Control Center** featuring role-based access control (RBAC), multi-entity CRUD operations, and an applicant review pipeline.
- Built a unified single-port HTTP server utilizing JDK native networking and custom RESTful JSON controllers to eliminate CORS latency and optimize resource efficiency.
