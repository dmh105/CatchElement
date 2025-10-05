package CapDo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class airbnbHomePage {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo4.cybersoft.edu.vn/");
        driver.manage().window().maximize();

        By lblHeaderLogo = By.xpath("//a//span[text()='airbnb']"); //(1)
        WebElement HeaderLogoText = driver.findElement(lblHeaderLogo);
        System.out.println(HeaderLogoText.getText());

        By lblNavBar1 = By.xpath("//ul//li//a[text()='Home']"); //(2)
        WebElement NavBar1 = driver.findElement(lblNavBar1);

        By lblNavBar2 = By.xpath("//ul//li//a[text()='About']"); //(3)
        WebElement NavBar2 = driver.findElement(lblNavBar2);

        By btnUser = By.xpath("//button[@class=' text-sm bg-main  rounded-full md:me-0 focus:ring-4 focus:ring-gray-300 font-bold duration-300 hover:scale-105 hover:bg-white hover:text-white']"); //(4)
        WebElement UserButton = driver.findElement(btnUser);

        By lblDiaDiem1 = By.xpath("//div[@class='col-span-3  flex-1 px-6 py-3 flex flex-col justify-center items-center cursor-pointer ']"); //(5)
        WebElement DiaDiem1 = driver.findElement(lblDiaDiem1);

        By lblDate = By.xpath("//div[@class='col-span-4 flex-1 smm:h-16 p-3 flex flex-col justify-center items-center cursor-pointer relative']//p"); //(6)
        WebElement Date = driver.findElement(lblDate);
        System.out.println(Date.getText());

        By lblAddCustomer = By.xpath("//div[@class='col-span-3 flex-1 p-3 flex justify-center items-center cursor-pointer relative gap-3']");//(7)
        WebElement AddCustomer1 = driver.findElement(lblAddCustomer);
        AddCustomer1.click();

        By btnAddCustomer = By.xpath("(//div[@class='flex justify-between items-center gap-3']//button)[2]"); //(8)
        WebElement AddCustomer = driver.findElement(btnAddCustomer);
        AddCustomer.click();

        By btnMinusCustomer = By.xpath("(//div[@class='flex justify-between items-center gap-3']//button)[1]"); //(9)
        WebElement MinusCustomer = driver.findElement(btnMinusCustomer);
        MinusCustomer.click();

        By lnkHCM = By.xpath("//div[@class='grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6']//a[@href='/rooms/ho-chi-minh']"); //(10)
        WebElement HCM = driver.findElement(lnkHCM);

        By lblCanTho = By.xpath("//div//h2[text()='Cần Thơ']"); //(11)
        WebElement CanTho = driver.findElement(lblCanTho);
        System.out.println(CanTho.getText());

        By btnNoiO = By.xpath("//button[text()='Loại nơi ở']"); //(12)
        WebElement NoiO = driver.findElement(btnNoiO);

        By btnPrice = By.xpath("//button[text()='Giá']"); //(13)
        WebElement Price = driver.findElement(btnPrice);

        By lblTime = By.xpath("(//div//p[@class='text-gray-700 text-sm' ])[3]"); //(14)
        WebElement NhaTrangTime = driver.findElement(lblTime);
        System.out.println(NhaTrangTime.getText());


    }
}
