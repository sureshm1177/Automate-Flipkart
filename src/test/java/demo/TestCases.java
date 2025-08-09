package demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers obj = new Wrappers();
    WebDriverWait wait;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */
    /*
     * testCase01: Go to www.flipkart.com. Search "Washing Machine". Sort by
     * popularity and print the count of items with rating less than or equal to 4
     * stars.
     */

    @Test
    public void testCase01() throws InterruptedException {

        driver.get("http://www.flipkart.com/");
        System.out.println("wait 1");
        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));

        obj.searchProduct(searchBox, "Washing Machine");
        System.out.println("wait 2");
        Thread.sleep(3000);

        WebElement sortByPopularity = driver.findElement(By.xpath("//div[text() = 'Popularity']"));
        wait.until(ExpectedConditions.elementToBeClickable(sortByPopularity));
        obj.clickOnElement(driver, sortByPopularity);
        System.out.println("wait 3");
        Thread.sleep(3000);

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class = 'Y1HWO0']/div")));
        List<WebElement> contentList = driver.findElements(By.xpath("//span[@class = 'Y1HWO0']/div"));

        List<Double> newList = new ArrayList<>();

        for (WebElement star : contentList) {
            newList.add(Double.parseDouble(star.getText().trim()));
        }

        Iterator<Double> iterator = newList.iterator();

        while (iterator.hasNext()) {
            Double temp = iterator.next();
            if (temp > 4) {
                iterator.remove(); // removes rating greated than 4 .
            }
        }

        System.out.println("count of items with rating less than or equal to 4 stars : " + newList.size());

    }

    /*
     * testCase02: Search "iPhone", print the Titles and discount % of items with
     * more than 17% discount
     */
    @Test
    public void testCase02() throws InterruptedException {

        WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));

        obj.searchProduct(searchBox, "iPhone");
        System.out.println("wait 4");
        Thread.sleep(5000);

        List<WebElement> productCards = driver.findElements(By.xpath("//div[@class = 'tUxRFH']"));

        for (WebElement card : productCards) {
            try {
                WebElement titleElement = card.findElement(By.xpath(".//div[@class = 'KzDlHZ']"));
                WebElement discountElement = card.findElement(By.xpath(".//div[@class = 'UkUFwK']/span"));

                String title = titleElement.getText().trim(); // e.g., " Washing Machine"
                String discountText = discountElement.getText().trim(); // e.g., "6% off"

                // Split to extract numeric discount
                String discountValue = discountText.split("%")[0].trim(); // Gets "6"
                int discount = Integer.parseInt(discountValue);

                if (discount > 17) {
                    System.out.println("Title: " + title + " | Discount: " + discountText);
                }

            } catch (Exception e) {
                // Skip this card if any element is missing
                continue;
            }
        }

    }

    /*
     * testCase03: Search "Coffee Mug", select 4 stars and above, and print the
     * Title and image URL of the 5 items with highest number of reviews
     */

    static class product {

        WebElement element;
        int reviews;

        product(WebElement element, int reviews) {
            this.element = element;
            this.reviews = reviews;
        }
    }

    @Test
    public void testCase03() throws InterruptedException {

        WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));

        obj.searchProduct(searchBox, "Coffee Mug");
        System.out.println("wait 4");
        Thread.sleep(5000);

        WebElement customerRatings = driver.findElement(By.xpath("//div[text()='4★ & above']/preceding-sibling::div"));
        obj.clickOnElement(driver, customerRatings);
        Thread.sleep(5000);

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class = 'slAVV4']")));
        List<WebElement> productCard = driver.findElements(By.xpath("//div[@class = 'slAVV4']"));

        WebElement rating;
        int reviewCount;
        String raw;
        Double ratings;
        List<product> products = new ArrayList<>(); // instantiating an arraylist of product object

        for (WebElement card : productCard) {

            try {

                Thread.sleep(1000);
                // wait.until(ExpectedConditions.visibilityOf(card.findElement(By.xpath(".//div[@class
                // = 'XQDdHH']"))));

                rating = card.findElement(By.xpath(".//div[@class = 'XQDdHH']")); // finding the webelment of the star
                                                                                  // rating
                System.out.println("printing rating : " + rating.getText());

                // wait.until(ExpectedConditions.visibilityOf(card.findElement(By.xpath("//span[@class
                // = 'Wphh3N']"))));
                raw = card.findElement(By.xpath(".//span[@class = 'Wphh3N']")).getText(); // fetching the webelement of
                                                                                          // the reviews and extracting
                                                                                          // the string text
                reviewCount = Integer.parseInt(raw.replaceAll("[(),]", "")); // converting the string into int and also
                                                                             // remove the unneccary format.

                ratings = Double.parseDouble(rating.getText().trim());

                if (ratings >= 4) {

                    System.out.println("review count : " + reviewCount);

                    product p = new product(card, reviewCount); // instantiating product class and passing parameters to
                                                                // the constructor
                    products.add(p); // product object to the products arraylist.
                }

            } catch (org.openqa.selenium.NoSuchElementException e) {
                // Child element missing, skip this card and continue
                System.out.println("Rating or review element not found in this card, skipping...");
            } catch (NumberFormatException e) {
                // Handle invalid number format if needed
                System.out.println("Invalid rating or review format, skipping...");
            }
        }

        // Sort products by review count (descending)
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {
                if (products.get(i).reviews < products.get(j).reviews) {
                    product temp = products.get(i);
                    products.set(i, products.get(j));
                    products.set(j, temp);
                }
            }
        }

        // Print sorted product titles and review counts

        int limit = Math.min(5, products.size()); // print up to 5 or actual size, whichever is smaller
        String title;
        String imgUrl;

        for (int i = 0; i < limit; i++) {
            product p = products.get(i);

            // wait.until(ExpectedConditions.visibilityOf(p.element.findElement(By.xpath("//a[@class
            // = 'wjcEIp']"))));
            title = p.element.findElement(By.xpath(".//a[@class = 'wjcEIp']")).getText();

            // wait.until(ExpectedConditions.visibilityOf(p.element.findElement(By.xpath("//img[@loading=
            // 'eager']"))));
            imgUrl = p.element.findElement(By.xpath(".//img[@loading= 'eager']")).getAttribute("src");

            System.out.println("Title: " + title + " | Image url : " + imgUrl);
        }

        System.out.println("wait 5");
        Thread.sleep(3000);
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}