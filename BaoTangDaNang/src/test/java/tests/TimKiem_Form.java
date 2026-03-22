package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import baotang.pages.TimKiem_Page;
public class TimKiem_Form {


    public static void checkSearchValid(WebDriver driver, TimKiem_Page timKiemPage, String url, String keyword){
        driver.get(url);
        timKiemPage.timKiem(keyword);
        Assert.assertTrue(timKiemPage.ketQuaHienThi(), "Không hiển thị kết quả tìm kiếm");
    }

    public static void checkClickSearchResult(WebDriver driver, TimKiem_Page timKiemPage, String url, String keyword){
        driver.get(url);
        timKiemPage.timKiem(keyword);
        timKiemPage.clickKetQuaDauTien();
        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL sau khi click: " + currentUrl);
        Assert.assertNotEquals(currentUrl, url, "Không chuyển sang trang chi tiết");
    }

    public static void checkSearchInvalid(WebDriver driver, TimKiem_Page timKiemPage, String url, String keyword){
        driver.get(url);
        timKiemPage.timKiem(keyword);
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(timKiemPage.hienThiKhongCoDuLieu(), "Không hiển thị thông báo 'Không có dữ liệu'");
    }

    public static void checkSearchEmptyKeyword(WebDriver driver, TimKiem_Page timKiemPage, String url){
        driver.get(url);
        timKiemPage.clickSearch();
        String alertMessage = timKiemPage.getAlertMessage();
        Assert.assertEquals(alertMessage, "Vui lòng nhập từ khóa tìm kiếm!", "Thông báo alert không đúng");
    }

    public static void checkScrollSearchResult(WebDriver driver, TimKiem_Page timKiemPage, String url, String keyword){
        driver.get(url);
        timKiemPage.timKiem(keyword);
        Assert.assertTrue(timKiemPage.ketQuaHienThi(), "Không hiển thị kết quả tìm kiếm");
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        timKiemPage.scrollPage();
    }
}