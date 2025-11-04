import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertExample {

    WebDriver driver;

    @BeforeMethod
    public void OpenGoogle(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/alert.xhtml");
    }

    @Test
    public void alertTests() throws InterruptedException {

        //1-Alert (Simple dialog)
        WebElement alertBox = driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt91\"]"));
        alertBox.click();
        Alert alert1 = driver.switchTo().alert(); // driver.switchTo().alert.accept();
        Thread.sleep(4000);
        alert1.accept();

        //2-Alert (Confirm Dialog)
        WebElement confirmBox = driver.findElement(By.id("j_idt88:j_idt93"));
        confirmBox.click();
        Alert alert2 = driver.switchTo().alert();
        Thread.sleep(4000);
        alert2.dismiss();


        //3-Alert (Prompt dialog)
        WebElement promBox = driver.findElement(By.id("j_idt88:j_idt104"));
        promBox.click();
        Alert alert3 = driver.switchTo().alert();
        Thread.sleep(4000);
        String alertText = alert3.getText();
        System.out.println("Alert test is " + alertText);
        alert3.sendKeys("My name is Buddika Kariyawasam");
        alert3.accept();

    }
}
