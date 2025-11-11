import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToActiveWindow {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\mguimaraes\\chromedriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/switch-window");

        WebElement newTabButton = driver.findElement(By.id("new-tab-button"));
        newTabButton.click();

        String OriginalHandle = driver.getWindowHandle();
        for (String handle1 : driver.getWindowHandles()){
            driver.switchTo().window(handle1);
        }
        driver.switchTo().window(OriginalHandle);
        Thread.sleep(2000);
        driver.quit();
    }
}
