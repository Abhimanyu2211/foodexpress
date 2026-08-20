# Week 2 – Feature Development & Pull Request Workflow

## Overview

Rahul completes the Login module and Priya completes the Registration module. Both follow the standard Git workflow: stage → commit → push → Pull Request → Code Review → Merge.

---

## Rahul's Workflow (Login Module)

```bash
# Switch to login-feature branch
git checkout login-feature

# After developing the Login module:
git add src/main/java/com/foodexpress/service/LoginService.java
git add src/main/java/com/foodexpress/controller/LoginController.java
git commit -m "feat(login): implement JWT-based authentication service"

git add src/test/java/com/foodexpress/LoginServiceTest.java
git commit -m "test(login): add unit tests for login service"

# Push branch to remote
git push origin login-feature

# Create Pull Request on GitHub (via UI or CLI)
# After review and approval → Merge to main
```

## Priya's Workflow (Registration Module)

```bash
git checkout registration-feature
# Develop the module...
git add .
git commit -m "feat(registration): add user registration with email validation"
git push origin registration-feature
# Create PR → Review → Merge
```

---

## Discussion Questions & Answers

### Q1. Why is code reviewed before merging?

**Answer:**  
Code review is a critical quality gate that serves multiple purposes:

1. **Bug Detection:** A second pair of eyes catches bugs the original developer may have missed.
2. **Code Quality:** Ensures adherence to coding standards, naming conventions, and design patterns.
3. **Knowledge Sharing:** Other team members learn about the code, avoiding knowledge silos.
4. **Security Checks:** Reviewers can spot security vulnerabilities (e.g., SQL injection, missing authentication).
5. **Architecture Compliance:** Ensures the implementation aligns with the overall system design.
6. **Documentation Verification:** Confirms that code is properly commented and documented.

In FoodExpress, before Rahul's Login module was merged, another developer (Arjun) reviewed it to verify that:
- JWT token generation was correct
- Password was being hashed (not stored in plaintext)
- Input validation was in place
- Unit tests covered edge cases

---

### Q2. Why is a Pull Request required?

**Answer:**  
A Pull Request (PR) is required because it:

1. **Formalizes the Merge Request:** It creates a structured process rather than an ad-hoc push.
2. **Enables Discussion:** Team members can comment on specific lines of code directly.
3. **Provides a Review Checkpoint:** The branch cannot be merged until at least one reviewer approves.
4. **Creates an Audit Trail:** Every merge has a documented history of who reviewed, approved, and merged.
5. **Triggers CI/CD Pipelines:** Automated tests run on the PR before it can be merged.
6. **Prevents Accidental Merges:** Nobody can accidentally merge untested code.

---

### Q3. What happens after the feature branch is merged?

**Answer:**  
After a feature branch is merged into `main`:

1. **The branch can be deleted** (it has served its purpose; history is preserved in `main`).
2. **`main` is updated** with the new feature.
3. **CI/CD pipelines trigger** to build and test the integrated codebase.
4. **Other developers pull the latest `main`** to stay synchronized.
5. **The Pull Request is closed** and marked as merged in GitHub.
6. **Release notes can be generated** from the merged PR description.

```bash
# After merge, delete the local and remote branch (optional but recommended)
git branch -d login-feature
git push origin --delete login-feature

# Other developers pull the latest main
git checkout main
git pull origin main
```
