package hooks;

import base.BasePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import util.BrowserSetup;
import util.LoadProp;

public class Hook extends BasePage {

    @Before
    public void setup() {

        if (driver == null &&
                !LoadProp.getProperty("Browser").equalsIgnoreCase("api")) {

            BrowserSetup.selectBrowser();
            driver.manage().window().maximize();
        }
    }

    @After
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}