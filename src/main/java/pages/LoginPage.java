package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    @FindBy(id="uname")
    public WebElement username;

    @FindBy(id="pwd")
    public WebElement password;

    @FindBy(id="login_submit_btn")
    public WebElement loginButton;

    public LoginPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void enterUsername()
    {
        username.sendKeys("testUser");
    }

    public void enterPassword()
    {
        password.sendKeys("testPassword");
    }

    public void clickLoginButton()
    {
        loginButton.click();
    }

}
