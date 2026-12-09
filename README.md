# General Store Mobile App Automation (POM)

End-to-end UI tests for the **General Store** Android sample app, written in Java with **Appium**, **TestNG** and the **Page Object Model**.

The tests cover the main shopping flow:

1. Fill in the customer form (country, name, gender) and tap **Let's Shop**.
2. Scroll the product list to **Jordan 6 Rings** and add it to the cart.
3. Open the cart, long-press the terms link, close the dialog, tick the email checkbox and proceed to purchase.

## Tech stack

| Tool | Version |
| --- | --- |
| Java | 17 |
| Appium java-client | 9.0.0 (UiAutomator2) |
| Selenium | 4.14.1 |
| TestNG | 7.8.0 |
| Build | Maven |

## Project structure

```
src/
├── main/
│   ├── java/
│   │   ├── FormPage.java          # Page object: customer details form
│   │   ├── ProductPage.java       # Page object: product list
│   │   ├── CartPage.java          # Page object: cart and checkout
│   │   └── Utilities/
│   │       └── AndroidActions.java  # Shared gestures (scroll, long press)
│   └── resources/
│       ├── General-Store.apk      # App under test
│       └── chromedriver.exe       # Chromedriver for hybrid/web views
└── test/java/
    ├── BaseTest.java              # Appium session setup/teardown, failure screenshot
    ├── FormPageTest.java
    ├── ProductPageTest.java
    └── CartPageTest.java
testng.xml                         # Full suite (all three test classes)
smoke.xml                          # Only tests in the "smoke" group
.github/workflows/maven.yml        # GitHub Actions workflow
```

Each page object extends `AndroidActions`, so all pages can use the shared gestures. Each test extends `BaseTest`, which starts a new Appium session before every test method and quits it afterwards.

## Prerequisites

- JDK 17 and Maven
- Node.js and Appium 2 with the UiAutomator2 driver:
  ```bash
  npm install -g appium
  appium driver install uiautomator2
  ```
- Android SDK (`adb` on your `PATH`, `ANDROID_HOME` set)
- An Android emulator or a real device connected over `adb`

## Configuration

Device and app settings are in [`BaseTest.java`](src/test/java/BaseTest.java). Change these before running:

- **Device name**: `options.setDeviceName("Pixel 6 Pro 2")`. Use the name of your emulator or device (`adb devices`).
- **APK path**: `options.setApp(...)` is set to an absolute Windows path. Point it to `src/main/resources/General-Store.apk` on your machine.
- **Chromedriver path**: the `chromedriverExecutable` capability. It is only needed for web views.
- **Appium server URL**: `http://127.0.0.1:4723`.

## Running the tests

1. Start the emulator, or connect a device, and check that it shows up in `adb devices`.
2. Start the Appium server:
   ```bash
   appium
   ```
3. Run the tests:

   ```bash
   # All test classes
   mvn clean test

   # Full TestNG suite
   mvn clean test -Dsurefire.suiteXmlFiles=testng.xml

   # Smoke group only (FormPageTest and CartPageTest)
   mvn clean test -Dsurefire.suiteXmlFiles=smoke.xml
   ```

When a test fails, `BaseTest` saves a screenshot to `./image.png`. Each new failure overwrites the previous screenshot.

## Continuous integration

[`.github/workflows/maven.yml`](.github/workflows/maven.yml) runs on pushes to `master` and on manual dispatch. It installs the Android SDK, starts Appium and an emulator, and then runs `mvn clean test`.
