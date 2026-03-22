package tests;

import baotang.driver.DriverFactory;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import baotang.pages.TimKiem_Page;

public class TimKiem {

    WebDriver driver ;
    TimKiem_Page timKiemPage ;

    @BeforeMethod
    public void setup(){

        driver = DriverFactory.createDriver();

        timKiemPage = new TimKiem_Page(driver);
    }

    @Test
    public void testcase1(){
        TimKiem_Form.checkSearchValid(driver, timKiemPage, "https://dnfam-website.vr360.com.vn/", "di sản văn hóa");
    }

    @Test
    public void testcase2(){
        TimKiem_Form.checkClickSearchResult(driver, timKiemPage, "https://dnfam-website.vr360.com.vn/", "di sản văn hóa");

    }

    @Test
    public void testcase3(){
        TimKiem_Form.checkSearchInvalid(driver, timKiemPage, "https://dnfam-website.vr360.com.vn/", "vr360");

    }
    @Test
    public void testcase4(){
        TimKiem_Form.checkSearchEmptyKeyword(driver, timKiemPage, "https://dnfam-website.vr360.com.vn/");
    }
    @Test
    public void testcase5(){
        TimKiem_Form.checkScrollSearchResult(driver, timKiemPage, "https://dnfam-website.vr360.com.vn/", "triển lãm");
    }

    @Test
    public void testcase6(){
        TimKiem_Form.checkSearchValid(driver, timKiemPage,
                "https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu", "giá vé");
    }

    //TC_007, TC_008, TC_010
    @Test(dataProvider = "caseSwipeSlider")
    public void testSwipeSlider(String url, String keyword){
        TimKiem_Form.checkSearchValid(driver,timKiemPage, url,keyword);
    }
    @DataProvider(name="caseSwipeSlider")
    public Object[][] caseSwipeSlider(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat", "giá vé"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu", "Ngọc huệ"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu", "tk trò"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay", "phim bài chòi"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat", "thẻ bài"},
        };
    }

    @AfterMethod
    public void teardown(){
        driver.quit();

    }
}