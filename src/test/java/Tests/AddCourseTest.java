package Tests;

import Base.BaseTest;
import Pages.AdminPage;
import Pages.CoursePage;
import Pages.LoginPage;
import Utilities.ScreenshotUtils;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Properties;


public class AddCourseTest extends BaseTest {
    private AdminPage adminPage;
    private LoginPage loginPage;


    @BeforeMethod
    public void loginBeforeEachTest() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver, config);
        }
        // Use loginPage and config initialized in BaseTest
        loginPage = new LoginPage(driver, config);
        adminPage = loginPage.loginWithValidCredentials(
                config.getProperty("email"),
                config.getProperty("password")
        );

        adminPage = new AdminPage(driver, config);
    }

    @Test
    public void createNewCourse () throws InterruptedException {
//    This method use admin panel to create new course
        adminPage.verifyLoginAsAdmin();
        Thread.sleep(2000);
        adminPage.clickAdminMenuButton();
        ScreenshotUtils.captureScreenshot(driver, "Admin Menu Clicked");
        adminPage.selectAdminPanelOption();
        ScreenshotUtils.captureScreenshot(driver, "Admin Panel Clicked");
        adminPage.verifyAdminDashboardIsDisplayed();
        ScreenshotUtils.captureScreenshot(driver, "Admin Dashboard Displayed");
        adminPage.clickManageCoursesButton();
        ScreenshotUtils.captureScreenshot(driver, "Manage Course Clicked");
        adminPage.verifyManageCoursesPage();
        ScreenshotUtils.captureScreenshot(driver, "Manage Course Heading Displayed ");
        adminPage.clickCreateCourse();
        ScreenshotUtils.captureScreenshot(driver, "Create Course Clicked");
        adminPage.enterCourseTitle();
        ScreenshotUtils.captureScreenshot(driver, "Course Name Entered");
        adminPage.enterCourseDescription();
        ScreenshotUtils.captureScreenshot(driver, "Course Description Entered");
        adminPage.enterCourseDuration();
        ScreenshotUtils.captureScreenshot(driver, "Course Duration Entered");
        adminPage.clickCourseLevel();
        ScreenshotUtils.captureScreenshot(driver, "Course Level Clicked");
        adminPage.selectCourseLevelOption();
        ScreenshotUtils.captureScreenshot(driver, "Course Level Selected");
        adminPage.enterCoursePrice();
        ScreenshotUtils.captureScreenshot(driver, "Course Price Entered");
        adminPage.clickCreateCourseButton();
        ScreenshotUtils.captureScreenshot(driver, "Create CourseButton Clicked");
        adminPage.logoutOfTheApplication();
        ScreenshotUtils.captureScreenshot(driver, "Admin Logout Clicked");
    }

    @Test(dependsOnMethods = "createNewCourse")
    public void quitDriver() {
        //This method is responsible for cleaning up after the test execution. It quits the driver session.
        super.tearDown();
    }
}