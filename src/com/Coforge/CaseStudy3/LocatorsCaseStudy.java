package com.Coforge.CaseStudy3;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

public class LocatorsCaseStudy {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Run FIRST
    @Test(priority = 0)
    public void clickAgeCalculator() throws Exception {
   
        driver.navigate().to("https://www.easycalculation.com/date-day/age-calculator.php");


        Thread.sleep(2000);

        List<WebElement> links = driver.findElements(By.tagName("a"));
        List<WebElement> images = driver.findElements(By.tagName("img"));

        System.out.println("Total Links = " + links.size());
        System.out.println("Total Images = " + images.size());

        System.out.println("First 10 Links.......");
        for (int i = 0; i < 10 && i < links.size(); i++) {
            System.out.println(links.get(i).getAttribute("href"));
        }

        System.out.println(" First 5 Images.......");
        for (int i = 0; i < 5 && i < images.size(); i++) {
            System.out.println(images.get(i).getAttribute("src"));
        }
    }

    // Run SECOND
    @Test(priority = 1)
    public void enterDOB() {
        // Keep your original field IDs; just ensure fields are cleared before typing
        driver.findElement(By.id("i21")).clear();
        driver.findElement(By.id("i21")).sendKeys("31");

        driver.findElement(By.id("i22")).clear();
        driver.findElement(By.id("i22")).sendKeys("10");   // change to "05" if your requirement is May

        driver.findElement(By.id("i23")).clear();
        driver.findElement(By.id("i23")).sendKeys("2004"); // change to "1978" if needed
    }

    // Run THIRD
    @Test(priority = 2)
    public void calculateAge() throws Exception {
        // Click GO (your original locator by name='but' is fine for this page)
        driver.findElement(By.xpath("//input[@name='but']")).click();
        Thread.sleep(1500); // tiny pause to start calculation

        // Wait until the main result (r1) has a non-empty value
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d ->
                !d.findElement(By.id("r1")).getAttribute("value").trim().isEmpty()
        );

        // Read values from input boxes via 'value' attribute (getText() on inputs returns empty)
        String age     = driver.findElement(By.id("r1")).getAttribute("value");
        String minutes = driver.findElement(By.id("r2")).getAttribute("value");
        String hours   = driver.findElement(By.id("r3")).getAttribute("value");
        String days    = driver.findElement(By.id("r4")).getAttribute("value");

        System.out.println("Your Age is = " + age);
        System.out.println("Your Age in Days = " + days);
        System.out.println("Your Age in Hours = " + hours);
        System.out.println("Your Age in Minutes = " + minutes);
    }

    // Run FOURTH
    @Test(priority = 3)
    public void reset() {
        driver.findElement(By.xpath("//input[@value='Reset']")).click();
    }

    @AfterClass
    public void tearDown() {
     
            driver.quit();
        
    }
}