package baotang.pages;

import baotang.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class DieuHuong_Page extends BasePage {

    public DieuHuong_Page(WebDriver driver) {
        super(driver);
    }
    public static final String GIOI_THIEU = "Giới thiệu";
    public static final String LICH_SU = "Lịch sử hình thành";
    public static final String CHUC_NANG = "Chức năng nhiệm vụ";
    public static final String CO_CAU = "Cơ cấu tổ chức";
    public static final String LICH_SU_URL = "lich-su-hinh-thanh";
    public static final String CHUC_NANG_URL = "chuc-nang-nhiem-vu";
    public static final String CO_CAU_URL = "co-cau-to-chuc";
    public static final String TIN_TUC = "Tin tức";
    public static final String TIN_TUC_URL = "tin-tuc";

    public static final String BAO_TANG_1 = "Bảo tàng cơ sở 1";
    public static final String KHONG_GIAN = "Không gian trưng bày";
    public static final String HOAT_DONG = "Hoạt động nghiệp vụ";
    public static final String DICH_VU = "Dịch vụ";
    public static final String HIENVAT_TULIEU = "Hiện vật và phim tư liệu";
    public static final String HIEN_VAT = "Hiện vật";
    public static final String TU_LIEU = "Phim tư liệu";
    public static final String KHONG_GIAN_URL = "khong-gian-trung-bay";
    public static final String HOAT_DONG_URL = "hoat-dong-nghiep-vu";
    public static final String DICH_VU_URL = "dich-vu";
    public static final String HIEN_VAT_URL = "hien-vat";
    public static final String TU_LIEU_URL = "phim-tu-lieu";

    public static final String BAO_TANG_2 = "Bảo tàng cơ sở 2";
    public static final String BAO_TANG_MT = "Bảo tàng Mỹ thuật";

    public static final String THANH_DIEN_HAI = "Thành Điện Hải";
    public static final String TT_GIOI_THIEU = "Thông tin giới thiệu";
    public static final String TT_GIOI_THIEU_URL = "thong-tin-gioi-thieu";
    public static final String BAI_CHOI = "Bài chòi xứ quảng";
    public static final String GIOI_THIEUBC = "Giới thiệu về Bài chòi";
    public static final String GIOI_THIEUBC_URL = "gioi-thieu-ve-bai-choi";
    public static final String HOAT_DONGCM = "Hoạt động chuyên môn";
    public static final String HOAT_DONGCM_URL = "hoat-dong-chuyen-mon";
    public static final String CAU_LB = "Câu lạc bộ";
    public static final String CAU_LB_URL = "cau-lac-bo";
    public static final String TL_SO = "Tài liệu số";
    public static final String CONG_TRINH = "Công trình nghiên cứu";
    public static final String CONG_TRINH_URL = "tai-lieu-so/cong-trinh-nghien-cuu";
    public static final String KICH_BAN = "Kịch bản – Bài bản";
    public static final String KICH_BAN_URL = "tai-lieu-so/kich-ban-bai-ban";
    public static final String AUDIO= "Audio";
    public static final String AUDIO_URL= "bai-choi-xu-quang/phim-tu-lieu";
    public static final String VIDEO= "Phim tư liệu Bài chòi xứ Quảng";
    public static final String VIDEO_URL= "bai-choi-xu-quang/phim-tu-lieu";
    public static final String TL_KHAC= "Tài liệu khác";
    public static final String TL_KHAC_URL= "tai-lieu-so/tai-lieu-khac";
    public static final String DAO_CU = "Đạo cụ";
    public static final String DAO_CU_URL = "hien-vat/dao-cu";
    public static final String NHAC_CU = "Nhạc cụ";
    public static final String NHAC_CU_URL = "hien-vat/nhac-cu";
    public static final String TRANG_PHUC = "Trang phục";
    public static final String TRANG_PHUC_URL = "hien-vat/trang-phuc";
    public static final String DU_KHACH = "Du khách";
    public static final String THONG_TINCB = "Thông tin cần biết / Information";
    public static final String THONG_TINCB_URL = "thong-tin-can-biet";
    public static final String SU_KIEN = "Sự kiện / Events";
    public static final String SU_KIEN_URL = "su-kien";
    public static final String GOP_Y = "Góp ý / Feedback";
    public static final String GOP_Y_URL = "gop-y";

    private By submenuHienVatPhim = By.linkText("Hiện vật và phim tư liệu");
    private By breadcrumb = By.className("breadcrumb-list");
    private By breadcrumbHome = By.linkText("Trang chủ");

    public void hoverMenu(String menuName){
        By menu = By.xpath("//a[normalize-space()='" + menuName + "']");
        WebElement element = waitForElement(menu);
        new Actions(driver)
                .moveToElement(element)
                .pause(Duration.ofMillis(500))
                .perform();
    }

    public void hoverSubMenu(String menuName, String subMenuName){
        By submenu = By.xpath(
                "//a[normalize-space()='" + menuName + "']" +
                        "/following-sibling::ul//a[normalize-space()='" + subMenuName + "']"
        );
        WebElement element = waitForElement(submenu);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public boolean isMenuDisplayed(String menuName){
        By menu = By.xpath("//a[contains(text(),'" + menuName + "')]");
        return waitForElement(menu).isDisplayed();
    }

    public boolean isSubMenuDisplayed(String menuName, String subMenuName){
        By submenu = By.xpath(
                "//a[normalize-space()='" + menuName + "']" +
                        "/following-sibling::ul//a[normalize-space()='" + subMenuName + "']"
        );
        return waitForElement(submenu).isDisplayed();
    }

    public void clickMenuByUrl(String menuName, String url){
        By locator = By.xpath(
                "//a[contains(text(),'" + menuName + "')]/following-sibling::ul//a[contains(@href,'" + url + "')]"
        );
        WebElement element = waitForElement(locator);
        element.click();
    }

    public void clickMenuByText(String menuName){
        By menu = By.xpath("//a[contains(text(),'" + menuName + "')]");
        click(menu);
    }

    public void openHomePage(){
        driver.get(Config.BASE_URL);
    }

    public void hoverSubmenuHienVatPhim(){
        WebElement element = waitForElement(submenuHienVatPhim);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public boolean isBreadcrumbDisplayed(){
        return waitForElement(breadcrumb).isDisplayed();
    }

    public boolean isBreadcrumbContains(String text){
        List<WebElement> items = driver.findElements(breadcrumb);
        for(WebElement item : items){
            if(item.getText().contains(text)){
                return true;}}
            return false;
        }

    public void clickBreadcrumbHome(){
            click(breadcrumbHome);
        }
    }
