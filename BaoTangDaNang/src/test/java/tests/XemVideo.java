package tests;

import baotang.driver.DriverFactory;
import baotang.pages.XemThongTin_Page;
import baotang.pages.XemVideo_Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class XemVideo {

    WebDriver driver;
    XemVideo_Page videoPage;

    @BeforeMethod
    public void setup(){

        driver = DriverFactory.createDriver();

        videoPage = new XemVideo_Page(driver);
    }
//TC_001
    @Test
    public void testCase1(){

        XemVideo_Form.checkVideoUI(driver, videoPage, "https://dnfam-website.vr360.com.vn/");
    }

//TC_002
    @Test
    public void testCase2() {

        XemVideo_Form.checkVideoChange(driver, videoPage, "https://dnfam-website.vr360.com.vn/"
        );
    }

    //TC_003
    @Test(dataProvider = "case3")
    public void testCase3(String url, By locator){
        XemVideo_Form.checkVideoList(driver, videoPage, url, locator);
    }
    @DataProvider(name="case3")
    public Object[][] case3(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/video", XemVideo_Page.videoListBaiChoi },};
    }

    //TC_004
    @Test(dataProvider = "case4")
    public void testCase4(String url, By locator){
        XemVideo_Form.checkItemVideoUI(driver, videoPage, url,  locator);
    }
    @DataProvider(name="case4")
    public Object[][] case4(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu", XemVideo_Page.videoListMuseum},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/video", XemVideo_Page.videoListBaiChoi },};
    }

    //TC_005
    @Test(dataProvider = "case5")
    public void testCase5(String url){
        XemVideo_Form.checkVideoPopup(driver,videoPage, url,  videoPage.videoListMuseum);}
    @DataProvider(name="case5")
    public Object[][] case5(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},};
    }

    //TC_006
    @Test(dataProvider = "case6")
    public void testCase6(String url){
        XemVideo_Form.checkPauseVideo(driver,videoPage, url,  videoPage.videoListMuseum);}
    @DataProvider(name="case6")
    public Object[][] case6(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},};
    }

    @Test(dataProvider = "case7")
    public void testCase7(String url){
        XemVideo_Form.checkClosePopup(driver,videoPage, url,  videoPage.videoListMuseum);}
    @DataProvider(name="case7")
    public Object[][] case7(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},};
    }


    @Test(dataProvider = "case8")
    public void testCase8(String url){
        XemVideo_Form.checkClosePopupByOverlay(driver,videoPage, url,  videoPage.videoListMuseum);}
    @DataProvider(name="case8")
    public Object[][] case8(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/phim-tu-lieu"},};
    }

    @AfterMethod
    public void teardown(){
        driver.quit();

    }
}
