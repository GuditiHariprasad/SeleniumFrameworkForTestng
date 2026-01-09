package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Log;

public class LoginPage {
    private WebDriver driver;
    @FindBy(id="Email")
    WebElement usernameTextbox;

    @FindBy(id="Password")
    WebElement passwordTextbox;

    @FindBy(xpath="//button[text()=\"Log in\"]")
    WebElement loginButton;
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
//    private By usernameTextBox = By.id("Email");
//	private By passwordTextBox = By.id("Password");
//	private By loginButton = By.xpath("//button[text()=\"Log in\"]");

    public void enterUsername(String username)
    {
        usernameTextbox.clear();
        usernameTextbox.sendKeys(username);
//        driver.findElement(usernameTextBox).clear();
//        driver.findElement(usernameTextBox).sendKeys(userName);
    }
    public void enterPassword(String password)
    {
        passwordTextbox.clear();
        passwordTextbox.sendKeys(password);
//        driver.findElement(passwordTextBox).clear();
//        driver.findElement(passwordTextBox).sendKeys(password);
    }
    public void clickLogin() {
        Log.info("Clicking login button..");
        loginButton.click();
        //driver.findElement(loginButton).click();
    }
}
