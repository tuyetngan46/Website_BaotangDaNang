package tests;

import baotang.pages.DieuHuong_Page;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DieuHuong_Form {
    public static void verifyMenu(DieuHuong_Page page, String menu){
        Assert.assertTrue(page.isMenuDisplayed(menu));
    }

    public static void verifySubMenu(DieuHuong_Page page, String menu, String subMenu){
        page.hoverMenu(menu);
        Assert.assertTrue(page.isSubMenuDisplayed(menu, subMenu));
    }
    public static void verifyThanhDienHai(DieuHuong_Page page, String menu, String subMenu){
        page.hoverMenu(menu);
        Assert.assertTrue(page.isSubMenuDisplayed(menu, subMenu));
        hoverBaoTangSubmenu(page, menu);
    }

    public static void runBaoTangMenu(WebDriver driver, DieuHuong_Page homePage, String menuName, String url){
        homePage.hoverMenu(menuName);
        if(menuName.contains("Bài chòi")){
            if(url.contains("cong-trinh") || url.contains("kich-ban") ||
                    url.contains("audio") || url.contains("video") ||
                    url.contains("tai-lieu-khac")){
                homePage.hoverSubMenu(menuName, "Tài liệu số");
            }
            if(url.contains("dao-cu") || url.contains("nhac-cu") ||
                    url.contains("trang-phuc")){
                System.out.println("Hover submenu: Hiện vật");
                homePage.hoverSubMenu(menuName, "Hiện vật");
            }
        }
        else if(menuName.contains("Bảo tàng") || menuName.contains("Thành Điện Hải")){
            if(url.contains("hien-vat") || url.contains("phim-tu-lieu")){
                homePage.hoverSubmenuHienVatPhim();
            }
        }
        homePage.clickMenuByUrl(menuName, url);
        Assert.assertTrue(driver.getCurrentUrl().contains(url));
        driver.navigate().back();
    }

    public static void runMenu(WebDriver driver, DieuHuong_Page homePage, String menuName, String url){
        homePage.hoverMenu(menuName);
        homePage.clickMenuByUrl(menuName,url);
        Assert.assertTrue(driver.getCurrentUrl().contains(url));
        driver.navigate().back();
    }


    public static void hoverBaoTangSubmenu(DieuHuong_Page homePage, String menuName){
        homePage.hoverMenu(menuName);
        String[] subMenusLevel2 = {DieuHuong_Page.KHONG_GIAN, DieuHuong_Page.HOAT_DONG, DieuHuong_Page.DICH_VU, DieuHuong_Page.HIENVAT_TULIEU
        };
        for(String submenu : subMenusLevel2){
            Assert.assertTrue(homePage.isSubMenuDisplayed(menuName, submenu));
        }
        homePage.hoverSubmenuHienVatPhim();
        String[] subMenusLevel3 = {DieuHuong_Page.HIEN_VAT, DieuHuong_Page.TU_LIEU
        };
        for(String submenu : subMenusLevel3){
            Assert.assertTrue(homePage.isSubMenuDisplayed(menuName, submenu));
        }
    }
}