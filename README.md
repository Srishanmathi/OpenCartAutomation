OpenCart Automation Testing Framework



A Selenium-based automation testing framework for the \[OpenCart Demo Website] https://tutorialsninja.com/demo/ built using Java, Selenium WebDriver, TestNG and Maven.



This project automates important e-commerce workflows using the Page Object Model (POM) design pattern, data-driven testing and reporting



Tech Stack

|Technology|Purpose|
|-|-|

|Java 21 |Programming Language|
|-|-|
|Selenium WebDriver 4.49.0|Browser Automation|
|TestNG 7.11.0|Test Execution and Assertions|
|Maven|Build and Dependency Management|
|Apache POI 5.4.1|Excel Test Data Handling|
|Extent Reports 5.1.2|Test Reporting|
|Log4j2 2.25.2|Logging|
|Git \& GitHub|Version Control|





Project Features



* Page Object Model (POM) architecture.
* Automated homepage verification.
* User registration testing.
* Login testing with multiple test data sets.
* Product search and advanced search testing.
* Add-to-cart functionality testing.
* Data-driven testing using Excel.
* Test execution using TestNG.
* Extent Reports integration.
* Log4j2 logging.
* Failure screenshot capture.



Project Structure



OpenCartAutomation/

│

├── src/

│   └── test/

│       ├── java/

│       │   ├── pageObject/

│       │   ├── testBase/

│       │   ├── testCase/

│       │   └── utilities/

│       │

│       └── resources/

│           ├── config.properties.example

│           └── log4j2.xml

│

├── testData/

│   └── Opencarttestdata.xlsx

│

├── screenshots/

├── reports/

├── pom.xml

├── testng.xml

├── grouping.xml

└── paralleltesting.xml



Note: The actutal config.properties files is maintained locally and excluded from Git using .gitignore.



Prerequisites



Make sure the following are installed:



* JDK 21
* Apache Maven 3.x
* Google Chrome
* Git



Configuration



* Navigate to src/test/resources/.
* Copy config.properties.example.
* Rename the copied file to config.properties.
* Update the configuration with your local test account details.



Example: 



appURL=https://tutorialsninja.com/demo/

browser=chrome

username=YOUR\_USERNAME

password=YOUR\_PASSWORD



Replace the username and password with your own test credentials



Note: The actual config.properties file is excluded from Git using .gitignore. Never upload real credentials to GitHub.



How to Run the Tests



1.Clone the repository



git clone https://github.com/Srishanmathi/OpenCartAutomation.git



2\. Navigate to the project folder



cd OpenCartAutomation



3.Execute the TestNg suite using Maven



mvn clean test -Dsurefire.suiteXmlFiles=testng.xml



Test Cases



|Test Class|Test Scenario|
|-|-|
|TC\_001HomePage|Homepage Verification|
|TC\_002RegisterPage|User Registration|
|TC\_003LoginPage|Login Validation|
|TC\_004SearchPage|Product Search|
|TC\_005AddToCart|Add Product to Cart|





Test Reports \& Screenshots



* Extent Reports are generated after test execution.
* TestNG execution results are available in the test-output/ directory.
* Screenshots are captured for relevant test scenarios and failures.



Generated Extent Report:



test-output/ExtentReport.html



Author



Srishanmathi K



GitHub Profile: \[Srishanmathi](https://github.com/Srishanmathi)



Project Repository: \[OpenCartAutomation](https://github.com/Srishanmathi/OpenCartAutomation)

