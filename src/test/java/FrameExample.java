import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FrameExample {
    WebDriver driver;

    @BeforeMethod
    public void OpenWondows(){
        driver =  new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/frame.xhtml");
    }

    @Test
    public void FrameTest(){

        //Click me (Inside frame)
        driver.switchTo().frame()));
        WebElement clickme = driver.findElement(By.xpath("//*[@id=\"Click\"]"));
        clickme.click();

        String afterClick = clickme.getText();
        System.out.println("After Click: " + afterClick);


        //Click me (Inside Nested frame)




        //How many frames in this page
    }
}
