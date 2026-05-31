package pages;

import base.BasePage;
import util.LoadProp;

public class HomePage extends BasePage {

    public void openHomePage() {

        driver.get(
          LoadProp.getProperty("url")
        );
    }
}