package tests;

import baotang.pages.XemThongTin_Page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class XemThongTin_Form {

    public static void checkPageUI(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        Assert.assertTrue(page.isPageUIDisplayed());
    }

    public static void checkBackToTop(WebDriver driver, XemThongTin_Page page, String url){
            driver.get(url);
            page.scrollDown();
            Assert.assertTrue(page.isBackToTopDisplayed());
        }

    public static void checkNoBackToTop(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        page.scrollDown();
        Assert.assertFalse(page.isBackToTopDisplayed());

    }

//Kiểm tra nút back to top hoạt động
    public static void checkBackToTopHD(WebDriver driver, XemThongTin_Page page, String url){
            driver.get(url);
            page.scrollDown();
            Assert.assertTrue(page.isBackToTopDisplayed());
            page.clickBackToTop();
            Assert.assertTrue(page.isAtTop());
        }

    public static void checkNavigateToDetail(WebDriver driver, XemThongTin_Page page, String url, By itemLocator){
        driver.get(url);
        page.scrollToElement(itemLocator);
        page.clickRandomElement(itemLocator);
        Assert.assertTrue(page.isDetailNewsPageDisplayed());
    }

    public static void checkViewMoreNavigation(WebDriver driver, XemThongTin_Page page, String url, By section, By viewMoreBtn, String expectedUrl){
        driver.get(url);
        page.scrollToElement(section);
        page.clickElement(viewMoreBtn);
        Assert.assertTrue(driver.getCurrentUrl().contains(expectedUrl));
    }

    public static void checkImageZoom(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        page.scrollDown();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        page.hoverRandomImage();
    }

    public static void checkRelatedPostsDisplayed(WebDriver driver, XemThongTin_Page page, String url, By newsLocator){
        driver.get(url);
        page.scrollDown();
        page.clickRandomElement(newsLocator);
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(page.isRelatedPostsDisplayed());
    }

    public static void checkNavigateFromRelatedPost(WebDriver driver, XemThongTin_Page page, String url, By newsLocator){
        driver.get(url);
        page.scrollDown();
        page.clickRandomElement(newsLocator);
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        page.scrollDown();
        page.clickRandomRelatedPost();
        Assert.assertTrue(page.isDetailNewsPageDisplayed());

    }

    public static void checkPagination(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        page.scrollDown();
        Assert.assertTrue(page.isPaginationDisplayed(), "Pagination không hiển thị");
    }

    public static void checkPaginationSo(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        page.scrollDown();
        page.clickPage2();
        Assert.assertTrue(driver.getCurrentUrl().contains("page"), "Không điều hướng pagination");

    }

    public static void checkNextPagination(WebDriver driver, XemThongTin_Page page, String url){
        driver.get(url);
        page.clickNextPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("page"), "Next pagination không hoạt động");
    }
}

