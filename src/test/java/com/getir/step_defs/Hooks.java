package com.getir.step_defs;

import com.getir.utils.App;
import com.getir.utils.Device;
import com.getir.utils.Driver;
import com.getir.utils.MobileUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.time.Duration;

import static com.getir.utils.App.Getir;
import static com.getir.utils.Device.Pixel_3;
import static com.getir.utils.Driver.*;
import static com.getir.utils.MobileUtils.*;

public class Hooks {

    @Before
    public void setUp(){
        openApp(Pixel_3, Getir);
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @After
    public void tearDown(Scenario scenario){

        if (scenario.isFailed()){
            byte[] screenshot = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"image/png",scenario.getName());
        }
      closeApp();
    }
}
