package baotang.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class GopY_Page {

    public By txtHoTen = By.name("full_name");

    public By txtSDT = By.id("phone_number");

    public By txtEmail = By.id("email");

    public By txtNoiDung = By.id("content");

    public By btnGui = By.id("btn_save");

    public By successMessage = By.id("flash-alert");

    public By errorHoTen = By.xpath("//*[contains(text(),'Họ và tên')]");

    public By emptyEmail = By.xpath("//*[contains(text(),'Email')]");
    public By errorEmail = By.id("email-error");

    public By errorNoiDung = By.id("content-error");

}


