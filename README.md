# 🍔 FoodExpress – Online Food Delivery Application

> Developed by **TechNova Solutions** | Project Duration: 30 Days

---

## 📌 Project Overview

FoodExpress is a full-featured online food delivery platform that allows customers to:
- Browse and search restaurants
- Place food orders
- Make secure payments
- Track deliveries in real time
- Receive notifications

---

## 👥 Team Members & Responsibilities

| Developer | Module | Branch |
|-----------|--------|--------|
| Rahul | Login | `login-feature` |
| Priya | User Registration | `registration-feature` |
| Aman | Restaurant Search | `search-feature` |
| Neha | Restaurant Management | `restaurant-feature` |
| Rohit | Shopping Cart | `cart-feature` |
| Simran | Payment Gateway | `payment-feature` |
| Karan | Order Tracking | `tracking-feature` |
| Vivek | Notifications | `notification-feature` |
| Pooja | Admin Dashboard | `admin-feature` |
| Arjun | Bug Fixes & Integration | `bugfix-integration` |

---

## 📋 Project Rules

- ❌ No developer is allowed to push directly to `main`
- ✅ Every developer must work on a dedicated feature branch
- ✅ All changes require a Pull Request + Code Review before merging
- ✅ Commit messages must be meaningful and descriptive
- ✅ No sensitive data (API keys, passwords) should be committed

---

## 🏗️ Tech Stack

- **Backend:** Java (Spring Boot)
- **Database:** MySQL
- **Build Tool:** Maven
- **Version Control:** Git + GitHub
- **CI/CD:** GitHub Actions

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/Abhimanyu2211/foodexpress.git

# Navigate to the project
cd foodexpress

# Build the project
./scripts/build.sh

# Run tests
mvn test
```

---

## 📁 Project Structure

```
foodexpress/
├── src/
│   ├── main/java/com/foodexpress/
│   │   ├── model/          # Data models
│   │   ├── service/        # Business logic
│   │   ├── controller/     # REST API controllers
│   │   └── admin/          # Admin dashboard
│   └── test/               # Unit & integration tests
├── config/                 # Configuration files
├── docs/                   # Documentation & weekly reports
├── scripts/                # Build & deployment scripts
└── .github/workflows/      # CI/CD pipelines
```

---

## 📚 Documentation

See the `docs/` folder for weekly development reports, discussion answers, and Git workflow guides.

---

## 🔒 Git Workflow

```
main (protected)
├── login-feature
├── registration-feature
├── search-feature
├── restaurant-feature
├── cart-feature
├── payment-feature
├── tracking-feature
├── notification-feature
└── admin-feature
```

All feature branches → Pull Request → Code Review → Merge to `main`

---

*© 2024 TechNova Solutions. All rights reserved.*
