package tests;

import baotang.driver.DriverFactory;
import baotang.pages.XemBanDo_Page;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class XemBanDo {

    WebDriver driver ;
    XemBanDo_Page xembandoPage ;

    @BeforeMethod
    public void setup(){
        driver = DriverFactory.createDriver();
        xembandoPage = new XemBanDo_Page(driver);
    }
//TC_001
    @Test
    public void testcase1(){
        XemBanDo_Form.checkMapDisplayed(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_002
    @Test
    public void testcase2(){
        XemBanDo_Form.checkOpenGoogleMaps(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_003
    @Test
    public void testcase3(){
        XemBanDo_Form.checkShortcutPopupDisplay(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_004
    @Test
    public void testcase4(){
        XemBanDo_Form.checkShortcutPopupClose(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_005
    @Test
    public void testcase5(){
        XemBanDo_Form.checkMapDataPopup(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_006
    @Test
    public void testcase6(){
        XemBanDo_Form.checkCloseMapDataPopup(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_007
    @Test
    public void testcase7(){
        XemBanDo_Form.checkDieuKhoanLink(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_008
    @Test
    public void testcase8(){
        XemBanDo_Form.checkReportMapError(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_009
    @Test
    public void testcase9(){
        XemBanDo_Form.moveMapWithKey(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/",
                Keys.ARROW_UP
        );
    }

    //TC_010
    @Test
    public void testcase10(){
        XemBanDo_Form.moveMapWithKey(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/",
                Keys.ARROW_DOWN
        );
    }

    //TC_011
    @Test
    public void testcase11(){
        XemBanDo_Form.moveMapWithKey(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/",
                Keys.ARROW_LEFT
        );
    }

    //TC_012
    @Test
    public void testcase12(){
        XemBanDo_Form.moveMapWithKey(
                driver,
                xembandoPage,
                "https://dnfam-website.vr360.com.vn/",
                Keys.ARROW_RIGHT
        );
    }

    @AfterMethod
    public void teardown(){

        driver.quit();

    }
}
