package com.jkaltenegger.qa;

import java.time.Duration;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class HelloSelenium {

  @Test
  @Ignore
  public void testGoogle() throws Exception {
    WebDriver driver = new FirefoxDriver();
    driver.get("https://www.duckduckgo.com");
    WebElement inputTextBox = driver.findElement(By.name("q"));
    inputTextBox.sendKeys("GGC");
    inputTextBox.submit();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    Thread.sleep(3000);
    System.out.println(driver.getTitle());
    Assert.assertTrue(driver.getTitle().contains("GGC"));
    driver.quit();
  }

  @Test
  public void testYahooFinance() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--disable-blink-features=AutomationControlled");
    WebDriver driver = new ChromeDriver(options);
    driver.get("https://finance.google.com");
    WebElement inputTextBox = driver.findElement(
        By.cssSelector("input[aria-label='Search for stocks, ETFs & more']"));
    // inputTextBox.click();
    // inputTextBox.submit();
    // String source = driver.getPageSource();
    // System.out.println(source);
  }

  @Test
  @Ignore
  public void testCopilot() {
    WebDriver driver = new ChromeDriver();
    driver.get("https://copilot.microsoft.com/");
    // WebElement inputTextBox = driver.findElement(By.id("userInput"));
    // inputTextBox.sendKeys("Why are semesters so long?");
    // inputTextBox.submit();
  }
}
