package context;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.Scenario;
import pages.LoginPage;
import utils.ConfigLoader;
import utils.CredsLoader;

public class TestContext {

    public AppiumDriver driver;
    public Scenario scenario;
    public ConfigLoader configLoader;
    public CredsLoader credsLoader;

    public LoginPage loginPage;
}