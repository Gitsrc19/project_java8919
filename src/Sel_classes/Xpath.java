package Sel_classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
    static void main(String[] args) {
        WebDriver dr=new ChromeDriver();
        dr.manage().window().maximize();
        dr.get("https://demowebshop.tricentis.com/books");
        dr.findElement(By.xpath("//a[text()='Computing and Internet']/../..//input[@value='Add to cart']")).click();

       // dr.findElement(By.xpath("//p[contains(text(),'Feel free to shop around and explore everything.')]"));
    }
}
