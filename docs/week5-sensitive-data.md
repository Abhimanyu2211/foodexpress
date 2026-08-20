# Week 5 – Sensitive Information Committed Accidentally

## Overview

Simran (Payment Gateway module) accidentally commits a configuration file containing API keys and database credentials. The mistake is discovered during code review. The sensitive data is immediately removed, the file is added to `.gitignore`, and proper secret management practices are enforced.

---

## What Simran Accidentally Committed

File: `config/payment-config.properties`

```properties
# DANGER: This was accidentally committed!
# This file contains sensitive credentials - NEVER commit this!

razorpay.key.id=rzp_live_AbCdEfGhIjKlMn
razorpay.key.secret=XyZ123AbCdEfGhIjKlMnOpQrStUvWxYz

db.host=prod-db.foodexpress.internal
db.username=foodexpress_admin
db.password=Sup3rS3cur3P@ssw0rd!

jwt.secret=mySecretJWTKey1234567890foodexpress2024

smtp.password=EmailP@ssword123
aws.access.key=AKIAIOSFODNN7EXAMPLE
aws.secret.key=wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY
```

---

## How The Mistake Was Caught

During Arjun's (Bug Fixes & Integration) code review of Simran's Pull Request, he spotted the committed credentials file and immediately flagged it.

---

## Immediate Response Steps

```bash
# Step 1: Remove the file from Git tracking (but keep locally)
git rm --cached config/payment-config.properties

# Step 2: Add to .gitignore to prevent future accidents
echo "config/payment-config.properties" >> .gitignore
echo "config/secrets.properties" >> .gitignore
echo "*.credentials" >> .gitignore

# Step 3: Commit the removal
git add .gitignore
git commit -m "security: remove accidentally committed payment credentials from tracking"

# Step 4: Push the fix
git push origin payment-feature

# Step 5: CRITICAL – Rotate/invalidate all exposed credentials immediately!
# (Done by DevOps team outside Git)
```

> ⚠️ **IMPORTANT:** Even after removing the file, it exists in Git history! 
> For complete removal from history, use `git filter-branch` or BFG Repo Cleaner.

---

## Discussion Questions & Answers

### Q1. Why is committing sensitive information dangerous?

**Answer:**  
Committing sensitive information (API keys, passwords, database credentials) to a Git repository is extremely dangerous because:

1. **Permanent History:** Git stores every commit forever. Even if the file is deleted in a later commit, the credentials remain accessible in the Git history. Anyone with repository access (or access to a public GitHub repo) can retrieve them using `git log` or `git show`.

2. **Public Exposure:** If the repository is public (or becomes public), the credentials are immediately exposed to the entire internet, including malicious bots that scan GitHub for secrets.

3. **Supply Chain Risk:** Stolen API keys can be used to make unauthorized API calls (e.g., sending thousands of SMS messages via Twilio, running up cloud bills on AWS).

4. **Database Breach:** Exposed database credentials give attackers direct access to all customer data – orders, payment info, personal details.

5. **Cascading Impact:** A single leaked secret can lead to a full system compromise.

---

### Q2. How could this mistake affect the project?

**Answer:**  
The potential consequences are severe:

| Impact | Description |
|--------|-------------|
| **Financial Loss** | Razorpay API misuse could result in unauthorized transactions |
| **Data Breach** | Database credentials exposure means all user data is at risk |
| **Legal Liability** | GDPR/data protection law violations due to inadequate security |
| **Reputational Damage** | Loss of customer trust if a breach is discovered |
| **Service Disruption** | Attackers could abuse API keys to exhaust rate limits |
| **Account Suspension** | Razorpay/AWS may suspend the account due to policy violations |

---

### Q3. What precautions should developers take before committing code?

**Answer:**  
**Prevention is better than cure.** The following precautions prevent accidental secret commits:

#### 1. Use `.gitignore` for Sensitive Files
```bash
# Always add these to .gitignore before creating them:
*.env
*.properties  # or be specific: config/secrets.properties
credentials.json
api-keys.txt
```

#### 2. Use Environment Variables (Not Files)
```java
// ✅ Correct – load from environment
String apiKey = System.getenv("RAZORPAY_KEY_ID");

// ❌ Wrong – hardcoded
String apiKey = "rzp_live_AbCdEfGhIjKlMn";
```

#### 3. Use a Secrets Manager
- **HashiCorp Vault** for production secrets
- **GitHub Secrets** for CI/CD pipelines
- **AWS Secrets Manager** / **Azure Key Vault** for cloud deployments

#### 4. Pre-commit Hooks (Automated Scanning)
```bash
# Install git-secrets or gitleaks
brew install git-secrets
git secrets --install
git secrets --register-aws  # Scans for AWS credentials
```

#### 5. Provide a Template File Instead
```bash
# Commit a safe template:
config/payment-config.properties.template  ✅

# .gitignore the actual file:
config/payment-config.properties           ❌ (never commit)
```

#### 6. Review Before Every Commit
```bash
# Always check what you're committing:
git diff --staged
git status
```
