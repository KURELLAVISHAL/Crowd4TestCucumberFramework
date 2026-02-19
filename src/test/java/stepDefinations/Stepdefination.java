package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LandingPage;
import pages.LoginPage;
import utility.BaseClass;

public class Stepdefination {

    LandingPage landingPage=new LandingPage(BaseClass.driver);
    LoginPage loginPage=new LoginPage(BaseClass.driver);

    @Given("user is on crowd4Test application")
    public void user_is_on_crowd4test_application() {

    }
    @When("user clicks on login button in the header")
    public void user_clicks_on_login_button_in_the_header() {
        landingPage.clickLoginButton();
    }
    @Then("user enters username and password")
    public void user_enters_username_and_password() {
        loginPage.enterUsername();
        loginPage.enterPassword();
    }
    @Then("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickLoginButton();
    }
}
