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

public class XemThongTin_Page extends BasePage {

    public XemThongTin_Page(WebDriver driver){
        super(driver);
    }
    public By logo = By.cssSelector(".logo-header");
    public By menuBar = By.cssSelector(".navbar");
    public By breadcrumb = By.className("breadcrumb-list");
    public By pageTitle = By.cssSelector(".custom-title-heading");;
    public By footer = By.cssSelector("footer");
    private By backToTopButton = By.id("scrollToTopBtn");
    public By newsSection = By.cssSelector(".news-container");
    public By newsTitle = By.cssSelector(".article-title");
    public By newsItems = By.cssSelector(".side-news-list a");
    public By detailNews = By.cssSelector(".detail_news");
    public By viewMoreBtn = By.cssSelector(".news-container .view_more");
    public By newsImages = By.cssSelector(".news-list img");
    public By newsItemsPage = By.cssSelector(".news-item ");
    public By relatedPosts = By.xpath("//*[contains(text(),'Bài viết cùng chủ đề')]");
    public By relatedPostItems = By.cssSelector(".list-news-new a");
    public By pagination = By.cssSelector(".pagination");
    public By page2 = By.cssSelector(".page-item");
    public By nextPage = By.cssSelector(".page-item:last-child a");
    public By Trungbaysection = By.xpath("//section[.//h2[text()='Không gian trưng bày']]");
    public By Trungbayitem = By.xpath(
            "//section[.//h2[contains(text(),'Không gian trưng bày')]]//div[contains(@class,'col-lg-4')]"
    );

    public void scrollDown(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,800)");
    }

    public void clickBackToTop(){
        click(backToTopButton);

    }

    public boolean isAtTop(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Long position = (Long) js.executeScript("return window.pageYOffset;");
        return position == 0;
    }

    public boolean isBackToTopDisplayed(){
        return driver.findElements(backToTopButton).size() > 0 &&
                driver.findElement(backToTopButton).isDisplayed();
    }

    public boolean isPageUIDisplayed(){
        return isElementDisplayed(logo)
                && isElementDisplayed(menuBar)
                && isElementDisplayed(breadcrumb)
                && isElementDisplayed(pageTitle)
                && isElementDisplayed(footer);

    }

    public boolean isNewsSectionDisplayed(By section, By title){
        return isElementDisplayed(section) && isElementDisplayed(title);

    }

    public void hoverRandomElement(By locator){
        WebElement element = getRandomElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public void clickRandomElement(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = getRandomElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e){
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", element
            );
        }
    }

    public void clickRandomRelatedPost(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = getRandomElement(relatedPostItems);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element
        );
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e){
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", element
            );
        }
    }

    public boolean isDetailNewsPageDisplayed(){
        return isElementDisplayed(detailNews);
    }

    public void hoverRandomImage(){
        WebElement image = getRandomElement(newsImages);
        Actions actions = new Actions(driver);
        actions.moveToElement(image).perform();
    }

    public boolean isRelatedPostsDisplayed(){
        return isElementDisplayed(relatedPosts);

    }

    public boolean isPaginationDisplayed(){
        return driver.findElements(pagination).size() > 0;
    }

    public void clickPage2(){
        WebElement element = getRandomElement(page2);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        element.click();
    }

    public void clickNextPage(){
        driver.findElement(nextPage).click();

    }



}