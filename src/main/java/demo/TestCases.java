package demo;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-infobars");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // TODO: Write Test Cases Here

    public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        driver.get("https://stackoverflow.com/");
        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentURL);
        if (currentURL.contains("stackoverflow")) {
            System.out.println("URL contains stackoverflow");
        } else {
            System.out.println("URL does not contain stackoverflow");
        }
        System.out.println("End Test case: testCase01");
        Thread.sleep(5000);
    }

    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        // driver.get("https://stackoverflow.com/questions");
        Thread.sleep(15000);
        WebElement searchBox = driver.findElement(By.xpath("//*[@id='search']/div/input"));
        searchBox.sendKeys("Python list comprehension");
        searchBox.submit();
        Thread.sleep(30000);
        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentURL);
        if (currentURL.contains("Python+list+comprehension")) {
            System.out.println("Python list comprehension are not displayed");
        } else {
            System.out.println("Python list comprehension are displayed");
        }
        System.out.println("End Test case: testCase02");
        Thread.sleep(5000);
    }

    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://stackoverflow.com/questions");
        Thread.sleep(5000);
        WebElement tagsMenu = driver.findElement(By.xpath("//a[@href='/tags']"));
        tagsMenu.click();
        Thread.sleep(5000);
        WebElement tagSearchBox = driver.findElement(By.xpath("//input[@id='tagfilter']"));
        tagSearchBox.sendKeys("javascript");
        Thread.sleep(5000);
        WebElement javascriptTag = driver.findElement(By.xpath("//a[text()='javascript']"));
        String tagText = javascriptTag.getText();
        System.out.println("Tag Text: " + tagText);
        javascriptTag.click();
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("tagged/javascript")) {
            System.out.println("Only javascript tagged questions are displayed");
        } else {
            System.out.println("javascript tagged questions are not displayed");
        }
        Thread.sleep(5000);
        System.out.println("End Test case: testCase03");
    }

    public void testCase04() throws InterruptedException {
        System.out.println("Start Test case: testCase04");
        driver.get("https://stackoverflow.com/questions");
        Thread.sleep(15000);
        WebElement moreButton = driver.findElement(By.xpath("(//button[@type='button'])[4]"));
        moreButton.click();
        Thread.sleep(5000);
        WebElement scoreButton = driver.findElement(By.xpath("//a[contains(@href,'tab=Votes')]"));
        scoreButton.click();
        Thread.sleep(5000);
        System.out.println("Score sorting selected");
        List<WebElement> votes = driver.findElements(By.xpath("//span[@itemprop='upvoteCount']"));
        boolean sorted = true;
        for (int i = 0; i < 4; i++) {
            int current = Integer.parseInt(votes.get(i).getText().trim());
            int next = Integer.parseInt(votes.get(i + 1).getText().trim());
            System.out.println(current + " >= " + next);
            if (current < next) {
                sorted = false;
                break;
            }
        }
        if (sorted) {
            System.out.println("Questions are sorted in descending order of score");
        } else {
            System.out.println("Questions are NOT sorted in descending order");
        }
        Thread.sleep(5000);
        System.out.println("End Test case: testCase04");
    }

}
