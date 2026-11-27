package Sel_classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class csss01 {
    static void main(String[] args) {
        WebDriver dr= new ChromeDriver();
        dr.manage().window().maximize();
        dr.get("https://demowebshop.tricentis.com/register");
       // dr.findElement(By.cssSelector("input[value='Register']")).click();
        dr.findElement(By.cssSelector("input[data-val-required$='required.']"));

    }
}
