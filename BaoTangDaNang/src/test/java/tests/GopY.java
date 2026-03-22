package tests;

import baotang.pages.GopY_Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class GopY {

    WebDriver driver;
    GopY_Page gopyPage;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dnfam-website.vr360.com.vn/danh-cho-du-khach/gop-y");
        gopyPage = new GopY_Page();
    }

    //TC_001
    @Test
    public void testcase1() {
        GopY_Form.checkFormDisplay(driver, gopyPage);
    }

    //TC_002
    @Test
    public void testcase2() {
        GopY_Form.submitValidForm(
                driver,
                gopyPage,
                "Võ Thị Tuyết Ngân",
                "0987654321",
                "vothituyetngan@gmail.com",
                "Cần cung cấp thêm thông tin về giờ mở cửa");
    }

    //TC_003
    @Test
    public void testcase3(){
        GopY_Form.validateEmptyName(
                driver,
                gopyPage, "Nguyen Van A","0987654321","Test góp ý");
    }

    //TC_004
    @Test
    public void testcase4(){
        GopY_Form.validateEmptyEmail(
                driver,
                gopyPage, "Nguyen Van A", "0987654321", "Test góp ý");
    }

    //TC_005
    @Test
    public void testcase5(){
        GopY_Form.validateInvalidEmail(
                driver,
                gopyPage, "Nguyen Van A", "0987654321", "abc123", "Test góp ý");
    }

    //TC_006
    @Test
    public void testcase6(){
        GopY_Form.validateEmptyNoiDung(
                driver,
                gopyPage, "Nguyen Van A", "0987654321", "test@gmail.com");
    }


    @AfterMethod
    public void teardown(){
        driver.quit();

    }
}
