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

public class CoursePage {

    private AppiumDriver driver;
    private Properties config;
    WebDriverWait wait;

    public CoursePage(AppiumDriver driver, Properties config) {
        this.driver = driver;
        this.config = config;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //log in as admin again go to courses to verify if my course was added

    By createdCourseItem = By.xpath("//android.view.View[contains(@content-desc,'Zine Mobile Auto')]");
    By deleteCourseButton = By.xpath("//android.widget.Button[@content-desc=\"Delete\"]");
    By confirmDeleteButton= By.xpath("//android.widget.Button[@content-desc=\"Delete\"]");


    private WebElement getElement(By nativeLocator) {
        String execType = config.getProperty("executionType").trim();
        if (execType.equalsIgnoreCase("nativeApp")) {
            return wait.until(ExpectedConditions.elementToBeClickable(nativeLocator));
        } else {throw new RuntimeException("Unsupported executionType: " + execType);
        }
    }


    public void scrollToCourse(String courseTitle) {
        // Scroll inside a ScrollView until the course with matching content-desc is visible
        driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\"))" +
                                ".scrollIntoView(new UiSelector().descriptionContains(\"" + courseTitle + "\"))"
                ));
    }
//    public void scrollToCourse(String courseTitle) {
//        driver.findElement(AppiumBy.androidUIAutomator(
//                "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\"))" +
//                        ".scrollIntoView(new UiSelector().descriptionContains(\"" + courseTitle + "\"))"
//        ));
//    }

    public void verifyCourseIsPresent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(createdCourseItem));

        getElement(createdCourseItem).isSelected();
        getElement(createdCourseItem).click();
    }

    public void deleteCourseItem() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteCourseButton)).isDisplayed();
        getElement(deleteCourseButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmDeleteButton)).isDisplayed();
        getElement(confirmDeleteButton).click();
    }
}