package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By signupLoginButton = By.xpath("//a[contains(text(), 'Signup / Login')]");
    By productsButton = By.xpath("//a[contains(text(), 'Products')]");
    By emailField = By.cssSelector("input[data-qa='login-email']");
    By passwordField = By.cssSelector("input[data-qa='login-password']");
    By loginButton = By.cssSelector("button[data-qa='login-button']");
    By logoutButton = By.xpath("//a[contains(text(), 'Logout')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginButton).click();
    }

    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void clickProducts() {
        driver.findElement(productsButton).click();
    }

    public boolean isLogoutButtonVisible() {
        try {
            return driver.findElement(logoutButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}