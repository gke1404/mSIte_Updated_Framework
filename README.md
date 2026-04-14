# 📱 **Mobile Framework**

Enterprise-ready Appium + Java + Cucumber + TestNG automation framework
designed for Android (Hybrid/mSite) testing with advanced reporting and environment-driven execution.

---

## 🏗 Architecture Overview

This framework follows the repository's actual execution structure:

Maven / TestNG Runner  
→ Cucumber Feature Files  
→ Step Definitions  
→ Hooks / TestContext  
→ Page Object Model  
→ BasePage Utilities  
→ DriverManager  
→ Appium Server  
→ Android / iOS Device  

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

## 🚀 Execution – Runtime Parameters

### 📱 Android Device

```bash
mvn clean test
-ea
-DcredsFilePath="src/test/resources/credentials/creds.properties"
-DdeviceName=deviceName
-DexecutionMode=local
-DplatformName=Android
-Denv=PROD
-DthreadCount=1
-Dcucumber.filter.tags=tags
```

---

### 🍎 iOS Device

```bash
mvn clean test
-ea
-DcredsFilePath="src/test/resources/credentials/creds.properties"
-DdeviceName=deviceName
-DdeviceUDID=deviceUDID
-DexecutionMode=local
-DplatformName=iOS
-Denv=PROD
-DthreadCount=1
-Dcucumber.filter.tags=tags
```


### ✔ Reporting
- Allure
- Extent
- JSON / HTML / JUnit
- Failure screenshots
- Custom failure categorization
- Environment auto-capture (Device, OS)

---

## 📊 Allure Report

After execution:

```
allure serve target/allure-results
```

Includes:
- Device Name
- OS Version
- Failure Screenshots
- Category Classification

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

**Framework Architecture**

```text
┌────────────────────────────────────────────────────────────┐
│                  Maven / TestNG Runner                    │
│  mvn clean test | tags | env | platform | device inputs   │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                Cucumber Feature Files Layer               │
│   login.feature | cart.feature | checkout.feature etc.    │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                Step Definitions Layer                     │
│  LoginSteps | CartPageSteps | CheckoutSteps | PLP | PDP   │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│              Hooks + TestContext Management               │
│ setup | teardown | screenshots | config | creds | reports │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                   Page Object Layer                       │
│ LoginPage | HomePage | AccountPage | CartPage | Wishlist  │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                   BasePage Utility Layer                  │
│ waits | safeClick | scroll | sendKeys | gestures | checks │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                  DriverManager Layer                      │
│ AndroidDriver / IOSDriver | capabilities | session setup  │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                     Appium Server                         │
│                    http://localhost:4723                  │
└──────────────────────────────┬─────────────────────────────┘
                               │
                               ▼
┌────────────────────────────────────────────────────────────┐
│                Mobile Device / Application                │
│      Android (UiAutomator2) / iOS (XCUITest) sessions     │
└────────────────────────────────────────────────────────────┘
```

**High-Level Framework Flow**

1. `TestRunner` starts Cucumber execution from Maven/TestNG.
2. Feature files map scenarios to step definition methods.
3. Hooks initialize `ConfigLoader`, `CredsLoader`, `TestContext`, and driver setup.
4. Step definitions call page objects for business actions.
5. Page objects inherit shared actions from `BasePage`.
6. `DriverManager` creates Android or iOS Appium sessions.
7. Reports, screenshots, and teardown are handled after scenario execution.
