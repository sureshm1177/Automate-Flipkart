package demo.wrappers;

import java.awt.RenderingHints;
import java.sql.Driver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.Keys;

public class Wrappers {
  /*
   * Write your selenium wrappers here
   */

  public void searchProduct(WebElement searchBox, String product) throws InterruptedException {

    searchBox.sendKeys(Keys.CONTROL + "a"); // Select all text
    Thread.sleep(2000);
    searchBox.sendKeys(Keys.DELETE); // Delete selected text

    searchBox.sendKeys(product);
    searchBox.sendKeys(Keys.ENTER);
  }

  public void clickOnElement(ChromeDriver driver, WebElement element) {

    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].click()", element);
  }

}
