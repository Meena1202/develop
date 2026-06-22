package stepdefinitions;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.LoginPage;
import utilities.*;
public class LoginSteps {
LoginPage loginPage;
Config config=JsonReader.getConfig();
@Given("User launches application")
public void launch(){
    DriverManager.getDriver().get(config.getUrl());
}
@When("User enters valid credentials")
public void login(){
loginPage=new LoginPage(DriverManager.getDriver());
loginPage.enterUsername(config.getUsername());
loginPage.enterPassword(config.getPassword());
loginPage.clickLogin();
}
@Then("User should login successfully")
public void verify(){
    Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("inventory"));}
}