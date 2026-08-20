# Week 3 – Merge Conflict: Rahul vs Aman on User.java

## Overview

Rahul adds `lastLoginTime` to `User.java` on the `login-feature` branch.
Aman adds `preferredRestaurant` to the same file on the `search-feature` branch.
Rahul merges first. When Aman tries to merge, Git reports a **Merge Conflict**.

---

## What Happened

### Rahul's change (login-feature branch):

```java
// Rahul added this field to User.java
@Column(name = "last_login_time")
private LocalDateTime lastLoginTime;
```

### Aman's change (search-feature branch):

```java
// Aman added this field to User.java
@Column(name = "preferred_restaurant")
private String preferredRestaurant;
```

Both modified the same file (`User.java`) at the same location (after the `updatedAt` field). Git could not automatically determine which change should take priority.

---

## The Conflict Marker (What Git Shows)

```java
<<<<<<< HEAD (main branch – Rahul's version already merged)
    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;
=======
    @Column(name = "preferred_restaurant")
    private String preferredRestaurant;
>>>>>>> search-feature (Aman's incoming change)
```

---

## Resolution

Both fields are needed. Aman (or Arjun, the integration developer) manually edits the file:

```java
// RESOLVED: Keep both fields
@Column(name = "last_login_time")
private LocalDateTime lastLoginTime;

@Column(name = "preferred_restaurant")
private String preferredRestaurant;
```

---

## Discussion Questions & Answers

### Q1. Why did Git generate a merge conflict?

**Answer:**  
Git generated a merge conflict because **two developers made changes to the same lines of the same file on different branches**. When trying to merge Aman's branch into `main`, Git found that the section of `User.java` around the class fields had been modified in two different ways since their common ancestor commit. Git cannot decide which version is "correct" – that requires human judgment.

A merge conflict occurs specifically when:
- The **same file** is modified in both branches
- The changes affect the **same or adjacent lines**
- The changes are **different** from the common ancestor

---

### Q2. Why couldn't Git resolve the conflict automatically?

**Answer:**  
Git can only automatically merge changes when modifications are made to **different parts** of a file (different line ranges). It automatically resolves:
- Changes in completely separate files
- Changes to different lines in the same file that don't overlap

However, Git **cannot automatically resolve** conflicts when:
1. **Two developers edit the same lines** – Git doesn't know whose version to keep.
2. **Semantic conflict:** Both changes might be syntactically valid individually, but Git has no understanding of what the code means.
3. **Intent is unknown:** Git cannot know that "both fields should be kept" – that requires a developer who understands the business logic.

In this case, both Rahul (adding `lastLoginTime`) and Aman (adding `preferredRestaurant`) inserted new fields at the same position in the class. Git had no way to know the correct order or that both fields were needed.

---

### Q3. What steps should the developers follow to resolve the conflict?

**Answer:**  
The following steps resolve a merge conflict:

```bash
# Step 1: Update local branch with the latest main
git checkout search-feature
git pull origin main

# Git reports: CONFLICT (content): Merge conflict in User.java

# Step 2: Open the conflicting file and look for conflict markers
# <<<<<<< HEAD
# ...Rahul's code...
# =======
# ...Aman's code...
# >>>>>>> search-feature

# Step 3: Manually edit the file to keep both changes (resolution)
# Remove the conflict markers and write the correct merged code

# Step 4: Mark the conflict as resolved
git add src/main/java/com/foodexpress/model/User.java

# Step 5: Complete the merge
git commit -m "fix(merge): resolve conflict in User.java - retain lastLoginTime and preferredRestaurant fields"

# Step 6: Push the resolved branch
git push origin search-feature

# Step 7: Create a new Pull Request for the resolved branch
```

**Best Practices to Prevent Future Conflicts:**
- Pull from `main` frequently (daily or before starting new work)
- Communicate with teammates when editing shared files
- Keep feature branches small and short-lived
- Use `git rebase` to stay up-to-date with main
