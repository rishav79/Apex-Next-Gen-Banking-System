# 🏦 Apex Digital Vault - Next-Gen Banking Portal

An exquisite, highly responsive, and robust next-generation digital wealth portal. Built using a secure **Java Spring Boot API**, a beautiful glassmorphic **HTML5/CSS3/JavaScript Frontend**, and backed by a **MySQL Database**, Apex Digital Vault provides comprehensive real-time asset tracking and ledger adjustment capabilities.

---

## ✨ Features & Modules

### 1. 🛡️ Premium Vault Security
- Secure login and registration using native visual validation.
- Graceful error-resilient validation pathways with built-in HSL-tailored micro-notifications (toast system).

### 2. 💳 Visual Security Card
- Dynamically rendered glassmorphic credit/debit card.
- Adaptive style variations matched automatically to account tiers: **Savings (Blue)**, **Checking (Green)**, and **Premium VIP (Gold)**.
- Formatted virtual card numbering with custom visual bank spacing.

### 3. 💸 Real-time Ledger Adjustments (Deposit & Withdraw)
- Instantly load or retrieve cash balances.
- Graceful locking mechanisms (locks standard operations immediately when accounts are suspended by administration).
- Quick preset transaction actions (+$10, +$100, +$500).

### 4. 🔀 Liquid Transfers
- Route cash balances to alternative account ledgers securely across the bank.
- Active atomic transactional database safeguards (`@Transactional`) ensuring sender and receiver balances are updated in sync.

### 5. 📈 Compound Interest Simulation
- Real-time simulation of compound interest over customizable horizons.
- Tier-specific APY interest calculations automatically loaded (Checking: `1.5%`, Savings: `3.0%`, Premium VIP: `5.5%`).

### 6. 📊 Ledger Exports
- Live view of transaction history ledger.
- Clean search filtering by type and description.
- Single-click CSV ledger export for offline accounting.

---

## 🛠️ Technology Stack

| Layer | Technologies | Role |
| :--- | :--- | :--- |
| **Frontend** | HTML5, CSS3 (Vanilla), JavaScript (ES6), Outfit Google Font | User Interface, micro-animations, dashboard visualization, simulation engine |
| **Backend** | Java 17, Spring Boot 4.x, Spring Data JPA, Hibernate, Spring MVC | REST API endpoints, transaction auditing, CORS security mapping |
| **Database** | MySQL 8.x, HikariCP Connection Pool | Account persistence, transaction ledger storage, structural relational queries |

---

## 🚀 Running the Project Locally

### 📋 Prerequisites
Make sure you have the following installed:
- **Java JDK 17** or higher
- **Node.js** (optional, for lightweight dev servers) or **Python 3**
- **MySQL Server** (listening on standard port `3306`)

---

### 1. 🗄️ Database Setup
Apex Bank uses a schema named `bankdb`. Create it on your local MySQL server:
```sql
CREATE DATABASE IF NOT EXISTS bankdb;
```
Configure your credentials in the backend application configuration file at `backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

---

### 2. ⚙️ Start the Backend
Navigate to the `backend` directory and start the Spring Boot application using the Maven Wrapper:

**On Windows (PowerShell):**
```powershell
cd backend
.\mvnw spring-boot:run
```

**On macOS / Linux (Terminal):**
```bash
cd backend
chmod +x mvnw
./mvnw spring-boot:run
```
The REST API will boot and listen at: **`http://localhost:8080/bank`**

---

### 3. 💻 Start the Frontend
Serve the `frontend` folder using any lightweight web server.

**Using Python (Recommended & Built-in):**
```bash
cd frontend
python -m http.server 3000
```

**Using Node / npm:**
```bash
cd frontend
npx http-server -p 3000
```
Open your browser and navigate to: **`http://localhost:3000`**

---

## 📂 Project Structure

```text
banking-system/
├── backend/               # Spring Boot Application
│   ├── .mvn/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/bank/bankingsystem/
│   │   │   │   ├── controller/      # API Rest Controllers
│   │   │   │   ├── model/           # JPA Entities (Account, Transaction)
│   │   │   │   ├── repository/      # Spring Data Repositories
│   │   │   │   └── service/         # Bank Operations & Logic
│   │   │   └── resources/
│   │   │       └── application.properties # Configurations & DB Settings
│   │   └── test/          # Integration & Unit Tests
│   └── pom.xml            # Maven Configuration
├── frontend/              # Web Portal Client
│   ├── index.html         # Portal Single Page Application (HTML/CSS/JS)
└── README.md              # Documentation
```

---

## 🛡️ API Endpoints

- `POST /bank/create/{accNo}/{name}?type={type}` — Open a new ledger vault.
- `GET /bank/account/{accNo}` — Fetch active account metadata.
- `POST /bank/deposit/{accNo}/{amt}` — Load funds into ledger.
- `POST /bank/withdraw/{accNo}/{amt}` — Withdraw funds from ledger.
- `POST /bank/transfer/{from}/{to}/{amt}` — Atomic transfer between accounts.
- `GET /bank/transactions/{accNo}` — List ledger audit transaction history.
- `POST /bank/toggle-status/{accNo}` — Lock or unlock standard operations.

---

## 🤝 Authors & Credits
Designed and engineered with passion by **Rishav** (rishav.kr351@gmail.com). Powered by Apex Systems.
