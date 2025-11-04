import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class windowExample {

    WebDriver driver;

    @BeforeMethod
    public void OpenGoogle() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/window.xhtml");
        Thread.sleep(3000);
    }

    @Test
    public void windowTests() throws InterruptedException {
        //1-Click and confirm new window opens

        String oldWindow = driver.getWindowHandle();
        System.out.println("Parent Window : " + oldWindow);

        WebElement openButton = driver.findElement(By.xpath("//button[@id='j_idt88:new']"));
        openButton.click();
        Thread.sleep(3000);

        Set<String> handles =  driver.getWindowHandles();
        System.out.println("Handle siz  " + handles.size());
//
//        //first method - using foreach loop
//
//        for (String newWindow : handles){
//            System.out.println(newWindow);
//            driver.switchTo().window(newWindow);
//            System.out.println("page title is : " + driver.getTitle());
//        }
//
//        driver.close();
//
//        driver.switchTo().window(oldWindow);
//
//       WebElement openButton1 = driver.findElement(By.xpath("//button[@id='j_idt88:new']"));
//        boolean openButtonVisibility = openButton1.isDisplayed();
//        System.out.println("Open button visibility " + openButtonVisibility);


        //second method - using List
        List<String> list = new ArrayList<String>(handles); //converting set to the list
        if(list.size() > 1 ){
            driver.switchTo().window(list.get(1));
            System.out.println("Child tab title is :" + driver.getTitle());
            driver.close();
            driver.switchTo().window(oldWindow);
        }

        WebElement openButton1 = driver.findElement(By.xpath("//button[@id='j_idt88:new']"));
        boolean openButtonVisibility = openButton1.isDisplayed();
        System.out.println("Open button visibility " + openButtonVisibility);

        //2-Find the number of open tabs
        WebElement multiwindowButton = driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt91\"]/span"));
        multiwindowButton.click();
        Thread.sleep(3000);

        Set<String> multiWIndows = driver.getWindowHandles();
        int howmanyWindows = multiWIndows.size();
        System.out.println("howmany windows " + howmanyWindows);

        //3-close all windows except primary

        WebElement dontclosebutton = driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt93\"]/span[2]"));
        dontclosebutton.click();
        Thread.sleep(3000);

        Set<String> newWindowsHandles = driver.getWindowHandles();
        for(String allwindows : newWindowsHandles){
            if(!allwindows.equals(oldWindow)){
                driver.switchTo().window(allwindows);
                driver.close();
            }
        }

//        driver.switchTo().window(oldWindow);
//        driver.close();


        //4-Wait for new tabs to Open
//
//        WebElement waitforWindows = driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt95\"]/span"));
//        waitforWindows.click();
//        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        webDriverWait.until(ExpectedConditions.numberOfWindowsToBe(3));
//
//        int howmanyWindows2 = driver.getWindowHandles().size();
//        if(howmanyWindows2 ==3 ){
//            System.out.println("Able to see three windows");
//        }else {
//            System.out.println("There is no windows in this one");
//        }


        driver.quit();
    }
}
