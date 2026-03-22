package tests;

import baotang.driver.DriverFactory;
import baotang.pages.XemThongKe_Page;
import baotang.pages.XemThongTin_Page;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class XemThongKe {
    WebDriver driver;
    XemThongKe_Page xemthongkePage;

    @BeforeMethod
    public void setup(){

        driver = DriverFactory.createDriver();
        xemthongkePage = new XemThongKe_Page(driver);

    }
    //TC_001
    @Test
    public void testHienThiThongKeTruyCap(){

        XemThongKe_Form.checkThongKeHienThi(
                driver,
                xemthongkePage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_002
    @Test
    public void testTongLuotTruyCapTang(){

        XemThongKe_Form.checkTongLuotTruyCapTang(
                driver,
                xemthongkePage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_003
    @Test
    public void testReloadKhongTangLuotTruyCap(){

        XemThongKe_Form.checkReloadKhongTang(
                driver,
                xemthongkePage,
                "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_004
    @Test
    public void testTongLuotTruyCapNewTab(){

        XemThongKe_Form.checkTongLuotTruyCapNewTab(
                driver,
                xemthongkePage,
                "https://dnfam-website.vr360.com.vn/"
        );

    }

    //TC_005
    @Test
    public void testLuotTruyCapAnDanh() {

        XemThongKe_Form.checkTruyCapAnDanh(
                driver,
                xemthongkePage,
                "https://dnfam-website.vr360.com.vn/"
        );

    }
    @AfterMethod
    public void teardown(){

        driver.quit();

    }
}
