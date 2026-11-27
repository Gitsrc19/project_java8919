package Sel_classes;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class day4_List {
    static void main(String[] args) {
        WebDriver dr=new ChromeDriver();
        dr.get("https://demowebshop.tricentis.com/");
        dr.manage().window().maximize();
        List<WebElement> link=dr.findElements(By.tagName("img"));
        System.out.println(link.size());

        for(WebElement l :link){
            System.out.println(l.getText()+" = "+l.getAttribute("src"));

        }
    }
}
