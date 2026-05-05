# LabCorp Job Listings Automated Tests

This project is designed for automated testing of job listings on LabCorp's website using Selenium and SpecFlow. It follows the Page Object Model (POM) design pattern and utilizes Gherkin syntax for defining test scenarios.

## Project Structure

```
labcorp-job-listings-tests
├── Features
│   └── JobListings.feature        # Gherkin scenarios for job listings
├── StepDefinitions
│   └── JobListingsSteps.cs        # Step definitions for the scenarios
├── Pages
│   └── JobListingsPage.cs         # Page object model for job listings
├── Hooks
│   └── TestHooks.cs               # Hooks for test setup and teardown
├── Drivers
│   └── WebDriverFactory.cs        # WebDriver management
├── appsettings.json               # Configuration settings
├── labcorp-job-listings-tests.csproj # Project file
└── README.md                      # Project documentation
```

## Setup Instructions

1. **Clone the Repository**
   Clone this repository to your local machine using:
   ```
   git clone <repository-url>
   ```

2. **Install Dependencies**
   Navigate to the project directory and restore the NuGet packages:
   ```
   dotnet restore
   ```

3. **Configuration**
   Update the `appsettings.json` file with the necessary configuration settings, such as the base URL for LabCorp's website.

4. **Running Tests**
   To run the tests, use the following command:
   ```
   dotnet test
   ```

## Usage Guidelines

- The `Features/JobListings.feature` file contains the scenarios that will be executed.
- The `StepDefinitions/JobListingsSteps.cs` file contains the implementation of the steps defined in the feature file.
- The `Pages/JobListingsPage.cs` file provides methods to interact with the job listings page.
- Hooks in `Hooks/TestHooks.cs` manage the setup and teardown of the WebDriver.
- The `Drivers/WebDriverFactory.cs` file handles the creation and configuration of the WebDriver instance.

For any issues or contributions, please open an issue or submit a pull request.