package CapDo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class hrmAdminPage {
    public static void main(String[] args) throws InterruptedException {
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://opensource-demo.orangehrmlive.com/");
        chromeDriver.manage().window().maximize();
        WebDriverWait webDriverWait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

        By txtUserName = By.xpath("//input[@placeholder='Username']");
        WebElement UserName = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(txtUserName));
        UserName.sendKeys("Admin");


        By txtPassWord = By.xpath("//input[@placeholder='Password']");
        WebElement PassWord = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(txtPassWord));
        PassWord.sendKeys("admin123");

        By btnLogin = By.xpath("//button[text()=' Login ']");
        WebElement Login = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(btnLogin));
        Login.click();

        By btnAdmin = By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']"); //(1)
        WebElement Admin = webDriverWait.until(ExpectedConditions.elementToBeClickable(btnAdmin));
        Admin.click();

        By btnPim = By.xpath("//a[@href='/web/index.php/pim/viewPimModule']");//(2)
        WebElement Pim = webDriverWait.until(ExpectedConditions.elementToBeClickable(btnPim));
        Pim.click();

        By btnLeave = By.xpath("//a[@href='/web/index.php/leave/viewLeaveModule']"); //(3)
        WebElement Leave = webDriverWait.until(ExpectedConditions.elementToBeClickable(btnLeave));
        Leave.click();


        chromeDriver.navigate().back();
        chromeDriver.navigate().back();

        By txtUsername = By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']"); //(4)
        WebElement Username = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername));
        Username.sendKeys("ABc321");

        By selUserRole = By.xpath("//div[@class='oxd-select-text oxd-select-text--focus']//div[@class='oxd-select-text-input']"); //(5)
        WebElement UserRole = webDriverWait.until(ExpectedConditions.elementToBeClickable(selUserRole));
        System.out.println(UserRole.getText());

        By lblAdminRole = By.xpath("//div[@class='oxd-select-option']//span[text()='Admin']"); //(6)
        WebElement AdminRole = chromeDriver.findElement(lblAdminRole);
        System.out.println(AdminRole.getText());

        By lblESSRole = By.xpath("//div[@class='oxd-select-option']//span[text()='ESS']"); //(7)
        WebElement ESSRole = chromeDriver.findElement(lblESSRole);
        System.out.println(ESSRole.getText());

        By txtSearchEmpName = By.xpath("//input[@placeholder='Type for hints...']"); //(8)
        WebElement SearchEmpName = chromeDriver.findElement(txtSearchEmpName);
        SearchEmpName.sendKeys("John");

        By btnReset = By.xpath("//button[text()=' Reset ']"); //(9)
        WebElement Reset = chromeDriver.findElement(btnReset);
        Reset.click();

        By btnSearchGreen = By.xpath("//button[text()=' Search ']");//(10)
        WebElement SearchGreen = chromeDriver.findElement(btnSearchGreen);
        SearchGreen.click();

        By selUserManagement = By.xpath("//span[text()='User Management ']");//(11)
        WebElement UserManagement = chromeDriver.findElement(selUserManagement);
        UserManagement.click();

        By lblUsername = By.xpath("//div[@class='oxd-table-cell oxd-padding-cell' and @role='cell']//div[text()='Admin']");//(12)
        WebElement UsernameTable = chromeDriver.findElement(lblUsername);
        System.out.println(UsernameTable.getText());

        By lblUserRole = By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell' and @role='cell']//div[text()='ESS'])[3]");//(13)
        WebElement UserRoleTable = chromeDriver.findElement(lblUserRole);
        System.out.println(UserRoleTable.getText());

        By btnDelete = By.xpath("(//button[@class='oxd-icon-button oxd-table-cell-action-space']//i[@class='oxd-icon bi-trash'])[1]");//(14)
        WebElement Delete = chromeDriver.findElement(btnDelete);

        By btnEdit = By.xpath("(//button[@class='oxd-icon-button oxd-table-cell-action-space']//i[@class='oxd-icon bi-pencil-fill'])[1]");//(15)
        WebElement Edit = chromeDriver.findElement(btnEdit);

        By lblColumn2 = By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th' and text()='User Role']");//(16)
        WebElement Column2 = chromeDriver.findElement(lblColumn2);
        System.out.println(Column2.getText());

        By btnColumn2 = By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th' and text()='User Role']//div[@class='oxd-table-header-sort']");//(16)
        WebElement Column2_1 = chromeDriver.findElement(btnColumn2);
        Column2_1.click();

        By lblColumn3 = By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th' and text()='Employee Name']");//(17)
        WebElement Column3 = chromeDriver.findElement(lblColumn3);
        System.out.println(Column3.getText());

        By btnColumn3 = By.xpath("//div[@class='oxd-table-header-cell oxd-padding-cell oxd-table-th' and text()='Employee Name']//div[@class='oxd-table-header-sort']");//(17)
        WebElement Column3_1 = chromeDriver.findElement(btnColumn3);
        Column3_1.click();

        By lblHeader1 = By.xpath("//h6[text()='Admin']");//(18)
        WebElement Header1 = chromeDriver.findElement(lblHeader1);
        System.out.println(Header1.getText());

        By lblHeader2 = By.xpath("//h6[text()='User Management']");//(18)
        WebElement Header2 = chromeDriver.findElement(lblHeader2);
        System.out.println(Header2.getText());

        By btnMenu = By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']"); //(19)
        WebElement ShrinkMenu = chromeDriver.findElement(btnMenu);

        By btnSystemUser = By.xpath("//div[@class='--toggle']//button[@class='oxd-icon-button']"); //(20)
        WebElement SystemUserButton = chromeDriver.findElement(btnSystemUser);
        SystemUserButton.click();

        By btnAddUser = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary' and text()=' Add ']"); //(21)
        WebElement AddUser = chromeDriver.findElement(btnAddUser);
        AddUser.click();
    }

}
