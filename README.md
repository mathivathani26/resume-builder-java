# 📄 Resume Builder Desktop Application
### 3rd Year CSE Mini Project | Java Swing + MySQL + iText 5

---

## 🏗️ Project Structure

```
ResumeBuilder/
├── src/
│   └── com/resumebuilder/
│       ├── App.java                     ← MAIN ENTRY POINT
│       ├── model/                       ← Data Model Classes
│       │   ├── User.java
│       │   ├── PersonalDetails.java
│       │   ├── Education.java
│       │   ├── Skills.java
│       │   ├── Project.java
│       │   ├── Experience.java
│       │   ├── Certification.java
│       │   ├── Achievement.java
│       │   └── ResumeData.java
│       ├── database/                    ← DAO Layer
│       │   ├── DatabaseConnection.java
│       │   ├── UserDAO.java
│       │   └── ResumeDAO.java
│       ├── controller/                  ← Controller Layer (MVC)
│       │   ├── UserController.java
│       │   └── ResumeController.java
│       ├── view/                        ← GUI View Layer (Java Swing)
│       │   ├── LoginView.java
│       │   ├── RegisterView.java
│       │   ├── DashboardView.java
│       │   ├── SidebarPanel.java
│       │   ├── Navigator.java
│       │   ├── PersonalDetailsView.java
│       │   ├── EducationView.java
│       │   ├── SkillsView.java
│       │   ├── ProjectsView.java
│       │   ├── ExperienceView.java
│       │   ├── CertificationsView.java
│       │   ├── AchievementsView.java
│       │   ├── TemplateSelectionView.java
│       │   ├── MyResumesView.java
│       │   └── EditProfileView.java
│       └── util/                        ← Utilities
│           ├── UITheme.java
│           ├── ValidationUtil.java
│           ├── SessionManager.java
│           ├── PDFGenerator.java
│           └── QRCodeGenerator.java
├── lib/                                 ← External JARs (place here)
│   ├── mysql-connector-j-8.0.33.jar
│   ├── itextpdf-5.5.13.3.jar
│   ├── core-3.5.2.jar                   ← ZXing QR core
│   └── javase-3.5.2.jar                 ← ZXing QR javase
├── database/
│   └── schema.sql                       ← Run this in MySQL
├── .project                             ← Eclipse project file
├── .classpath                           ← Eclipse classpath (auto-adds JARs)
└── README.md
```

---

## ⚙️ Setup Instructions (Eclipse IDE)

### Step 1 — Download Required JAR Libraries

Download these JARs and place them in the **`lib/`** folder:

| Library | Download Link | Filename |
|---|---|---|
| MySQL Connector/J | https://dev.mysql.com/downloads/connector/j/ | `mysql-connector-j-8.0.33.jar` |
| iText 5 PDF | https://repo1.maven.org/maven2/com/itextpdf/itextpdf/5.5.13.3/itextpdf-5.5.13.3.jar | `itextpdf-5.5.13.3.jar` |
| ZXing Core | https://repo1.maven.org/maven2/com/google/zxing/core/3.5.2/core-3.5.2.jar | `core-3.5.2.jar` |
| ZXing JavaSE | https://repo1.maven.org/maven2/com/google/zxing/javase/3.5.2/javase-3.5.2.jar | `javase-3.5.2.jar` |

### Step 2 — Setup MySQL Database

1. Open **MySQL Workbench** (or phpMyAdmin / MySQL CLI)
2. Run the file: `database/schema.sql`
3. This creates the `resume_builder` database and all tables automatically.

### Step 3 — Configure Database Password

Open `src/com/resumebuilder/database/DatabaseConnection.java` and change:
```java
private static final String PASSWORD = "";  // ← Enter your MySQL root password here
```

### Step 4 — Import into Eclipse

1. Open Eclipse IDE
2. **File → Import → General → Existing Projects into Workspace**
3. Browse and select the `ResumeBuilder` folder
4. Click **Finish**

### Step 5 — Add JAR Files to Build Path

1. Right-click the project → **Build Path → Configure Build Path**
2. Go to the **Libraries** tab
3. Click **Add External JARs...**
4. Select all 4 JAR files from the `lib/` folder
5. Click **Apply and Close**

### Step 6 — Run the Application

1. Open `src/com/resumebuilder/App.java`
2. Right-click → **Run As → Java Application**
3. The Login screen will appear!

---

## 🔐 Default Test Account

After running `schema.sql`, a demo account is created:
- **Username:** `demo`
- **Password:** `demo123`

Or register your own account from the Login screen.

---

## 🎯 Features

| Feature | Status |
|---|---|
| User Registration & Login | ✅ |
| Personal Details with Photo Upload | ✅ |
| Education Details | ✅ |
| Skills (Technical, Languages, Tools) | ✅ |
| Projects (multiple, with table view) | ✅ |
| Experience / Internships | ✅ |
| Certifications | ✅ |
| Achievements & Extra-Curricular | ✅ |
| 4 Resume Templates | ✅ |
| Live Resume Preview (HTML) | ✅ |
| PDF Generation (iText 5) | ✅ |
| Save & Manage Resumes | ✅ |
| Dark Mode Toggle | ✅ |
| Input Validation | ✅ |
| QR Code Generator (ZXing) | ✅ |
| MVC Architecture | ✅ |
| Singleton DB Connection | ✅ |

---

## 🧱 Architecture: MVC Pattern

```
View (Swing GUI)  ←→  Controller  ←→  Model (POJO)
                          ↕
                        DAO
                          ↕
                       MySQL DB
```

- **Model** — Plain Java classes (User, Education, Project, etc.)
- **View** — Java Swing JFrames for each screen
- **Controller** — Business logic, validation, delegates to DAO
- **DAO** — All SQL queries (UserDAO, ResumeDAO)
- **Util** — UITheme, SessionManager, PDFGenerator, ValidationUtil

---

## 📄 PDF Templates

| Template | Style | Best For |
|---|---|---|
| Professional Corporate | Blue header banner, clean sections | IT/Engineering roles |
| Modern Student Resume | Two-column green layout | Fresh graduates |
| Creative Design | Purple highlighted sections | Portfolio/Design |
| Minimalist | Black & white, ATS-friendly | Universal |

---

## ⚠️ Troubleshooting

**"Database connection error"**
→ Make sure MySQL is running. Check password in `DatabaseConnection.java`. Run `schema.sql`.

**"ClassNotFoundException: com.mysql.cj.jdbc.Driver"**
→ MySQL connector JAR is missing from build path. Follow Step 5.

**"NoClassDefFoundError: com/itextpdf/..."**
→ iText JAR missing from build path.

**Blank/garbled PDF**
→ Make sure personal details are saved first. At minimum, fill Personal Details before generating PDF.

---

## 👨‍💻 Project Info

- **Type:** Desktop Application (Standalone)
- **Language:** Java 11+
- **GUI:** Java Swing
- **Database:** MySQL 8.x
- **PDF Library:** iText 5.5.13
- **QR Library:** ZXing 3.5.2
- **IDE:** Eclipse IDE (2022+)
- **Architecture:** MVC (Model-View-Controller)
