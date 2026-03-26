package Tests;

import Base.BaseTest;
import Pages.AdminPage;
import Pages.CoursePage;
import Pages.LoginPage;
import Utilities.ScreenshotUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CourseManagementTest extends BaseTest {
    private CoursePage coursePage;
    private AdminPage adminPage;
    private LoginPage loginPage;

    @BeforeClass
    public void loginAsAdminTest() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver, config);
        }
            adminPage = loginPage.loginWithValidCredentials("admin@gmail.com", "@12345678");

            adminPage = new AdminPage(driver, config);
            coursePage = adminPage.navigateToAdminPanel();

            // Verify course exists
            coursePage = new CoursePage(driver, config);
        }


        @Test
        public void verifyCourseIsListed () {
            coursePage.scrollToCourse("Zine Mobile Auto");
            coursePage.verifyCourseIsPresent();
            ScreenshotUtils.captureScreenshot(driver, "Zine Mobile Auto Course is Displayed");
        }

        @Test(dependsOnMethods = "verifyCourseIsListed")
        public void selectCourseToDelete () {
            coursePage.deleteCourseItem();
            ScreenshotUtils.captureScreenshot(driver, "Delete Course Item is Displayed");
    }

    @Test(dependsOnMethods = "selectCourseToDelete")
    public void quitDriver() {
        //This method is responsible for cleaning up after the test execution. It quits the driver session.
        super.tearDown();
    }
}