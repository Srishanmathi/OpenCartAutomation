\# OpenCart Automation Testing Framework



\[!\[Selenium Automation Tests](https://github.com/Srishanmathi/OpenCartAutomation/actions/workflows/selenium-tests.yml/badge.svg?branch=main)](https://github.com/Srishanmathi/OpenCartAutomation/actions/workflows/selenium-tests.yml)



OpenCart Automation Testing Framework



A Selenium-based automation testing framework for the \[OpenCart Demo Website]https://tutorialsninja.com/demo/, built using Java, Selenium WebDriver, TestNG and Maven.



This project automates important e-commerce workflows using the PageObject Model (POM) design pattern, data-driven testing and reporting



Tech Stack


Technology                          Purpose



Java 21                             Programming language

Selenium WebDriver 4.49.0           Browser automation

TestNG 7.11.0                       Test execution and assertions

Maven                               Build and dependency management

Apache POI 5.4.1                    Excel test data handling

Extent Reports 5.1.2                Test reporting

Log4j2 2.25.2                       Logging

Git \& GitHub                        Version Control

GitHub Actions                      CI automation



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
* GitHub Actions workflow for automated test execution.



Project Structure 



OpenCartAutomation/

│

├── .github/

│   └── workflows/

│       └── selenium-tests.yml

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

│           ├── config.properties

│           └── log4j2.xml

│

├── testData/

│   └── Opencarttestdata.xlsx

│

├── screenshots/

├── reports/

├── pom.xml

└── testng.xml



Prerequisites



Make sure the following are installed:



* JDK 21
* Apache Maven 3.x
* Google Chrome
* Git



Configuration



Create a config.properties file inside:



src/test/resources/



Add your local configuration:



appURL=https://tutorialsninja.com/demo/

browser=chrome

username=YOUR\_USERNAME

password=YOUR\_PASSWORD



Replace the username and password with your own test credentials



Note: The config.properties file is excluded from Git using .gitignore. Do not upload credentials to GitHub.



How to Run the Tests



1.Clone the repository



git clone https://github.com/Srishanmathi/OpenCartAutomation.git



2\. Navigate to the project folder



cd OpenCartAutomation



3.Execute the TestNg suite using Maven



mvn clean test -Dsurefire.suiteXmlFiles=testng.xml


Test Cases



Test Class                           Test Scenario

TC\_001HomePage                       Homepage verification

TC\_002RegisterPage                   User registration

TC\_003LoginPage                      Login validation

TC\_004SearchPage                     Product search

TC\_005AddToCart                      Add product to cart



Test Reports \& Screenshots



* Extent Reports are generated after test execution.
* TestNG execution results are available in the test-output/ directory.
* Screenshots are captured for relevant test scenarios and failures.



Check the generated report after execution:



test-output/ExtentReport.html



GitHub Actions - Continuous Integration



This project uses GitHub Actions to execute automated tests.



The workflow is configured to run when:



* Code is pushed to the main branch.
* A pull request is created for the main branch.
* The workflow is manually triggered using workflow\_dispatch.





The workflow runs on an Ubuntu environment with JDK 21 and executes the Maven TestNG suite.



Test credentials are configured using GitHub Secrets.



Author 



Srishanmathi K



GitHub Profile: \[Srishanmathi](https://github.com/Srishanmathi)



Project Repository: \[OpenCartAutomation](https://github.com/Srishanmathi/OpenCartAutomation)

