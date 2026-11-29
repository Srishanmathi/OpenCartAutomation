
package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;

public class TC_001HomePage extends BaseClass {

    @Test
    public void verifyHomePage() {

        logger.info("***** Starting Homepage Test *****");

        HomePage hp = new HomePage(driver);

        logger.debug("Checking homepage title");

        String title = hp.getPageTitle();

        logger.info("Page title: " + title);

        Assert.assertEquals(title, "Your Store",
                "Homepage title verification failed");

        logger.info("Homepage title is correct");

        hp.clickMyAccount();

        logger.info("My Account menu clicked");

        logger.info("***** Homepage Test Completed *****");
    }

    @Test
    public void verifyIncorrectPageTitle() {

        logger.info("***** Starting Page Title Negative Test *****");

        String actualTitle = driver.getTitle();

        logger.info("Actual page title: " + actualTitle);

        // Verify that an incorrect title does not match the actual title
        Assert.assertNotEquals(actualTitle, "Invalid Title",
                "Negative title verification failed");

        logger.info("Incorrect page title validation successful");

        logger.info("***** Page Title Negative Test Completed *****");
    }

    @Test
    public void verifyIncorrectHeading() {

        logger.info("***** Starting Heading Negative Test *****");

        String actualTitle = driver.getTitle();

        logger.info("Actual page title: " + actualTitle);

        // Verify that the actual title is not equal to an incorrect heading
        Assert.assertNotEquals(actualTitle, "My Account",
                "Negative heading verification failed");

        logger.info("Incorrect heading validation successful");

        logger.info("***** Heading Negative Test Completed *****");
    }
}
