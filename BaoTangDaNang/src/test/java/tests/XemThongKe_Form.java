package tests;

import baotang.pages.XemThongKe_Page;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.util.ArrayList;

public class XemThongKe_Form {
    public static void checkThongKeHienThi(WebDriver driver, XemThongKe_Page page, String url){
        driver.get(url);
        page.scrollToThongKe();
        boolean isDisplayed =
                driver.findElement(page.thongKeSection).isDisplayed();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(isDisplayed);
        Assert.assertTrue(driver.findElement(page.tongLuotTruyCap).isDisplayed());
        Assert.assertTrue(driver.findElement(page.homQua).isDisplayed());
        Assert.assertTrue(driver.findElement(page.homNay).isDisplayed());
        Assert.assertTrue(driver.findElement(page.tuanTruoc).isDisplayed());
        Assert.assertTrue(driver.findElement(page.tuanNay).isDisplayed());
        Assert.assertTrue(driver.findElement(page.thangTruoc).isDisplayed());
        Assert.assertTrue(driver.findElement(page.thangNay).isDisplayed());
        Assert.assertTrue(driver.findElement(page.dangTrucTuyen).isDisplayed());
    }


    public static void checkTongLuotTruyCapTang(WebDriver driver, XemThongKe_Page page, String url){
        driver.get(url);
        page.scrollToThongKe();
        String before =
                driver.findElement(page.tongLuotTruyCap).getText();
        int beforeValue = Integer.parseInt(before);
        driver.navigate().refresh();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String after =
                driver.findElement(page.tongLuotTruyCap).getText();
        int afterValue = Integer.parseInt(after);
        Assert.assertTrue(afterValue >= beforeValue, "Tổng lượt truy cập không tăng");
    }

    public static void checkReloadKhongTang(WebDriver driver, XemThongKe_Page page, String url){
        driver.get(url);
        int before = Integer.parseInt(driver.findElement(page.tongLuotTruyCap).getText());
        driver.navigate().refresh();
        driver.navigate().refresh();
        driver.navigate().refresh();
        int after = Integer.parseInt(driver.findElement(page.tongLuotTruyCap).getText());
        Assert.assertTrue(after - before <= 1, "Reload làm tăng lượt truy cập bất thường");
    }

    public static void checkTongLuotTruyCapNewTab(WebDriver driver, XemThongKe_Page page, String url){
        driver.get(url);
        page.scrollToThongKe();
        int before = Integer.parseInt(driver.findElement(page.tongLuotTruyCap).getText());
        ((JavascriptExecutor) driver).executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        driver.get(url);
        page.scrollToThongKe();
        int after = Integer.parseInt(driver.findElement(page.tongLuotTruyCap).getText());
        Assert.assertTrue(after >= before, "Tổng lượt truy cập không tăng");
    }

    public static void checkTruyCapAnDanh(WebDriver driver, XemThongKe_Page page, String url){
        driver.get(url);
        page.scrollToThongKe();
        int before = Integer.parseInt(driver.findElement(page.tongLuotTruyCap).getText());
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        WebDriver incognitoDriver = new ChromeDriver(options);
        XemThongKe_Page incognitoPage = new XemThongKe_Page(incognitoDriver);
        incognitoDriver.get(url);
        incognitoPage.scrollToThongKe();
        int after = Integer.parseInt(incognitoDriver.findElement(incognitoPage.tongLuotTruyCap).getText());
        Assert.assertTrue(after - before <= 1, "Reload làm tăng lượt truy cập bất thường");
        incognitoDriver.quit();
    }
}
