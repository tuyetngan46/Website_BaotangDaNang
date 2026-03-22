package tests;

import baotang.driver.DriverFactory;
import baotang.pages.HienVat_Page;
import baotang.pages.XemVideo_Page;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HienVat {
    WebDriver driver;
    HienVat_Page hienvatPage;

    @BeforeMethod
    public void setup(){
        driver = DriverFactory.createDriver();
        hienvatPage = new HienVat_Page(driver);
    }

    //TC_001
    @Test
    public void testHienVatUI(){
        HienVat_Form.checkHienVatUI(driver, hienvatPage,
                "https://dnfam-website.vr360.com.vn/", hienvatPage.hienVatSection);}

    //TC_002
    @Test
    public void testSliderButton(){
        HienVat_Form.checkSliderButton(driver, hienvatPage,
                "https://dnfam-website.vr360.com.vn/", hienvatPage.btnNextHome, hienvatPage.btnPrevHome);}

    //TC_003, TC_012,..
    @Test(dataProvider = "caseSwipeSlider")
    public void testSwipeSlider(String url){
        HienVat_Form.checkHienVatList(driver, hienvatPage, url);
    }
    @DataProvider(name="caseSwipeSlider")
    public Object[][] caseSwipeSlider(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    //TC_004
    @Test
    public void testHoverHienVat(){
        HienVat_Form.checkHoverHienVat(driver, hienvatPage,
                "https://dnfam-website.vr360.com.vn/");}

    //TC_005
    @Test(dataProvider = "caseHienVatList")
    public void HienVatList(String url){
        HienVat_Form.checkHienVatList(driver, hienvatPage, url);
    }
    @DataProvider(name="caseHienVatList")
    public Object[][] caseHienVatList(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    //TC_006
    @Test(dataProvider = "caseZoomImage")
    public void ZoomImage(String url){
        HienVat_Form.checkHienVatList(driver, hienvatPage, url);
    }
    @DataProvider(name="caseZoomImage")
    public Object[][] caseZoomImage(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    // TC_007
    @Test(dataProvider = "caseHienVatUI")
    public void HienVatUI(String url){
        HienVat_Form.checkHienVatUI(driver, hienvatPage, url,hienvatPage.hienVatSectionDetail);}
    @DataProvider(name="caseHienVatUI")
    public Object[][] caseHienVatUI(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    //TC_008
    @Test(dataProvider = "caseClickHienVat")
    public void testClickHienVat(String url){
        HienVat_Form.checkClickHienVat(driver, hienvatPage, url);
    }
    @DataProvider(name="caseClickHienVat")
    public Object[][] caseClickHienVat(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    //TC_009
    @Test(dataProvider = "caseClickHienVatImage")
    public void testClickHienVatImage(String url){
        HienVat_Form.checkClickHienVatimage(driver, hienvatPage, url);
    }
    @DataProvider(name="caseClickHienVatImage")
    public Object[][] caseClickHienVatImage(){
        return new Object[][]{ {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"}, };
    }

    //TC_010
    @Test(dataProvider = "caseClosePopup")
    public void testClosePopup(String url){
        HienVat_Form.checkClosePopup(driver, hienvatPage, url);
    }
    @DataProvider(name="caseClosePopup")
    public Object[][] caseClosePopup(){
        return new Object[][]{ {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"}, };
    }

    //TC_011
    @Test(dataProvider = "caseSliderButton")
    public void testSliderButtont(String url){
        HienVat_Form.checkSliderButton(driver, hienvatPage, url, hienvatPage.btnNextHienVat, hienvatPage.btnPrevHienVat);}
    @DataProvider(name="caseSliderButton")
    public Object[][] caseSliderButton(){
        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hien-vat-va-phim-tu-lieu/hien-vat"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hien-vat-va-phim-tu-lieu/hien-vat"},};
    }

    @AfterMethod
    public void teardown(){
        driver.quit();
    }
}
