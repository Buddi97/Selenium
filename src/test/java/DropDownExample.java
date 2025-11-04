import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DropDownExample {

    WebDriver driver;

   @BeforeMethod
    public void OpenBrowser(){
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    @Test
    public  void dropDownTest(){

        //1.1-Ways of select values in basic dropdown
        driver.get("https://leafground.com/select.xhtml");
        WebElement dropDown = driver.findElement(By.xpath("//select[@class='ui-selectonemenu']"));
        Select select = new Select(dropDown);
        select.selectByIndex(1);
        select.selectByVisibleText("Playwright");

        //1.2-Get the number of dropdown options
        List<WebElement> options  = select.getOptions();
        //Generics
        int size = options.size();
        System.out.println("number of element " + size);

        for (WebElement element:options){
            System.out.println(element.getText());
        }

        //1.3-using sendKeys select dropdown value
        dropDown.sendKeys("Puppteer");

        //1.4-Selecting value in a boostrap dropdown
        WebElement dropdownBoostrap = driver.findElement(By.xpath("//div[@id='j_idt87:country']"));
        dropdownBoostrap.click();
        List<WebElement> lists = driver.findElements(By.xpath("//ul[@id='j_idt87:country_items']/li"));
        for (WebElement element: lists){
            String dropDownvalue =element.getText();
            if (dropDownvalue.equals("USA")){
                element.click();
                break;
            }
        }
    }



     //2-Google Search - pick a value from suggestion
    @Test public void Google() throws InterruptedException {
       driver.get("https://www.google.com/");
       driver.findElement(By.name("q")).sendKeys("palith");
       Thread.sleep(2000);
       List<WebElement> google = driver.findElements(By.xpath("//ul[@role='listbox']/li//div[@class='wM6W7d']"));
        System.out.println(google.size());
        for (WebElement element :google){
            System.out.println(element.getText());
        }
    }

     //3-Handle Hidden auto suggesion drop down and search using DOM Debugger Trick
}
