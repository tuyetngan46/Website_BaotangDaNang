package tests;
import org.openqa.selenium.WebDriver;
import baotang.pages.GopY_Page;
import org.testng.Assert;

public class GopY_Form {

    public static void checkFormDisplay(WebDriver driver, GopY_Page page){
        driver.findElement(page.txtHoTen).isDisplayed();
        driver.findElement(page.txtSDT).isDisplayed();
        driver.findElement(page.txtEmail).isDisplayed();
        driver.findElement(page.txtNoiDung).isDisplayed();
        driver.findElement(page.btnGui).isDisplayed();
    }

    public static void submitValidForm(WebDriver driver, GopY_Page page, String name, String phone, String email, String message
    ){
        driver.findElement(page.txtHoTen).sendKeys(name);
        driver.findElement(page.txtSDT).sendKeys(phone);
        driver.findElement(page.txtEmail).sendKeys(email);
        driver.findElement(page.txtNoiDung).sendKeys(message);
        driver.findElement(page.btnGui).click();
        Assert.assertTrue(driver.findElement(page.successMessage).isDisplayed()  );
    }


    public static void validateEmptyName(WebDriver driver, GopY_Page page, String phone, String email, String message
    ){
        driver.findElement(page.txtSDT).sendKeys(phone);
        driver.findElement(page.txtEmail).sendKeys(email);
        driver.findElement(page.txtNoiDung).sendKeys(message);
        driver.findElement(page.btnGui).click();
        Assert.assertTrue(driver.findElement(page.errorHoTen).isDisplayed()
        );
    }

    public static void validateEmptyEmail(WebDriver driver, GopY_Page page, String name, String phone, String message
    ){
        driver.findElement(page.txtHoTen).sendKeys(name);
        driver.findElement(page.txtSDT).sendKeys(phone);
        driver.findElement(page.txtNoiDung).sendKeys(message);
        driver.findElement(page.btnGui).click();
        Assert.assertTrue(driver.findElement(page.emptyEmail).isDisplayed()
        );
    }

    public static void validateInvalidEmail(WebDriver driver, GopY_Page page, String name, String phone, String email, String message
    ){
        driver.findElement(page.txtHoTen).sendKeys(name);
        driver.findElement(page.txtSDT).sendKeys(phone);
        driver.findElement(page.txtEmail).sendKeys(email);
        driver.findElement(page.txtNoiDung).sendKeys(message);
        driver.findElement(page.btnGui).click();
        Assert.assertTrue(driver.findElement(page.errorEmail).isDisplayed()
        );
    }

    public static void validateEmptyNoiDung(WebDriver driver, GopY_Page page, String name, String phone, String email
    ){
        driver.findElement(page.txtHoTen).sendKeys(name);
        driver.findElement(page.txtSDT).sendKeys(phone);
        driver.findElement(page.txtEmail).sendKeys(email);
        driver.findElement(page.btnGui).click();
        Assert.assertTrue(driver.findElement(page.errorNoiDung).isDisplayed()
        );
    }


}
