package baotang.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class XemVideo_Page extends BasePage {

    WebDriver driver;
    public XemVideo_Page(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    By videoSection = By.cssSelector("section.video");
    By videoPlayer = By.cssSelector("section.video iframe");
    public By videoList = By.cssSelector(".video-item:not(.active)");
    By activeVideo = By.cssSelector(".video-item.active");
    public static By videoListMuseum = By.cssSelector("a.item-documentary"); // bảo tàng
    public static By videoListBaiChoi = By.cssSelector("a.news-item"); // bài chòi
    public By popupVideo = By.cssSelector("iframe[src*='youtube']");
    public By videoIframe = By.cssSelector("iframe.f-iframe");
    public By pauseButton = By.cssSelector("button.ytp-play-button");
    public By popupContainer = By.cssSelector(".fancybox__container");
    By popupBackdrop = By.cssSelector(".fancybox__backdrop");

    public void scrollToVideo(){
        scrollToElement(videoSection);
    }

    public boolean isVideoDisplayed(){
        return driver.findElements(videoPlayer).size() > 0;
    }

    public void clickRandomVideo(By locator){
        List<WebElement> videos = driver.findElements(locator);
        if(videos.isEmpty()){
            throw new RuntimeException("Không tìm thấy video");
        }
        Random random = new Random();
        WebElement video = videos.get(random.nextInt(videos.size()));
        video.click();
    }

    public String getActiveVideoId(){
        return driver.findElement(activeVideo).getAttribute("data-id");
    }

    public boolean isVideoListDisplayed(By itemlocator){
        List<WebElement> videos = driver.findElements(itemlocator);
        System.out.println("Video count = " + videos.size());
        return videos.size() > 0;
    }

    public boolean isVideoItemUIValid(By  locator){
        List<WebElement> videos = driver.findElements( locator);
        if(videos.size() == 0){
            return false;
        }
        for(WebElement video : videos){
            WebElement thumbnail = video.findElement(By.tagName("img"));
            WebElement title = video.findElement(By.tagName("h2"));
            if(!thumbnail.isDisplayed() || !title.isDisplayed()){
                return false;}}
        return true;
    }
    
    public boolean isPopupVideoDisplayed(){
        return driver.findElements(popupVideo).size() > 0;
    }

    public void pauseVideo(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(popupVideo));
        WebElement pause = wait.until(
                ExpectedConditions.elementToBeClickable(pauseButton));
        pause.click();
        driver.switchTo().defaultContent();
    }

    public void closePopup(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.switchTo().defaultContent();
        WebElement closeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button.f-button.is-close-button"))
        );
        closeBtn.click();
    }

    public void clickOutsidePopup(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement backdrop = wait.until(
                ExpectedConditions.elementToBeClickable(popupBackdrop));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", backdrop);
    }

    public boolean isPopupClosed(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            wait.until(ExpectedConditions.invisibilityOfElementLocated(popupContainer));
            return true;
        }
        catch(Exception e){
            return false;
        }
    }
}
