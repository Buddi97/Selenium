import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxExample {

    WebDriver driver;

    @BeforeMethod
    public void OpenLinkTestPage(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/input.xhtml");
    }

    @Test
    public void TextBoxTests(){
        //1-Type your name
        WebElement name = driver.findElement(By.id("j_idt88:name"));
        name.sendKeys("Buddika Kariyawasam");

        //2-Append country to this city
        WebElement country = driver.findElement(By.id("j_idt88:j_idt91"));
        country.sendKeys("Sri Lanka");

        //3-verify if text box is disabled
        boolean enabled = driver.findElement(By.name("j_idt88:j_idt93")).isEnabled();
        System.out.println("text is enabled" + enabled);

        //4-Clear the typed text
        WebElement clear = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt95']"));
        clear.clear();

        //5-Retrieve the typed text
        WebElement Text = driver.findElement(By.id("j_idt88:j_idt97"));
        String value = Text.getAttribute("value");
        System.out.println("value is " + value);

        //6-Type email and Tap. Confirm control moved to next attempt
        WebElement email = driver.findElement(By.id("j_idt88:j_idt97"));
        email.sendKeys("prabathb792@gmail.com" + Keys.TAB+ "Control confirm" );

    }
}
