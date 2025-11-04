import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class LinkExample {

    WebDriver driver;

    @BeforeMethod
    public void OpenLinkTestPage(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/link.xhtml;jsessionid=node017q0i5jjidwy0do3mijw330xm8050086.node0");
    }

    @Test
    public void LinkTests() {

        //1-take me to dashboard
        WebElement homeLink = driver.findElement(By.linkText("Go to Dashboard"));
        homeLink.click();
        driver.navigate().back();

        //2-find my destination
        WebElement wheretoGo = driver.findElement(By.partialLinkText("Find the URL without clicking me."));
        String path = wheretoGo.getAttribute("href");
        System.out.println("This link going to " + path);

        //3-am i have broken link
        WebElement brokenLink = driver.findElement(By.linkText("Broken?"));
        brokenLink.click();

        String title = driver.getTitle();
        if(title.contains("404")){
            System.out.println("This is broken");
        }else {
            System.out.println("This is not broken");
        }

        driver.navigate().back();


        //4-duplicate link
        WebElement homeLink1 = driver.findElement(By.linkText("Go to Dashboard"));
        homeLink1.click();
        driver.navigate().back();

        //5-count page link
        List<WebElement> countfulloageLink =  driver.findElements(By.tagName("a"));
        int pageLinkCOunt = countfulloageLink.size();
        System.out.println("Page full link count: " + pageLinkCOunt);

        //6-count layout link
        WebElement layoutElement = driver.findElement(By.className("layout-main-content"));
        List<WebElement> countOfLayoutLinks = layoutElement.findElements(By.tagName("a"));
        System.out.println("Page link count: " + countOfLayoutLinks.size());
    }
}
