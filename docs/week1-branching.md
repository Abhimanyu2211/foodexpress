# Week 1 – Project Initialization & Branching Strategy

## Overview

TechNova Solutions initiates the FoodExpress project. The repository is created, all team members clone it, and each developer creates a dedicated feature branch for their assigned module.

---

## Branch Structure Created

```
main
├── login-feature          → Rahul (Login)
├── registration-feature   → Priya (User Registration)
├── search-feature         → Aman (Restaurant Search)
├── restaurant-feature     → Neha (Restaurant Management)
├── cart-feature           → Rohit (Shopping Cart)
├── payment-feature        → Simran (Payment Gateway)
├── tracking-feature       → Karan (Order Tracking)
├── notification-feature   → Vivek (Notifications)
└── admin-feature          → Pooja (Admin Dashboard)
```

---

## Discussion Questions & Answers

### Q1. Why should developers create separate branches?

**Answer:**  
Separate branches allow each developer to work **independently** on their assigned feature without interfering with others' work. Each branch acts as an isolated workspace. If something goes wrong in one branch (e.g., a bug is introduced), it does not affect the `main` branch or any other developer's branch. 

This isolation ensures:
- Parallel development without interference
- Clean separation of concerns
- Easier rollback if a feature fails
- Each feature can be reviewed and tested independently before merging

---

### Q2. What is the advantage of feature branching?

**Answer:**  
Feature branching provides multiple key advantages:

1. **Parallel Development:** All 10 developers can work simultaneously without blocking each other.
2. **Code Isolation:** Changes are contained within their branch until reviewed and approved.
3. **Cleaner History:** `main` only receives complete, reviewed, working features.
4. **Easy Rollback:** If a feature has bugs after merge, it can be reverted as a single unit.
5. **Better Collaboration:** Teams can review specific features without noise from other changes.
6. **CI/CD Integration:** Automated tests can run per branch, ensuring quality before merge.
7. **Release Management:** Features can be selectively included or excluded from releases.

---

### Q3. Why should developers avoid working directly on the main branch?

**Answer:**  
The `main` branch represents the **production-ready, stable version** of the software. Working directly on it is risky because:

1. **No Review Process:** Unreviewed code goes live immediately, which can introduce bugs.
2. **Instability:** Incomplete features can break the entire application for the whole team.
3. **No Rollback Safety:** It becomes difficult to separate what worked from what broke things.
4. **Team Conflicts:** Multiple developers modifying the same branch simultaneously causes chaos.
5. **Loss of Deployment Confidence:** If `main` is always being modified, no version can be safely deployed.
6. **No History Clarity:** The commit history becomes polluted with work-in-progress changes.

**Rule enforced:** All changes to `main` require a Pull Request with at least one code review approval.

---

## Git Commands Used (Week 1)

```bash
# Clone the repository
git clone https://github.com/Abhimanyu2211/foodexpress.git
cd foodexpress

# Create and switch to feature branches (each developer does this)
git checkout -b login-feature
git checkout -b registration-feature
git checkout -b search-feature
git checkout -b restaurant-feature
git checkout -b cart-feature
git checkout -b payment-feature
git checkout -b tracking-feature
git checkout -b notification-feature
git checkout -b admin-feature

# Push all branches to remote
git push origin <branch-name>
```
