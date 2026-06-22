package utilities;
import org.openqa.selenium.WebDriver;
public class WebDriverActions {
WebDriver driver;
public WebDriverActions(WebDriver driver){this.driver=driver;}
public void navigateTo(String url){driver.get(url);}
public String getTitle(){return driver.getTitle();}
public String getCurrentUrl(){return driver.getCurrentUrl();}
public String getPageSource(){return driver.getPageSource();}
public void refreshPage(){driver.navigate().refresh();}
public void closeBrowser(){driver.close();}
public void quitBrowser(){driver.quit();}
}