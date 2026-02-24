package com.smriti.automation.core.Base;

import com.smriti.automation.core.config.ConfigReader;
import com.smriti.automation.core.driver.DriverFactory;
import org.testng.annotations.*;

public class BaseTest {

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("") String browser) {

        DriverFactory.initDriver(browser);
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
    }
}
