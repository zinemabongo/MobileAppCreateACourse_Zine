package Pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Properties;



public class AdminPage {

    private AppiumDriver driver;
    private Properties config;
    WebDriverWait wait;

    public AdminPage(AppiumDriver driver, Properties config) {
        this.driver = driver;
        this.config = config;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    private By welcomeMessageNative = By.xpath("//android.view.View[@content-desc=\"Admin Dashboard\"]");
    private By adminBurgerMenuNative = By.xpath("//android.widget.Button");
    private By adminPanelOptionNative = By.xpath("//android.widget.Button[@content-desc= \"Admin Panel\"]");
    private By adminDashboardNative = By.xpath("//android.view.View[@content-desc=\"Admin Dashboard\"]");
    private By manageCoursesButtonNative = By.xpath("//android.view.View[@content-desc=\"Manage Courses\"]");
    private By manageCoursesHeadingNative = By.xpath("//android.view.View[@content-desc=\"Manage Courses\"]");
    private By createCourseTabNative = By.xpath("//android.widget.Button[@content-desc=\"+ Create New Course\"]"); //android.widget.Button[@content-desc="+ Create New Course"]
    private By courseTitleNative = By.xpath("(//android.widget.EditText)[1]");
    private By courseDescriptionNative = By.xpath("(//android.widget.EditText)[2]");
    private By courseDurationNative = By.xpath("(//android.widget.EditText)[3]");
    private By courseLevelNative = By.xpath("//*[contains(@text,'Beginner') or contains(@content-desc,'Beginner')]");
    private By courseLevelSelectionNative = AppiumBy.accessibilityId("Intermediate");
    private By coursePriceNative = By.xpath("(//android.widget.EditText)[4]");
    private By createCourseButtonNative = By.xpath("//android.widget.Button[@content-desc=\"Create Course\"]");
    private By courseBurgerMenu = By.xpath("//android.view.View[@bounds='[42,108][152,218]']");
    private By logoutButtonNative = By.xpath("//android.widget.Button[@content-desc='Logout']");
    private By loginScreenNative = By.xpath("//android.view.View[@content-desc='Login']");
    private By manageCourseTitle = By.xpath("//android.view.View[@content-desc=\"Manage Courses\"]");


    private WebElement getElement(By nativeLocator) {
        String execType = config.getProperty("executionType").trim();
        if (execType.equalsIgnoreCase("nativeApp")) {
            return wait.until(ExpectedConditions.elementToBeClickable(nativeLocator));
        } else {throw new RuntimeException("Unsupported executionType: " + execType);
        }
    }


    public void verifyLoginAsAdmin() {
        getElement(welcomeMessageNative). isDisplayed();
    }
    public void clickAdminMenuButton() {
        getElement(adminBurgerMenuNative).click();
        System.out.println(driver.getPageSource());
    }

    public void selectAdminPanelOption() {
        // Scroll until Admin Panel is visible
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().description(\"Admin Panel\"))"
        ));
        // Now click using your stored locator
        getElement(adminPanelOptionNative).click();
    }

    public void verifyAdminDashboardIsDisplayed() {
        getElement(adminDashboardNative).isDisplayed();
    }
    public void clickManageCoursesButton() {
        getElement(manageCoursesButtonNative).click();
    }
    public void verifyManageCoursesPage() {
        getElement(manageCoursesHeadingNative).isDisplayed();
    }
    public void clickCreateCourse() {
        getElement(createCourseTabNative).click();
    }
    public void enterCourseTitle() {
        System.out.println(driver.getPageSource());
        getElement(courseTitleNative).click();
        getElement(courseTitleNative).sendKeys("Zine Mobile Auto");
    }
    public void enterCourseDescription() {
        System.out.println(driver.getPageSource());
        getElement(courseDescriptionNative).click();
        getElement(courseDescriptionNative).sendKeys("Learn basics of Mobile Test Automation");
    }
    public void enterCourseDuration() {
        System.out.println(driver.getPageSource());
        getElement(courseDurationNative).click();
        getElement(courseDurationNative).sendKeys("2 Months");
    }

    public void clickCourseLevel() {
        System.out.println(driver.getPageSource());
        getElement(courseLevelNative).click();
    }

    public void selectCourseLevelOption() {
        System.out.println(driver.getPageSource());
        getElement(courseLevelSelectionNative).click();
    }

    public void enterCoursePrice() {
        System.out.println(driver.getPageSource());
        getElement(coursePriceNative).click();
        getElement(coursePriceNative).clear();
        getElement(coursePriceNative).sendKeys("500");
}
    public void clickCreateCourseButton() {
        getElement(createCourseButtonNative).click();
    }

    public void logoutOfTheApplication() {
        WebElement menuBar = wait.until(ExpectedConditions.elementToBeClickable(courseBurgerMenu));
        menuBar.click();

        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutButtonNative));
        logoutBtn.click();

    }

    // ✅ New convenience method
    public CoursePage navigateToAdminPanel () {
        verifyLoginAsAdmin();
        clickAdminMenuButton();
        selectAdminPanelOption();
        clickManageCoursesButton();
        verifyManageCoursesPage();

        // Once login succeeds, return the next page object
        return new CoursePage(driver, config);
    }
}