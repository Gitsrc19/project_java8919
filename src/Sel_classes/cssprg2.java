package Sel_classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssprg2 {
    static void main(String[] args) {
        WebDriver dr=new ChromeDriver();
        dr.manage().window().maximize();
        dr.get("https://demowebshop.tricentis.com/login");
        dr.findElement(By.cssSelector("#Email")).sendKeys("abc@gmail.com");
        dr.findElement(By.cssSelector(".password")).sendKeys("abc@123");
        dr.findElement(By.cssSelector("input[value='Log in']")).click();

    }
}
