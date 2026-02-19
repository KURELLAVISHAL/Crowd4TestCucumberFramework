package stepDefinations;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utility.BaseClass;

public class Hooks {

    BaseClass baseClass=new BaseClass();

    @Before
    public void beforeMethod()
    {
        baseClass.init();
    }

    @After
    public void afterMethod()
    {
        BaseClass.driver.quit();
    }
}
