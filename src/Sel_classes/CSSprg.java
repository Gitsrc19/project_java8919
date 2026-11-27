package Sel_classes;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;


public class CSSprg {
    static void main(String[] args) throws InterruptedException {
        WebDriver dr=new ChromeDriver();
        dr.get("https://demowebshop.tricentis.com/books");
        dr.manage().window().maximize();
        List< WebElement> list = dr.findElements(By.className("button-2"));
        for(WebElement i : list){
            i.click();
            Thread.sleep(500);


        }

    }
}
