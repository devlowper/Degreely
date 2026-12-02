# 🎓 Degreely — AI Study Abroad Counselor Desktop Application

<p align="center">
  <img src="https://img.shields.io/badge/Degreely-AI%20Counselor-orange?style=for-the-badge&logo=openai&logoColor=white" alt="Degreely AI" />
  <img src="https://img.shields.io/badge/Gemini%20API-gemini--2.5--flash-blue?style=for-the-badge" alt="Gemini API" />
  <img src="https://img.shields.io/badge/Architecture-Single--Page%20SaaS-D97757?style=for-the-badge" alt="SaaS UI" />
  <img src="https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17+" />
  <img src="https://img.shields.io/badge/UI-Java%20Swing%20%2B%20FlatLaf-blue?style=for-the-badge" alt="FlatLaf" />
  <img src="https://img.shields.io/badge/Icons-Lucide%20Vector%20Suite-22C55E?style=for-the-badge" alt="Lucide Icons" />
  <img src="https://img.shields.io/badge/Dataset-500%2B%20Universities-purple?style=for-the-badge" alt="500+ Universities" />
  <img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge" alt="License" />
</p>

---

## 📖 Overview

### Degreely – AI-Powered Study Abroad Counseling Platform

**Degreely** is a modern, intelligent, and personalized study-abroad counseling desktop application developed using **Java 17, Java Swing, and FlatLaf**. Designed with a clean, minimalist, single-page SaaS interface inspired by Claude.ai and Linear, Degreely aims to simplify the journey of international education by transforming complex admission, financial, and university-selection processes into a smarter and more accessible experience.

Powered by the **Google Gemini API** (`gemini-2.5-flash` by default, with support for `gemini-1.5-flash` and `gemini-1.5-pro`), Degreely combines AI-driven counseling with university information, admission requirements, scholarship opportunities, and financial planning to deliver personalized, practical, and actionable guidance.

At its core, Degreely introduces the **Smart Pathway Intelligence System**, which analyzes students' academic qualifications, financial capacity, English proficiency, preferred destinations, and career aspirations to identify suitable universities and generate personalized study-abroad strategies.

Its key capabilities include **Smart University Matching**, which recommends institutions based on individual student profiles; **Degreely MatchScore**, which evaluates compatibility with university admission requirements; and **Financial Reality Check**, which estimates tuition fees, accommodation, living expenses, visa costs, and other financial commitments while identifying potential budget gaps. The platform also features **Scholarship Discovery Intelligence**, helping students explore relevant funding opportunities, and **What-If Scenario Simulation**, allowing them to understand how improvements in GPA, IELTS scores, or financial capacity could expand their educational opportunities.

Beyond university selection, Degreely provides an **AI Application Mentor** to assist with Statements of Purpose (SOPs), CV preparation, application guidance, and document planning. Its **My Journey – Intelligent Roadmap** feature generates personalized application timelines, tracks important milestones, and organizes essential tasks from university selection to visa preparation and departure.

With specialized support for **Bangladesh and South Asian students**, Degreely incorporates BDT-based financial estimates, regional education considerations, and destination-specific planning to make international education guidance more relevant and accessible.

**Degreely is built around one simple vision: "Your Global Education Journey, Intelligently Planned."** It goes beyond being a conventional AI chatbot by helping students understand where they can study, what they can afford, how competitive their profiles are, and what steps they need to take next. Ultimately, Degreely transforms study-abroad ambitions into realistic, personalized, and achievable educational pathways.

---

## ⚡ Key Highlights

- **Single-Page SaaS Architecture**: Distraction-free desktop experience with no legacy top navbar. Features a persistent 264px left sidebar with quick search (`Ctrl+K`), conversation management, and direct navigation between the **University Catalog** and **AI Chat**.
- **500+ Top Global Universities**: Curated dataset of **566 institutions across 35+ countries** (US, UK, Canada, Germany, Australia, Switzerland, Singapore, Japan, etc.) with QS World Rankings #1 to #520+, verified tuition fees, GPA cutoffs, and minimum IELTS scores.
- **Side-by-Side Comparison Matrix (`uni-table`)**: Select 2 or 3 universities to compare tuition, living costs, minimum GPA, IELTS cutoffs, application deadlines, and post-study work visa rights in an interactive comparison table with **Copy Table** and **Export CSV** support.
- **Concise & Scannable AI Counseling**: AI responses are engineered to provide clear, high-impact guidance (~150–250 words) with bold key metrics, funding feasibilities, and strategic next steps without overwhelming walls of text.
- **Lucide Vector Icon Suite**: Standard 24x24 resolution-independent vector icons with pure anti-aliasing and zero DPI distortion, eliminating Unicode tofu glyphs (`[]`) across all display scales.
- **Multimodal Document Upload (📎)**: Attach Statement of Purpose (SOP) drafts, CVs, academic transcripts, or brochures (PDF, PNG, JPG, TXT, CSV, DOCX) for constructive admissions feedback.
- **Student Profile Personalization**: Automatically tailors admission assessments and scholarship guidance using your stored CGPA, IELTS band, target degree, budget, and destination preferences.
- **Zero Database Configuration**: Runs out-of-the-box. Institutional datasets load from classpath JSON resources, while conversation history and student profiles are securely persisted to `~/.degreely/`.

---

## 🏛️ Core Features

### 1. ✦ Degreely AI Admissions Counselor
- **Context-Aware Higher Education Advising**: Answers complex questions regarding university admission thresholds, scholarship feasibility (DAAD, Fulbright, Chevening, Commonwealth), visa interview guidelines, and SOP refinements.
- **Intelligent Conversation Titling**: Automatically generates meaningful, compact session titles from your initial inquiry instead of generic placeholders.
- **Dynamic Action Bar**: Quick **Copy** (with visual checkmark feedback) and **Regenerate** options beneath assistant messages.
- **Adaptive Message Bubbles**: Responsive user message bubbles constrained to 540px with automatic word-wrapping to prevent horizontal layout clipping on long prompts.

### 2. 🌍 University Discovery Catalog & Filtering
- **Multi-Parameter Search & Filter**: Filter universities instantly by:
  - Keyword (name, city, country, or degree major).
  - Destination country (dynamic dropdown covering 35+ nations).
  - Degree level (Bachelor, Master, PhD).
  - Annual tuition tier (Tuition-Free, Under $35k/yr, Under $60k/yr, or Any).
- **High-Performance Pagination**: Dynamic chunk loading ("Load More +30") maintaining fluid 60 FPS performance while browsing hundreds of institutions.
- **Direct AI Inquiries**: Each university card features an **Ask AI Counselor** shortcut that immediately triggers dedicated counseling for that institution.

### 3. ⚖️ Multi-University Comparison Tool
- Accessible from both the **Home Catalog** and **Chat Workspace**.
- Compares key institutional dimensions side-by-side:
  - **Academic Cutoffs**: Minimum GPA requirements, IELTS/TOEFL bands, GRE/GMAT policies.
  - **Financial Realities**: Annual tuition fees ($0 in Germany, up to $60k+ in private US institutions) and estimated monthly living costs.
  - **Immigration & Visas**: Post-Study Work (PSW) permits (e.g. 3-year US STEM OPT, 2-year UK Graduate Route, 3-year Canada PGWP, 18-month German Job Seeking visa).
  - **Application Logistics**: Target intakes (Fall/Spring), priority deadlines, and document checklists.
- Single-click **Copy Table** to clipboard or **Export CSV** for spreadsheet analysis.

### 4. 👤 Student Academic Profile
- Access via **My Student Profile** in the bottom left sidebar.
- Stores cumulative CGPA, IELTS band, GRE scores, yearly budget, target intake, and work experience.
- Silently incorporated into Gemini system prompts to contextualize every recommendation.

---

## 🎨 Design System & Palette

Degreely adopts a warm, modern palette inspired by contemporary developer tools:

| Token | Hex / Value | Description |
|---|---|---|
| **Primary** | `#E37712` | Signature Degreely Warm Orange |
| **Primary Hover** | `#D2500E` | Interactive button hover state |
| **Primary Light** | `#FFF7ED` | Soft tinted card backgrounds |
| **Text Primary** | `#0F172A` | Deep slate for headers and body typography |
| **Text Secondary**| `#475569` | Medium slate for subtitles and metadata |
| **Text Muted** | `#94A3B8` | Subtle grey for captions and placeholders |
| **Background** | `#F8FAFC` | Main application canvas |
| **Card Surface** | `#FFFFFF` | Elevated container surfaces |
| **Border** | `#E2E8F0` | Crisp 1px dividing borders |
| **Success / Free**| `#10B981` | Green badge for $0 tuition and confirmation states |
| **Highlight Blue**| `#EFF6FF` | Soft blue badges for file chips and academic tags |
| **Typography** | `Inter`, `Segoe UI` | Clean modern sans-serif font stack |

---

## 🏗️ Project Architecture

```
Degreely/
├── pom.xml                               # Maven project configuration (Java 17 source/target)
├── README.md                             # Comprehensive project documentation
├── mvnw / mvnw.cmd                       # Maven Wrapper executables
├── .mvn/wrapper/                         # Maven Wrapper binary and properties
├── .vscode/settings.json                 # Automatic Java build configuration for VS Code
└── src/
    └── main/
        ├── java/
        │   └── com/degreely/app/
        │       ├── Main.java             # Application launcher & FlatLaf initialization
        │       │
        │       ├── controller/           # Core controllers and services
        │       │   ├── ChatStorageService.java   # Local conversation persistence (~/.degreely/chats.json)
        │       │   ├── GeminiService.java        # Gemini REST API client & prompt engineer
        │       │   ├── StudentProfileService.java# Profile manager (~/.degreely/profile.json)
        │       │   └── UniversityService.java    # 566+ university catalog & comparison builder
        │       │
        │       ├── model/                # Clean domain models
        │       │   ├── ChatMessage.java          # Message entity (role, content, files, uniTableJson)
        │       │   ├── ChatSession.java          # Conversation session (id, title, timestamps)
        │       │   ├── Program.java              # Degree program entity (name, level, faculty)
        │       │   ├── StudentProfile.java       # User academic profile model
        │       │   ├── UniTableData.java         # Structured 2-3 university comparison matrix
        │       │   └── University.java           # University entity (rank, fees, cutoffs, visa)
        │       │
        │       ├── util/                 # Utilities and design tokens
        │       │   ├── Icons.java                # Resolution-independent Lucide 24x24 vector icons
        │       │   ├── JsonLoader.java           # Classpath JSON resource loader
        │       │   ├── Theme.java                # Global color tokens and typography constants
        │       │   └── UI.java                   # Standardized component factory (buttons, badges)
        │       │
        │       └── view/                 # User interface views and dialogs
        │           ├── MainFrame.java            # Main SaaS container with CardLayout switching
        │           ├── HomePage.java             # University discovery catalog, filters & pagination
        │           ├── ChatPage.java             # AI Counselor workspace & message renderer
        │           └── components/chat/
        │               ├── ApiKeyDialog.java         # Gemini API configuration modal
        │               ├── ChatSidebar.java          # 264px persistent sidebar with search & history
        │               ├── CompareDialog.java        # University selection dialog for comparisons
        │               ├── ComposerPanel.java        # 24px rounded input with attachment & send actions
        │               ├── MessageBubble.java        # Word-wrapped chat bubbles & markdown HTML pane
        │               ├── ProfileDialog.java        # Student academic background modal
        │               ├── StarterPromptsPanel.java  # Empty chat welcome screen & starter cards
        │               └── UniTableComponent.java    # Interactive comparison table with CSV export
        │
        └── resources/
            └── data/
                └── universities.json     # 566 Verified global universities & programs dataset
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 17 or higher** installed.
  - Verify your installation:
    ```bash
    java -version
    ```

### Running with Maven Wrapper (Recommended)
No local Maven installation is required. The included wrapper will automatically download required dependencies:

**On Windows (PowerShell / Command Prompt):**
```powershell
.\mvnw.cmd compile exec:java
```

**On macOS / Linux:**
```bash
chmod +x ./mvnw
./mvnw compile exec:java
```

### Running with Global Maven
```bash
mvn compile exec:java
```

### Packaging into a Standalone Executable JAR
```powershell
.\mvnw.cmd clean package
java -jar target/degreely-1.0.0-SNAPSHOT.jar
```

---

## 🔑 Configuring Your Gemini API Key

1. Launch Degreely.
2. Click **Gemini Settings** in the bottom-left sidebar.
3. Paste your free API key from [Google AI Studio](https://aistudio.google.com/app/apikey).
4. Choose your preferred model (`gemini-2.5-flash` recommended for fast, high-quality responses).
5. Click **Save Configuration**.

*(Note: Degreely provides offline fallback counseling and full institutional comparisons even without an API key).*

---

## 💡 Troubleshooting & Tips

- **VS Code Java Language Server Cache**:
  - If your IDE shows stale warning squiggles after updating files, press `Ctrl + Shift + P` and select **`Java: Clean Java Language Server Workspace`**, then restart VS Code.
- **PowerShell Execution Policy**:
  - If script execution is restricted on Windows:
    ```powershell
    Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
    ```
- **High-DPI / 4K Scaling**:
  - FlatLaf automatically adapts to Windows display scaling (100%, 125%, 150%, 200%) with crisp fonts and sharp vector borders.

---

## 🤝 Contributing

Contributions, feedback, and institutional data submissions are welcome!
1. Fork the repository: `https://github.com/devlowper/Degreely`
2. Create your feature branch: `git checkout -b feature/NewFeature`
3. Commit your changes: `git commit -m 'feat: Add NewFeature'`
4. Push to the branch: `git push origin feature/NewFeature`
5. Open a Pull Request.

---

## 👨‍💻 Author & License

- **Developer**: MD RAKIB HOSSEN ([@devlowper](https://github.com/devlowper))
- **Repository**: [https://github.com/devlowper/Degreely](https://github.com/devlowper/Degreely)
- **License**: Released under the [MIT License](LICENSE).
