package hooks;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import utilities.DriverManager;
public class Hooks {
@Before public void setup(){DriverManager.initializeDriver();}
@After public void tearDown(){DriverManager.quitDriver();}
}