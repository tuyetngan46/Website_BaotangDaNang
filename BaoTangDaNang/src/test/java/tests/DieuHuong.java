package tests;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import baotang.driver.DriverFactory;
import baotang.pages.DieuHuong_Page;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

public class DieuHuong {

    WebDriver driver;
    DieuHuong_Page dieuhuongPage;
    @BeforeMethod
    public void setup(){
        driver = DriverFactory.createDriver();
        dieuhuongPage = new DieuHuong_Page(driver);
        dieuhuongPage.openHomePage();}

    // TC_001
    @Test(dataProvider = "menuData")
    public void testCase1(String menuName){DieuHuong_Form.verifyMenu(dieuhuongPage, menuName);}
    @DataProvider(name = "menuData")
    public Object[][] menuData(){
        return new Object[][]{{DieuHuong_Page.GIOI_THIEU},
                {DieuHuong_Page.TIN_TUC},
                {DieuHuong_Page.BAO_TANG_1},
                {DieuHuong_Page.BAO_TANG_2},
                {DieuHuong_Page.BAO_TANG_MT},
                {DieuHuong_Page.THANH_DIEN_HAI},
                {DieuHuong_Page.BAI_CHOI},
                {DieuHuong_Page.DU_KHACH}
        };
    }

    // TC_002
    @Test(dataProvider = "case2")
    public void testCase2(String menuName, String subMenu){
        DieuHuong_Form.verifySubMenu(dieuhuongPage, menuName, subMenu);
    }
    @DataProvider(name = "case2")
    public Object[][] case2(){
        return new Object[][]{
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.LICH_SU},
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.CHUC_NANG},
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.CO_CAU}
        };
    }

    // TC_003
    @Test(dataProvider = "case3")
    public void testCase3(String menuName, String url){
        DieuHuong_Form.runMenu(driver, dieuhuongPage, menuName, url);
    }
    @DataProvider(name="case3")
    public Object[][] case3(){
        return new Object[][]{
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.LICH_SU_URL},
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.CHUC_NANG_URL},
                {DieuHuong_Page.GIOI_THIEU, DieuHuong_Page.CO_CAU_URL},
        };
    }

    //TC_004
    @Test(dataProvider = "case4")
    public void testCase4(String menuName, String url){
        dieuhuongPage.clickMenuByText(menuName);
        Assert.assertTrue(driver.getCurrentUrl().contains(url));}
    @DataProvider(name = "case4")
    public Object[][] case4(){
        return new Object[][]{
                {DieuHuong_Page.TIN_TUC, DieuHuong_Page.TIN_TUC_URL}};}

    //TC_005
    @Test(dataProvider = "case5")
    public void testCase5(String menuName){
        DieuHuong_Form.hoverBaoTangSubmenu(dieuhuongPage, menuName);
    }
    @DataProvider(name = "case5")
    public Object[][] case5(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_1},};}

    //TC_006
    @Test(dataProvider = "case6")
    public void testCase6(String menuName, String url){DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case6")
    public Object[][] case6(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_1, DieuHuong_Page.KHONG_GIAN_URL},
                {DieuHuong_Page.BAO_TANG_1, DieuHuong_Page.HOAT_DONG_URL},
                {DieuHuong_Page.BAO_TANG_1, DieuHuong_Page.DICH_VU_URL},
                {DieuHuong_Page.BAO_TANG_1, DieuHuong_Page.HIEN_VAT_URL},
                {DieuHuong_Page.BAO_TANG_1, DieuHuong_Page.TU_LIEU_URL},};}

    //TC_007
    @Test(dataProvider = "case7")
    public void testcase7 (String menuName)
    {
        DieuHuong_Form.hoverBaoTangSubmenu(dieuhuongPage, menuName);
    }
    @DataProvider(name="case7")
    public Object[][] case7(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_2},};}

    //TC_008
    @Test(dataProvider = "case8")
    public void testCase8(String menuName, String url){DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case8")
    public Object[][] case8(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_2, DieuHuong_Page.KHONG_GIAN_URL},
                {DieuHuong_Page.BAO_TANG_2, DieuHuong_Page.HOAT_DONG_URL},
                {DieuHuong_Page.BAO_TANG_2, DieuHuong_Page.DICH_VU_URL},
                {DieuHuong_Page.BAO_TANG_2, DieuHuong_Page.HIEN_VAT_URL},
                {DieuHuong_Page.BAO_TANG_2, DieuHuong_Page.TU_LIEU_URL},};
    }

    //TC_009
    @Test(dataProvider = "case9")
    public void testcase9 (String menuName)
    {
        DieuHuong_Form.hoverBaoTangSubmenu(dieuhuongPage, menuName);
    }
    @DataProvider(name="case9")
    public Object[][] case9(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_MT},};
    }

    //TC_010
    @Test(dataProvider = "case10")
    public void testCase10(String menuName, String url){DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case10")
    public Object[][] case10(){
        return new Object[][]{
                {DieuHuong_Page.BAO_TANG_MT, DieuHuong_Page.KHONG_GIAN_URL},
                {DieuHuong_Page.BAO_TANG_MT, DieuHuong_Page.HOAT_DONG_URL},
                {DieuHuong_Page.BAO_TANG_MT, DieuHuong_Page.DICH_VU_URL},
                {DieuHuong_Page.BAO_TANG_MT, DieuHuong_Page.HIEN_VAT_URL},
                {DieuHuong_Page.BAO_TANG_MT, DieuHuong_Page.TU_LIEU_URL},};}

    //TC_011
    @Test(dataProvider = "case11")
    public void testCase11(String menuName, String subMenu){DieuHuong_Form.verifyThanhDienHai(dieuhuongPage, menuName, subMenu);}
    @DataProvider(name = "case11")
    public Object[][] case11(){
        return new Object[][]{{DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.HIENVAT_TULIEU}};}

    //TC_012
    @Test(dataProvider = "case12")
    public void testCase12(String menuName, String url){DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case12")
    public Object[][] case12(){
        return new Object[][]{
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.TT_GIOI_THIEU_URL},
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.KHONG_GIAN_URL},
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.HOAT_DONG_URL},
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.DICH_VU_URL},
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.HIEN_VAT_URL},
                {DieuHuong_Page.THANH_DIEN_HAI, DieuHuong_Page.TU_LIEU_URL},

        };
    }

    //TC_013
    @Test
    public void testCase13(){
        dieuhuongPage.hoverMenu(DieuHuong_Page.BAI_CHOI);
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.GIOI_THIEUBC));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.HOAT_DONGCM));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.VIDEO));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.CAU_LB));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TL_SO));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.HIEN_VAT));
        dieuhuongPage.hoverSubMenu(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TL_SO);
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.CONG_TRINH));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.KICH_BAN));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.AUDIO));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TL_KHAC));
        dieuhuongPage.hoverMenu(DieuHuong_Page.BAI_CHOI);
        dieuhuongPage.hoverSubMenu(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.HIEN_VAT);
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.DAO_CU));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.NHAC_CU));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TRANG_PHUC));}

    //TC_014
    @Test(dataProvider = "case14")
    public void testCase14(String menuName, String url){DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case14")
    public Object[][] case14(){
        return new Object[][]{
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.GIOI_THIEUBC_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.HOAT_DONGCM_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.VIDEO_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.CAU_LB_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.CONG_TRINH_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.KICH_BAN_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.AUDIO_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TL_KHAC_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.DAO_CU_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.NHAC_CU_URL},
                {DieuHuong_Page.BAI_CHOI, DieuHuong_Page.TRANG_PHUC_URL},};
    }

    //TC_015
    @Test
    public void testCase15(){
        dieuhuongPage.hoverMenu(DieuHuong_Page.DU_KHACH);
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.DU_KHACH, DieuHuong_Page.THONG_TINCB));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.DU_KHACH, DieuHuong_Page.SU_KIEN));
        Assert.assertTrue(dieuhuongPage.isSubMenuDisplayed(DieuHuong_Page.DU_KHACH, DieuHuong_Page.GOP_Y));
    }

    //TC_016
    @Test(dataProvider = "case16")
    public void testCase16(String menuName, String url){
        DieuHuong_Form.runBaoTangMenu(driver, dieuhuongPage, menuName, url);}
    @DataProvider(name="case16")
    public Object[][] case16(){
        return new Object[][]{
                {DieuHuong_Page.DU_KHACH, DieuHuong_Page.THONG_TINCB_URL},
                {DieuHuong_Page.DU_KHACH, DieuHuong_Page.SU_KIEN_URL},
                {DieuHuong_Page.DU_KHACH, DieuHuong_Page.GOP_Y_URL},};
    }

    //TC_017
    @Test
    public void testCase17(){
        driver.get("https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh");
        Assert.assertTrue(dieuhuongPage.isBreadcrumbDisplayed());
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Trang chủ"));
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Giới thiệu"));
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Lịch sử hình thành"));
    }

    // TC_018
    @Test
    public void testCase18(){
        driver.get("https://dnfam-website.vr360.com.vn/gioi-thieu/lich-su-hinh-thanh");
        dieuhuongPage.clickBreadcrumbHome();
        Assert.assertTrue(driver.getCurrentUrl()
                .equals("https://dnfam-website.vr360.com.vn/"));
    }

    // TC_019
    @Test
    public void testCase19(){
        driver.get("https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay");
        Assert.assertTrue(dieuhuongPage.isBreadcrumbDisplayed());
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Trang chủ"));
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Bảo tàng Đà Nẵng"));
        Assert.assertTrue(dieuhuongPage.isBreadcrumbContains("Không gian trưng bày"));
    }

    // TC_020
    @Test
    public void testCase20(){
        driver.get("https://dnfam-website.vr360.com.vn/bao-tang-da-nang/khong-gian-trung-bay");
        dieuhuongPage.clickBreadcrumbHome();
        Assert.assertTrue(driver.getCurrentUrl()
                .equals("https://dnfam-website.vr360.com.vn/"));
    }

    @AfterMethod
    public void teardown(){
        driver.quit();

    }
}