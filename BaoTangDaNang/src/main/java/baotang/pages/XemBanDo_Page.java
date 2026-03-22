package baotang.pages;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class XemBanDo_Page {

    WebDriver driver;

    public XemBanDo_Page(WebDriver driver){
        this.driver = driver;
    }

    By duongDenBaoTang = By.xpath("//h2[contains(text(),'Đường đến bảo tàng')]");
    By googleMap = By.xpath("//iframe[contains(@src,'google')]");
    public By mapIframe = By.xpath("(//iframe[contains(@src,'google.com/maps')])[1]");
    By googleMapIframe = By.xpath("//iframe[contains(@src,'google.com/maps')]");
    public By shortcutBtn = By.cssSelector("button[aria-label='Phím tắt']");
    public By shortcutDialog = By.cssSelector("dialog[aria-label='Phím tắt']");
    public By closeBtn = By.cssSelector("button[aria-label*='Đóng hộp thoại']");
    public By mapDataDialog = By.cssSelector("dialog");
    public By mapDataBtn = By.cssSelector("button[aria-label*='Dữ liệu']");
    public By shortcutDL = By.cssSelector("dialog[aria-label='Dữ liệu Bản đồ']");
    public By dieuKhoanLink = By.xpath("//a[contains(text(),'Điều khoản')]");
    public By reportErrorLink = By.xpath("//a[contains(text(),'Báo cáo một lỗi bản đồ')]");

    public void scrollToDuongDenBaoTang(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(duongDenBaoTang));
    }

    public boolean isMapDisplayed(){
        return driver.findElement(googleMap).isDisplayed();
    }
    public void clickGoogleMap(){
        WebElement iframe = driver.findElement(mapIframe);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", iframe);
        scrollToDuongDenBaoTang();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.switchTo().frame(iframe);
        WebElement shadowHost = driver.findElement(By.cssSelector("embed-place-card-element"));
        SearchContext shadowRoot = shadowHost.getShadowRoot();
        WebElement mapsLink = shadowRoot.findElement(By.cssSelector("a"));
        js.executeScript("arguments[0].click();", mapsLink);
        driver.switchTo().defaultContent();
    }

    public boolean isGoogleMapDisplayed(){
        return driver.findElement(googleMapIframe).isDisplayed();
    }


}
