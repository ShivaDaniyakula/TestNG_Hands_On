package WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagination {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        WebElement searchBox = driver.findElement(By.xpath("//textarea[@name='q']"));
        searchBox.sendKeys("Selenium");
        searchBox.submit();

        Thread.sleep(10000); // You can use WebDriverWait here for better control

        // Print number of visible pagination elements
        List<WebElement> pages = driver.findElements(By.xpath("//table[@role='presentation']//td"));
        System.out.println("Number of visible page elements: " + pages.size());

        // Print all the pagination elements' text
        for (int i = 1; i < pages.size(); i++) {
            String pageText = pages.get(i).getText();
            System.out.println("Page " + (i + 1) + ": " + pageText);
        }

        // Optionally, click on "Next" if available
        WebElement nextBtn = driver.findElement(By.xpath("//span[normalize-space()='Next']"));
        if (nextBtn.isDisplayed()) {
            System.out.println("Clicking on Next...");
            nextBtn.click();
        }

        // Add your logic for handling multiple pages if needed
        driver.quit();
    }
}
