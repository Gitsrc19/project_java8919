package Sel_classes;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import  java.util.*;


public class Day4 {
    static void main(String[] args){
        WebDriver dr=new ChromeDriver();
        dr.get("https://demowebshop.tricentis.com/");
        dr.manage().window().maximize();
        dr.findElement(By.linkText("Log in")).click();
        dr.findElement(By.name("Email")).sendKeys("abc@gmail.com");
        dr.findElement(By.id("Password")).sendKeys("abc@123");
        dr.findElement(By.partialLinkText("Books")).click();


    }
}
