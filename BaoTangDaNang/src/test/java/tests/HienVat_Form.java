package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import baotang.pages.HienVat_Page;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class HienVat_Form {
    public static void checkHienVatUI(WebDriver driver, HienVat_Page page, String url, By locator){
        driver.get(url);
        page.scrollToHienVat(locator);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(page.isHienVatDisplayed(locator), "Section Hiện vật không hiển thị");
    }

    public static void checkSliderButton(WebDriver driver, HienVat_Page page, String url, By btnNext, By btnPrev){
        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // ✅ THÊM DÒNG NÀY
        page.scrollToHienVat(page.hienVatSection);
        WebElement next = wait.until(ExpectedConditions.elementToBeClickable(btnNext));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", next);
        next.click();
        page.clickPrev(btnPrev);
    }

    public static void checkHoverHienVat(WebDriver driver, HienVat_Page page, String url){
        driver.get(url);
        page.scrollToHienVat(page.hienVatSection);
        WebElement item = page.getRandomHienVat(page.hienVatItemsHome);
        page.hoverElement(item);
        Assert.assertTrue(page.isTitleDisplayed(item), "Tên hiện vật không hiển thị");

    }

    public static void checkHienVatList(WebDriver driver, HienVat_Page page, String url){
        driver.get(url);
        int count = page.getHienVatCount();
        Assert.assertTrue(count > 0, "Không có dữ liệu hiện vật");
    }

    public static void checkClickHienVat(WebDriver driver, HienVat_Page page, String url){
        driver.get(url);
        WebElement element = page.getRandomHienVat(page.hienVatItems);
        element.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(page.titleDetail));
        Assert.assertTrue(title.isDisplayed(), "Không hiển thị trang chi tiết hiện vật");
    }

    public static void checkClickHienVatimage(WebDriver driver, HienVat_Page page, String url) {
        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = page.getRandomHienVat(page.hienVatItems);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        wait.until(ExpectedConditions.urlContains("/hien-vat/"));
        WebElement image = wait.until(ExpectedConditions.elementToBeClickable(page.imageDetail));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", image);
        image.click();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(page.popupImage));
        Assert.assertTrue(popup.isDisplayed(), "Popup hiện vật không mở");
    }

    public static void checkClosePopup(WebDriver driver, HienVat_Page page, String url){
        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = page.getRandomHienVat(page.hienVatItems);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        wait.until(ExpectedConditions.urlContains("/hien-vat/"));
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement image = wait.until(
                ExpectedConditions.elementToBeClickable(page.imageDetail)
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", image);
        image.click();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement popup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(page.popupImage)
        );
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(page.btnClose));
        closeBtn.click();
        wait.until(ExpectedConditions.invisibilityOf(popup));
    }

}
