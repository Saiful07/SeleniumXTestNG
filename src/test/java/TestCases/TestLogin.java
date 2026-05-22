package TestCases;

import Base.BaseClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestLogin {

    BaseClass base = new BaseClass();

    @BeforeTest
    public void launchBrowser() {
        base.launchChromeBrowse();
    }

    @Test
    public void verifyLoginFlow() throws InterruptedException {
        base.enterUsername();
        Thread.sleep(1500);
        base.enterPassword();
        Thread.sleep(1500);
        base.clickLoginButton();
        Thread.sleep(2000);
    }

    @AfterTest
    public void closeBrowser() {
        base.closeBrowser();
    }
}
