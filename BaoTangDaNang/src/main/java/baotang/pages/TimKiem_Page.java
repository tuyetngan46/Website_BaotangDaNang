package baotang.pages;

import baotang.pages.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class TimKiem_Page extends BasePage {

    WebDriver driver;

    public TimKiem_Page(WebDriver driver){
        super(driver);
        this.driver = driver;
    }


    By searchInput = By.id("main-search");
    By searchButton = By.xpath("//button[@type='submit']");
    By resultItem = By.cssSelector(".row.news-list.py-4");
    By noDataMessage = By.xpath("//*[contains(text(),'Không có dữ liệu')]");

    public void inputKeyword(String keyword){
        sendKeys(searchInput, keyword);
    }
    public void clickSearch(){
        click(searchButton);
    }

    public void timKiem(String keyword){
        inputKeyword(keyword);
        clickSearch();
    }

    public boolean ketQuaHienThi(){
        return isElementDisplayed(resultItem);
    }

    public void clickKetQuaDauTien(){
        click(resultItem);
    }

    public boolean hienThiKhongCoDuLieu(){
        return isElementDisplayed(noDataMessage);
    }



    public void scrollPage(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
    }


    public String getAlertMessage(){

        Alert alert = driver.switchTo().alert();
        String message = alert.getText();
        alert.accept();
        return message;
    }

}