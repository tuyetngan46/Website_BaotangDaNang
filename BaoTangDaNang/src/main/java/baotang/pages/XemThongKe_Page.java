package baotang.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class XemThongKe_Page extends BasePage {
    public XemThongKe_Page(WebDriver driver){
        super(driver);
    }
    public By thongKeSection = By.xpath("//h2[contains(text(),'Thống kê truy cập')]");
    public By tongLuotTruyCap = By.xpath("//small[contains(text(),'Tổng lượt truy cập')]/following-sibling::b");
    public By homQua = By.xpath("//small[contains(text(),'Hôm qua')]/following-sibling::b");
    public By homNay = By.xpath("//small[contains(text(),'Hôm nay')]/following-sibling::b");
    public By tuanTruoc = By.xpath("//small[contains(text(),'Tuần trước')]/following-sibling::b");
    public By tuanNay = By.xpath("//small[contains(text(),'Tuần này')]/following-sibling::b");
    public By thangTruoc = By.xpath("//small[contains(text(),'Tháng trước')]/following-sibling::b");
    public By thangNay = By.xpath("//small[contains(text(),'Tháng này')]/following-sibling::b");
    public By dangTrucTuyen = By.xpath("//small[contains(text(),'Đang trực tuyến')]/following-sibling::b");

    public void scrollToThongKe(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                driver.findElement(thongKeSection)
        );
    }
}
