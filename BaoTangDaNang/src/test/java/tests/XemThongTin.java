package tests;

import baotang.driver.DriverFactory;
import baotang.pages.XemThongTin_Page;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class XemThongTin {

    WebDriver driver;
    XemThongTin_Page viewInfoPage;

    @BeforeMethod
    public void setup(){

        driver = DriverFactory.createDriver();
        viewInfoPage = new XemThongTin_Page(driver);

    }
//TC_001, TC_004,TC_007
    @Test(dataProvider = "casecheckPageUI")
    public void testcheckPageUI(String url){
        XemThongTin_Form.checkPageUI(driver, viewInfoPage, url);
    }
    @DataProvider(name="casecheckPageUI")
    public Object[][] casecheckPageUI(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},
        };
    }

    //TC_002, TC_005,Tc_008, TC_018
    @Test(dataProvider = "casecheckBackToTopa")
    public void testcheckBackToTopa(String url){
        XemThongTin_Form.checkBackToTop(driver, viewInfoPage, url);
    }
    @DataProvider(name="casecheckBackToTop")
    public Object[][] case2(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},
        };
    }

    @Test(dataProvider = "casecheckBackToTopb")
    public void testcheckBackToTopb(String url){
        XemThongTin_Form.checkNoBackToTop(driver, viewInfoPage, url);
    }
    @DataProvider(name="casecheckBackToTopb")
    public Object[][] checkBackToTopb(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},

        };
    }

    //TC_003, TC_006, TC_009, TC_019
    @Test(dataProvider = "case3")
    public void testCase3(String url){
        XemThongTin_Form.checkBackToTopHD(driver, viewInfoPage, url);
    }
    @DataProvider(name="case3")
    public Object[][] case3(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},
        };
    }

    //TC_010
    @Test
    public void testCase10(){
        driver.get("https://dnfam-website.vr360.com.vn/");
        boolean isDisplayed = viewInfoPage.isNewsSectionDisplayed(viewInfoPage.newsSection, viewInfoPage.newsTitle);
        Assert.assertTrue(isDisplayed);
    }

    //TC_011
    @Test
    public void testCase11(){
        driver.get("https://dnfam-website.vr360.com.vn/");
        viewInfoPage.hoverRandomElement(viewInfoPage.newsTitle);
    }

    //TC_012
    @Test
    public void testCase12(){
        XemThongTin_Form.checkNavigateToDetail(driver, viewInfoPage, "https://dnfam-website.vr360.com.vn/", viewInfoPage.newsItems);
    }

    //TC_013
    @Test
    public void testCase13(){
        XemThongTin_Form.checkViewMoreNavigation(driver, viewInfoPage, "https://dnfam-website.vr360.com.vn/", viewInfoPage.newsSection, viewInfoPage.viewMoreBtn, "tin-tuc"
        );

    }
    //TC_014
    @Test(dataProvider = "caseImageZoom")
    public void testImageZoom(String url){
        XemThongTin_Form.checkImageZoom(driver, viewInfoPage, url);
    }
    @DataProvider(name="caseImageZoom")
    public Object[][] caseImageZoom(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},
        };
    }


    //TC_015
//    @Test
//    public void testCase15(){
//        XemThongTin_Form.checkNavigateToDetail(driver, viewInfoPage, "https://dnfam-website.vr360.com.vn/tin-tuc", viewInfoPage.newsItemsPage);
//    }

    //TC_015
    @Test(dataProvider = "case16")
    public void testCase16(String url){
        XemThongTin_Form.checkNavigateToDetail(driver, viewInfoPage, url,  viewInfoPage.newsItemsPage);
    }
    @DataProvider(name="case16")
    public Object[][] case16(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/cau-lac-bo"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/cong-trinh-nghien-cuu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/kich-ban-bai-ban"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/tai-lieu-so/tai-lieu-khac"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/dao-cu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hien-vat/trang-phuc"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/su-kien"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y"},
        };
    }

    //TC_016
    @Test(dataProvider = "caseRelatedPostsDisplayed")
    public void testRelatedPostsDisplayed(String url){
        XemThongTin_Form.checkRelatedPostsDisplayed(driver, viewInfoPage, url,  viewInfoPage.newsItemsPage);
    }
    @DataProvider(name="caseRelatedPostsDisplayed")
    public Object[][] caseRelatedPostsDisplayed(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/chuc-nang-nhiem-vu"},
                {"https://dnfam-website.vr360.com.vn/gioi-thieu/co-cau-to-chuc"},
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/thong-tin-gioi-thieu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/gioi-thieu-ve-bai-choi"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},
        };
    }

    //TC_017
    @Test
    public void testCase18(){
        XemThongTin_Form.checkNavigateFromRelatedPost(driver, viewInfoPage, "https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu", viewInfoPage.newsItemsPage
        );
    }
    @Test(dataProvider = "caseNavigateFromRelatedPost")
    public void testNavigateFromRelatedPost(String url){
        XemThongTin_Form.checkNavigateFromRelatedPost(driver, viewInfoPage, url,  viewInfoPage.newsItemsPage);
    }
    @DataProvider(name="caseNavigateFromRelatedPost")
    public Object[][] caseNavigateFromRelatedPost(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang-co-so-2/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/khong-gian-trung-bay"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/dich-vu"},
                {"https://dnfam-website.vr360.com.vn/thanh-dien-hai/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bai-choi-xu-quang/hoat-dong-chuyen-mon"},
                {"https://dnfam-website.vr360.com.vn/danh-cho-du-khach/thong-tin-can-biet"},

        };
    }

    //TC_020
    @Test(dataProvider = "casePagination")
    public void testPagination(String url){
        XemThongTin_Form.checkPagination(driver, viewInfoPage, url);
    }
    @DataProvider(name="casePagination")
    public Object[][] casePagination(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
        };
    }
    //TC_021
    @Test(dataProvider = "casecheckPaginationSo")
    public void testcheckPaginationSo(String url){
        XemThongTin_Form.checkPaginationSo(driver, viewInfoPage, url);
    }
    @DataProvider(name="casecheckPaginationSo")
    public Object[][] casecheckPaginationSo(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
        };
    }

    //TC_022

    @Test(dataProvider = "caseNextPagination")
    public void testNextPagination(String url){
        XemThongTin_Form.checkNextPagination(driver, viewInfoPage, url);
    }
    @DataProvider(name="caseNextPagination")
    public Object[][] caseNextPagination(){

        return new Object[][]{
                {"https://dnfam-website.vr360.com.vn/tin-tuc"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-da-nang/hoat-dong-nghiep-vu"},
                {"https://dnfam-website.vr360.com.vn/bao-tang-my-thuat-da-nang/hoat-dong-nghiep-vu"},
        };
    }

    @Test
    public void testCase23(){
        driver.get("https://dnfam-website.vr360.com.vn/");
        boolean isDisplayed = viewInfoPage.isNewsSectionDisplayed(viewInfoPage.Trungbaysection, viewInfoPage.Trungbayitem);
        Assert.assertTrue(isDisplayed);
    }

    @AfterMethod
    public void teardown(){

        driver.quit();

    }

}