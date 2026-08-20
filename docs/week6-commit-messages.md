# Week 6 – Poor Commit Messages: Rohit's Case & PM Enforcement

## Overview

Rohit (Shopping Cart module) uses vague commit messages like `Update`, `Changes`, and `Fixed`. After a sprint review, no one on the team – including Rohit himself – can understand what was changed and why. The Project Manager steps in and enforces a mandatory commit message convention.

---

## Rohit's Bad Commit History

```
$ git log --oneline (cart-feature branch)

a3f2b1c  Fixed
d4e5f6g  Changes
h7i8j9k  Update
l0m1n2o  stuff
p3q4r5s  asdf
t6u7v8w  update cart
x9y0z1a  more changes
b2c3d4e  Fixed bug
```

**Problems:**
- Nobody knows what was fixed
- Nobody knows what was changed
- Cannot generate a changelog
- Cannot identify when a bug was introduced
- Cannot revert a specific fix without guessing

---

## The Project Manager's Enforcement

After this was discovered, the PM introduced the **Conventional Commits** standard for FoodExpress and required all team members to follow it.

### Commit Message Format

```
<type>(<scope>): <short description>

[optional body]

[optional footer]
```

### Types

| Type | Usage |
|------|-------|
| `feat` | New feature |
| `fix` | Bug fix |
| `docs` | Documentation only |
| `style` | Formatting, no logic change |
| `refactor` | Code restructure, no feature/bug change |
| `test` | Adding or updating tests |
| `chore` | Build, tooling, dependency updates |
| `perf` | Performance improvement |
| `security` | Security fix |

---

## Rohit's Corrected Commits

```
feat(cart): add CartService with add/remove/clear item methods
fix(cart): prevent duplicate items by incrementing quantity instead
feat(cart): implement cart total price calculation with discounts
test(cart): add unit tests for CartService methods
refactor(cart): extract price calculation into separate utility method
feat(cart): add cart persistence - save cart across sessions
fix(cart): resolve NPE when cart is empty during checkout
perf(cart): optimize cart item loading with lazy fetch strategy
```

---

## Discussion Questions & Answers

### Q1. Why are meaningful commit messages important?

**Answer:**  
Meaningful commit messages are the **documentation of your code's evolution**. They are important because:

1. **History Navigation:** Developers can use `git log` to understand what happened and when.
2. **Bug Investigation:** When a bug is found, developers can trace back to the exact commit that introduced it using `git bisect`.
3. **Code Review:** Reviewers understand the intent of changes, making reviews faster and more thorough.
4. **Release Notes:** Automated changelogs can be generated from structured commit messages.
5. **Onboarding:** New developers can understand the project's history without asking questions.
6. **Debugging:** `git blame` with good commit messages tells you not just *who* changed a line, but *why*.

---

### Q2. How do commit messages help other developers?

**Answer:**  
Consider two scenarios:

**Scenario A – Rohit's bad message:**
```
commit a3f2b1c
Author: Rohit
Message: Fixed
```
Another developer finds a bug related to cart pricing. They search git history. "Fixed" tells them nothing. They must read through hundreds of lines of changed code.

**Scenario B – Good commit message:**
```
commit a3f2b1c
Author: Rohit
Message: fix(cart): resolve incorrect total when applying percentage discounts

The cart total calculation was applying percentage discounts on the
already-discounted subtotal instead of the original price. This caused
double-discounting for users with promo codes.

Fixes: #FOOD-234
```
The developer immediately knows: *what* was fixed, *why* it was broken, and which ticket it relates to. This saves hours of investigation.

Good commit messages help teammates:
- **Understand intent** without reading all changed code
- **Review faster** with context
- **Revert safely** knowing exactly what each commit contains
- **Track feature progress** in daily standups

---

### Q3. What problems can arise from poor commit messages?

**Answer:**  
Poor commit messages cause cascading problems:

| Problem | Impact |
|---------|--------|
| **Untraceable bugs** | Cannot pinpoint when a regression was introduced |
| **Wasted review time** | Reviewers must read all code to understand purpose |
| **Broken changelogs** | Release notes become meaningless or unusable |
| **Difficult rollbacks** | Cannot safely revert individual fixes |
| **Failed audits** | Compliance teams cannot trace what changed and why |
| **Team frustration** | Developers waste time in confusion |
| **Knowledge loss** | The *why* behind decisions is permanently lost |

**Real Impact on FoodExpress:**
When a bug was found in the cart module during integration testing, Arjun (Bug Fixes) had to manually read all of Rohit's 8 commits to find the change that introduced the bug. This took 3 hours. With proper commit messages, it would have taken 5 minutes using `git bisect`.

---

## New Commit Guidelines (Enforced by PM)

```bash
# Template to enforce:
git config --global commit.template ~/.gitmessage

# ~/.gitmessage contents:
# feat/fix/docs/style/refactor/test/chore(scope): short description (max 72 chars)
#
# Why is this change needed? (optional body)
#
# Closes/Fixes: #issue-number (optional footer)
```
