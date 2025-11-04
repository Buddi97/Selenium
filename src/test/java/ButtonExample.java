import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;

public class ButtonExample {

    WebDriver driver;

    @BeforeMethod
    public void OpenLinkBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/button.xhtml");
    }

    @Test
    public void buttonTests(){
        //1-Click and confirm title
        driver.findElement(By.xpath("//button[@id='j_idt88:j_idt90']"));
        String expectedTitle = "Dashboard";
        String actualTitle = driver.getTitle();
        if(expectedTitle.equals(actualTitle)){
            System.out.println("Test Passed");
        }else {
            System.out.println("Test Failed");
        }



        //2-Find the position of the Submit Button
        driver.navigate().back();
        WebElement Submit = driver.findElement(By.id("j_idt88:j_idt94"));
        Point xyPoint = Submit.getLocation();
        int x = xyPoint.getX();
        int y = xyPoint.getY();
        System.out.println("x: " + x + " y: " + y);

        //3-Find the save Button Color
        WebElement buttonColor = driver.findElement(By.id("j_idt88:j_idt96"));
        String color = buttonColor.getCssValue("background-color");
        System.out.println("color: " + color);

        //find the height and width of this button
        WebElement size = driver.findElement(By.id("j_idt88:j_idt98"));
        int height =size.getSize().getHeight();
        int width =size.getSize().getWidth();
        System.out.println("height: " + height + " width: " + width);


    }
}
