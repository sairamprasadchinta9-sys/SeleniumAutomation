package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By userNameTextBox = By.id("Email");
    private By passwordTextBox = By.id("Password");
    private By loginButton = By.xpath("//*[@class='button-1 login-button']");

    public LoginPage(WebDriver driver){
        this.driver =driver;
    }

    public void enterUserName(String userName) throws InterruptedException {
        driver.findElement(userNameTextBox).clear();
        Thread.sleep(3000);
        driver.findElement(userNameTextBox).sendKeys(userName);
    }
    public void enterPassword(String password){
        driver.findElement(passwordTextBox).clear();
        driver.findElement(passwordTextBox).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(loginButton).click();
    }
}
