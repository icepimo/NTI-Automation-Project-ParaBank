# ParaBank Test Automation

UI test automation for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking application, built as part of the NTI software testing program using the Page Object Model.

## Tech Stack

| Tool | Version |
|---|---|
| Java | 11 or later |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.12.0 |
| WebDriverManager | 6.4.1 |
| Allure TestNG / Allure Maven | 2.35.3 / 2.15.2 |
| Build tool | Maven |

## Test Coverage

| Feature | Test class |
|---|---|
| Registration | `SignUpTest` |
| Login | `SignInTest` |
| Forgot login info | `ForgetLoginTest` |
| Open new account | `OpenNewAccountTest` |
| Accounts overview | `AccountOverviewTest` |
| Account details | `AccountDetailsTest` |
| Transaction details | `TransactionDetailsTest` |
| Transfer funds | `TransferFundsTest` |
| Bill pay | `BillPayTest` |
| Find transactions | `FindTransactionTest` |
| Request loan | `LoanTest` |
| Update profile | `UpdateProfileTest` |

## Project Structure

```
src
├── main/java/Pages    # Page objects (BasePage + one class per page)
└── test/java/Tests    # BaseTest (setup/teardown) + test classes
```

## Framework Features

- Page Object Model with `PageFactory`
- Data-driven tests using TestNG `@DataProvider`
- Screenshot on failure, saved to `target/screenshots` and attached to Allure
- Allure environment info (browser, OS, Java version)
- Ad domains blocked in Chrome to reduce flakiness

## Getting Started

### Prerequisites

- JDK 11+
- Maven
- Google Chrome

### Run the tests

```bash
git clone https://github.com/icepimo/NTI-Automation-Project-ParaBank.git
cd NTI-Automation-Project-ParaBank
mvn clean test
```

You can also run any test class directly from IntelliJ IDEA.

### View the Allure report

```bash
mvn allure:serve
```

## Test Data Note

Many tests log in with fixed usernames. ParaBank is a public demo whose data can be reset, so register these users again (or update the credentials in the tests) if logins fail.

## Observed Issues

These are noted in the registration tests and should be confirmed manually:

- First and last name accept special characters.
- Fields accept spaces only, including the password.
- Very weak passwords are accepted.
- Phone number accepts text, negative and very short values.
- SSN accepts text.
- A new Arabic or special-character username can be rejected as already existing.
