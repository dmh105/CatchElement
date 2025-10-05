package CapDo2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class amazonSearchResultPage {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.com/");
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement Input = webDriverWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Search Amazon']"))); //(4)
        Input.sendKeys("adidas");
        WebElement Search = driver.findElement(By.id("nav-search-submit-button"));
        Search.click();


        driver.manage().window().maximize();

        By imgAdidas = By.xpath("(//span[@class='rush-component']//a//div[@class='a-section aok-relative s-image-square-aspect'])[3]"); //(1)
        WebElement AddiasImage = driver.findElement(imgAdidas);

        By lblPrice = By.xpath("(//span[text()='$90.00'])[2]"); //(2)
        WebElement PriceShoes = driver.findElement(lblPrice);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", PriceShoes);
        System.out.println(PriceShoes.getText());

        By lblPriceDiscount = By.xpath("(//span[@class='a-price']//span[@aria-hidden='true'])[1]");
        List<WebElement> PriceDiscount = driver.findElements(lblPriceDiscount);
        for (WebElement el : PriceDiscount) {
            System.out.println(el.getText());
        }

        By lnkCart = By.xpath("//a[@href='/gp/cart/view.html?ref_=nav_cart']"); //(5)
        WebElement Cart = driver.findElement(lnkCart);

        By lnkWomenFootWear = By.xpath("//ol[@class='a-carousel']//li[@aria-label='2 of 5']"); //(6)
        WebElement WomenFootWear = driver.findElement(lnkWomenFootWear);

        By lnktitle = By.xpath("(//h2[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal']//span)[3]"); //(8)
        WebElement title = driver.findElement(lnktitle);

        By lblDelivery = By.xpath("(//div[@data-cy='delivery-recipe']//div[@class='a-row a-size-base a-color-secondary s-align-children-center']//span[@aria-label='Delivery Wed, Nov 5 '])[1]"); //(9)
        List<WebElement> deliveryDate = driver.findElements(lblDelivery);
        for (WebElement el : deliveryDate) {
            System.out.print(el.getText());
        }

        By lblProductName = By.xpath("(//h2[@class='a-size-mini s-line-clamp-1'])[1]"); //(10)
        WebElement ProductName = driver.findElement(lblProductName);
        System.out.println(ProductName.getText());

        By lblTopProduct = By.xpath("//h2[text()='Shop top adidas collections']"); //(11)
        WebElement TopProduct = driver.findElement(lblTopProduct);
        System.out.println(TopProduct.getText());

        By chkGender = By.xpath("//li[@id='p_n_g-101015233022111/121075132011']//i[@class='a-icon a-icon-checkbox']"); //(12)
        WebElement GenderCheckbox = driver.findElement(chkGender);

        By lblSearchResult = By.xpath("(//h2[@class='a-size-base a-spacing-small a-spacing-top-small a-text-normal']//span)[1]"); //(13)
        WebElement SearchResult = driver.findElement(lblSearchResult);
        System.out.println(SearchResult.getText());

        By lblTopProductName = By.xpath("//li[@aria-label='5 of 5']//div[@class='a-row a-color-base']"); //(14)
        WebElement TopProductName = driver.findElement(lblTopProductName);
        System.out.println(TopProductName.getText());
        driver.quit();


    }
}
