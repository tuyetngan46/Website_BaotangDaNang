package baotang.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class HienVat_Page {

    WebDriver driver;
    Random random = new Random();

    public HienVat_Page(WebDriver driver){
        this.driver = driver;
    }

    public By hienVatSection = By.cssSelector(".slick-track");
    public By hienVatSectionDetail = By.cssSelector(".artifact-category-slider.slick-initialized");
    public By hienVatItems = By.cssSelector(".slick-slide.slick-active .artifact-slide-item a");
    public By imageDetail = By.cssSelector("a[data-fancybox='artifact-detail-gallery']");
    public By popupImage = By.cssSelector(".fancybox__container.is-ready");
    public By titleDetail = By.cssSelector("h1");
    public By hienVatItemsHome = By.cssSelector(".artifact-item");
    public By btnNextHome = By.cssSelector(".slick-next.slick-arrow");
    public By btnPrevHome = By.cssSelector(".slick-prev.slick-arrow");
    public By title = By.cssSelector(".p-2");
    public By btnClose = By.cssSelector("button[data-fancybox-close]");
    public By btnNextHienVat = By.cssSelector(".artifact-category-slider .slick-next");
    public By btnPrevHienVat = By.cssSelector(".artifact-category-slider .slick-prev");
    public By thumbnails = By.cssSelector(".fancybox-thumbs img");

    public void scrollToHienVat(By locator){
        WebElement element = driver.findElement(locator );//hienVatSection
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public boolean isHienVatDisplayed(By locator){
        return driver.findElement(locator).isDisplayed();
    }


    public void clickPrev(By locator){
        driver.findElement(locator).click();

    }

    public WebElement getRandomHienVat(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));//hienVatItems
        List<WebElement> list = driver.findElements(locator);//hienVatItems
        int index = random.nextInt(list.size());
        return list.get(index);
    }

    public void hoverElement(WebElement element){
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();

    }

    public boolean isTitleDisplayed(WebElement element){
        return element.findElement(title).isDisplayed();
    }

    public int getHienVatCount(){
        List<WebElement> elements = driver.findElements(hienVatItems);
        return elements.size();
    }
}
