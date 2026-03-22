package tests;


import baotang.pages.XemVideo_Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class XemVideo_Form  {

    public static void checkVideoUI(WebDriver driver, XemVideo_Page page, String url){
        driver.get(url);
        page.scrollToVideo();
        Assert.assertTrue(page.isVideoDisplayed(), "Video player không hiển thị");
    }

    public static void checkVideoChange(WebDriver driver, XemVideo_Page page, String url){
        driver.get(url);
        page.scrollToVideo();
        String before = page.getActiveVideoId();
        page.clickRandomVideo( page.videoList);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String after = page.getActiveVideoId();
        Assert.assertNotEquals(before, after, "Video player không thay đổi");
    }

    public static void checkVideoList(WebDriver driver, XemVideo_Page page, String url, By itemlocator){
        driver.get(url);
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            e.printStackTrace();
        }
        Assert.assertTrue(page.isVideoListDisplayed(itemlocator), "Không hiển thị danh sách video");
    }

    public static void checkItemVideoUI(WebDriver driver, XemVideo_Page page, String url, By locator){
        driver.get(url);
        try{
            Thread.sleep(10000);
        }catch(Exception e){
            e.printStackTrace();
        }
        Assert.assertTrue(page.isVideoItemUIValid( locator), "Video không hiển thị thumbnail hoặc title");
    }

    public static void checkVideoPopup(WebDriver driver, XemVideo_Page page, String url, By videoLocator){
        driver.get(url);
        page.clickRandomVideo(videoLocator);
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            e.printStackTrace();
        }
        Assert.assertTrue(page.isPopupVideoDisplayed(), "Popup video không hiển thị");
    }
    public static void checkPauseVideo(WebDriver driver, XemVideo_Page page, String url, By videoLocator){
        driver.get(url);
        page.clickRandomVideo(videoLocator);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.videoIframe));
        page.pauseVideo();
    }

    public static void checkClosePopup(WebDriver driver, XemVideo_Page page, String url, By videoLocator){
        driver.get(url);
        page.clickRandomVideo(videoLocator);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(page.popupVideo));
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            e.printStackTrace();
        }
        page.closePopup();
        Assert.assertTrue(page.isPopupClosed(), "Popup video chưa đóng");
    }

    public static void checkClosePopupByOverlay(WebDriver driver, XemVideo_Page page, String url, By videoLocator){
        driver.get(url);
        page.clickRandomVideo(videoLocator);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".fancybox__container")
        ));
        page.clickOutsidePopup();
        Assert.assertTrue(page.isPopupClosed(), "Popup video chưa đóng");
    }
}
