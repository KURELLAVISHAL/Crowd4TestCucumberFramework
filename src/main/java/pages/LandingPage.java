package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.BaseClass;

import java.util.ArrayList;

public class LandingPage extends BaseClass {

    @FindBy(linkText ="Login")
    public WebElement loginButton;

    @FindBy(linkText ="About")
    public WebElement aboutLink;

    public LandingPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void clickLoginButton()
    {
        loginButton.click();
        ArrayList<String> allwindows=new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(allwindows.get(1));
    }

    public void clickAboutLink()
    {
        aboutLink.click();
    }

}
