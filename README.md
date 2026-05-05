# 📱 Mobile Site/mSite Framework

Enterprise-ready Appium + Java + Cucumber + TestNG automation framework
designed for Android (Hybrid/mSite) testing with advanced reporting and environment-driven execution.

---

## 🏗 Architecture Overview

This framework follows a clean layered architecture:

CI / Maven  
→ Cucumber BDD  
→ Step Definitions  
→ Page Object Model  
→ BasePage Utilities  
→ DriverManager (Appium)  
→ Android Device

---

## 🧱 Tech Stack

- Java
- Appium
- AndroidDriver
- Cucumber (BDD)
- TestNG
- Allure Reporting
- Extent Reports
- Maven
- Thread-safe Context Handling

---

## 📁 Project Structure

```
src
 ├── main
 │   ├── driver (DriverManager)
 │   ├── pages (BasePage + Page Classes)
 │   ├── utils (Config, Creds, Allure, Cleanup)
 │   └── constants
 │
 └── test
     ├── hooks
     ├── runner
     ├── stepDefinitions
     └── resources
         ├── config
         ├── credentials
         └── features
```

---

## 🧠 Design Principles

### ✔ Driver Management
- Centralized DriverManager
- AndroidDriver initialization
- Capability-driven configuration
- Local execution ready
- Easily extendable to Grid/Cloud

### ✔ Configuration Management
- Environment-based config loading
- Singleton ConfigLoader
- Runtime-driven credentials loading

### ✔ Page Object Model
- BasePage for reusable mobile gestures
- Swipe (W3C Actions)
- Scroll
- Tap (PointerInput)
- SafeClick fallback
- Window handling (Hybrid tabs)

### ✔ Reporting
- Allure
- Extent
- JSON / HTML / JUnit
- Failure screenshots
- Custom failure categorization
- Environment auto-capture (Device, OS)

---

## ⚙ Runtime Execution

Example:

```
mvn clean test \
-ea \
-DplatformName=Android \
-DdeviceName="14081JEC202036" \
-DexecutionMode=local \
-Denv=DEV \
-DcredsFilePath=src/test/resources/credentials/creds.properties \
-Dcucumber.filter.tags=@login
```

---

## 📊 Allure Report

After execution:

```
allure serve allure-results
```

Includes:
- Device Name
- OS Version
- Failure Screenshots
- Category Classification

---

## 📱 Mobile Capabilities

- Android Hybrid Testing
- UiAutomator2
- Auto Permissions
- Window Animation Disabled
- ChromeDriver support
- W3C Swipe & Tap gestures
- Multi-tab cleanup support

---

## 🧵 Parallel Execution Ready

Structure supports parallel scaling with:
- TestNG DataProvider
- Thread-safe Context
- Driver isolation per test

---

## 🚀 CI/CD Ready

Framework supports:

- Jenkins
- GitHub Actions
- Azure DevOps
- Dockerized Appium
- Selenium Grid
- BrowserStack / SauceLabs (Cloud Ready)

---

## 🏆 Enterprise Features

✔ Environment isolation  
✔ Capability-driven setup  
✔ Mobile gesture abstraction  
✔ Hybrid app handling  
✔ Centralized driver lifecycle  
✔ Failure diagnostics  
✔ Scalable architecture

---

**Architecture**

```
┌──────────────────────────────────────────────┐
│           CI / Maven Layer                  │
│ Runtime Params | Tags | Device | Env        │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│        Cucumber Feature Files (BDD)         │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│      Step Definitions (Business Layer)      │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│        Page Layer (Mobile POM)              │
│ LoginPage | HomePage | CartPage             │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│       BasePage (Gesture Abstraction)        │
│ Swipe | Tap | Scroll | SafeClick | Waits    │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│        DriverManager (Appium Layer)         │
│ Capabilities | UiAutomator2 | Local/Grid    │
└──────────────────────────────────────────────┘
                      │
                      ▼
┌──────────────────────────────────────────────┐
│        Android Device / Emulator            │
└──────────────────────────────────────────────┘
```

