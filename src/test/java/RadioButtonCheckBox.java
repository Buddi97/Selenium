import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class RadioButtonCheckBox {

    WebDriver driver;

    @BeforeMethod
    public void openGoogle(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void radioTest(){
        //Radio
        //1-FInd the default select radio button
        driver.get("https://leafground.com/radio.xhtml");
        boolean chromeradioOption = driver.findElement(By.id("j_idt87:console2:0")).isSelected();
        // Corrected Line
        boolean firefoxradioOption = driver.findElement(By.id("j_idt87:console2:1")).isSelected();
        boolean safariradioOption = driver.findElement(By.id("j_idt87:console2:2")).isSelected();
        boolean edgeradioOption =  driver.findElement(By.id("j_idt87:console2:3")).isSelected();

        if (chromeradioOption){
            String chromeText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:0']")).getText();
            System.out.println("default select radio button :" + chromeText);
        } else if (firefoxradioOption) {
            String fireText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:1']")).getText();
            System.out.println("default select radio button :" + fireText);
        } else if (safariradioOption) {
            String safariText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:2']")).getText();
            System.out.println("default select radio button :" + safariText);
        }else if (edgeradioOption){
            String edgeText = driver.findElement(By.xpath("//label[@for='j_idt87:console2:3']")).getText();
            System.out.println("default selected radio button : " + edgeText);
        }

//        List<WebElement> radioElements = driver.findElements(By.xpath("//table[@id='j_idt87:console2']//td//input"));
//        int radioCount = radioElements.size();
//        System.out.println("Radio size" + radioCount);
//
//        int index = -1;
//
//        for (WebElement radioElement : radioElements){
//            index++;
//            if (radioElement.isSelected()){
//                WebElement defaultSelectedRadioButton = driver.findElement(By.xpath("//label[@for='j_idt87:console2:"+index+"']"));
//                String defaultSelectedRadioButtonText = defaultSelectedRadioButton.getText();
//                System.out.println("default selected radio button" + defaultSelectedRadioButtonText);
//                break;
//            }
//        }


        //2-Select the age group(only if not selected
        WebElement myAgeGroup = driver.findElement(By.id("j_idt87:age:0"));
        boolean isChecked = myAgeGroup.isSelected();
        if (!isChecked){
//            myAgeGroup.click();
            driver.findElement(By.xpath("//label[@for='j_idt87:age:0']")).click();
        }

        String myAge = "1-20 years";

        List<WebElement> ageGroup = driver.findElements(By.xpath("//div[@id='j_idt87:age']//label"));

        for (WebElement element : ageGroup){
            String ageGroupText = element.getText();
            if (ageGroupText.equals(myAge)){
                WebElement myAgeRadioOption  = driver.findElement(By.xpath("//label[text()='"+ageGroupText+"']/parent::div//input"));
                if (!myAgeRadioOption.isSelected()){
                    element.click();
                }
                break;
            }
        }


    }

    @Test
    public void checkBox(){
        //Check box
        //1-Selec wanted checkboxes and veryfying those checkboxes selected status
        driver.get("https://leafground.com/checkbox.xhtml");
        List<WebElement> checkBoxList = driver.findElements(By.xpath("//table[@id=\"j_idt87:basic\"]//label"));
        for (WebElement element : checkBoxList){
            if (!(element.getText().equals("Others"))){
                element.click();
            }
        }
        for (int i=1; i<checkBoxList.size(); i++){
            boolean checkBoxStatus = driver.findElement(By.xpath("(//table[@id='j_idt87:basic']//input)[" + i + "]")).isSelected();
            System.out.println("checkBox " + i  + "selected status is : " + checkBoxStatus);
        }
    }
}
