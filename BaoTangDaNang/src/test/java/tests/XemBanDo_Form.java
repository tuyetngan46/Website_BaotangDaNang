package tests;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import baotang.pages.XemBanDo_Page;
import java.io.File;
import java.time.Duration;

public class XemBanDo_Form {

    public static void checkMapDisplayed(WebDriver driver, XemBanDo_Page page, String url){
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        boolean mapVisible = page.isMapDisplayed();
        Assert.assertTrue(mapVisible, "Bản đồ không hiển thị");
    }


    public static void checkOpenGoogleMaps(WebDriver driver, XemBanDo_Page page, String url){
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        page.clickGoogleMap();
        Assert.assertTrue(page.isGoogleMapDisplayed(), "Google Maps không hiển thị");
    }

    public static void checkShortcutPopupDisplay(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement btn = wait.until(
                ExpectedConditions.presenceOfElementLocated(page.shortcutBtn)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement dialog = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.shortcutDialog)
        );
        Assert.assertTrue(dialog.isDisplayed(), "Popup không hiển thị");
    }

    public static void checkShortcutPopupClose(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(page.shortcutBtn)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        WebElement dialog = wait.until(ExpectedConditions.visibilityOfElementLocated(page.shortcutDialog)
        );
        try {
            Thread.sleep(30000); // dừng 3 giây để bạn quan sát
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(page.closeBtn)
        );
        closeBtn.click();
        wait.until(ExpectedConditions.invisibilityOf(dialog));
        driver.switchTo().defaultContent();
    }


    public static void checkMapDataPopup(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(page.mapDataBtn)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        WebElement text = wait.until(ExpectedConditions.visibilityOfElementLocated(page.shortcutDL)
        );
        Assert.assertTrue(text.isDisplayed(), "Dữ liệu bản đồ không hiển thị");
    }

    public static void checkCloseMapDataPopup(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(page.mapDataBtn)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        WebElement dialog = wait.until(ExpectedConditions.visibilityOfElementLocated(page.mapDataDialog)
        );
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(page.closeBtn)
        );
        closeBtn.click();
        wait.until(ExpectedConditions.invisibilityOf(dialog));
        driver.switchTo().defaultContent();
    }
    public static void checkDieuKhoanLink(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(page.dieuKhoanLink)
        );
        link.click();
        for(String tab : driver.getWindowHandles()){
            driver.switchTo().window(tab);
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("google.com"));
    }

    public static void checkReportMapError(WebDriver driver, XemBanDo_Page page, String url){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        page.scrollToDuongDenBaoTang();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(page.reportErrorLink)
        );
        link.click();
        for(String tab : driver.getWindowHandles()){
            driver.switchTo().window(tab);
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("google.com/maps"));
    }
    public static void moveMapWithKey(WebDriver driver, XemBanDo_Page page, String url, Keys key){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
        WebElement iframe = driver.findElement(page.mapIframe);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", iframe);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(page.mapIframe));
        WebElement body = driver.findElement(By.tagName("body"));
        body.click();
        File before = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        body.sendKeys(Keys.ARROW_UP);
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        File after = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Assert.assertNotEquals(before.length(), after.length(), "Map không di chuyển");
        driver.switchTo().defaultContent();
    }



}
