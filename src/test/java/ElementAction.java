import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;


public class ElementAction {

    WebDriver driver;
    By username = By.id("inputUsername");
    By password = By.id("inputPassword");
    By loginbutton = RelativeLocator.with(By.cssSelector(".btn.btn-lg.btn-primary.btn-block")).below(password);
    By UploadFile = By.linkText("7. Upload Files");
    By ChoosrfileToUpload = By.id("regularFileInput");

    @Test(priority = 1)
    public void TestcaseLogin() {

        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/");
        Login();
    }

    @Test(priority = 2)
    public void Testcase2UploadFile() {
        driver = new ChromeDriver();
        maximize();
        navigateTo("https://aa-practice-test-automation.vercel.app/Pages/uploadFile.html");
        //String userHome = System.getProperty("user.home");
        //System.out.printf("User Home Directory: %s%n", userHome);
        //driver.findElement(ChoosrfileToUpload).sendKeys(userHome + File.separator + "src\\test\\resources\\test.txt");
        findElement(ChoosrfileToUpload).sendKeys("D:\\Automation Testing\\selenuimTest\\src\\test\\resources\\test.text");
    }

    public void navigateTo(String URL) {
        driver.navigate().to(URL);
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void Login() {
        type(username, "admin");
        type(password, "admin");
        driver.findElement(loginbutton).click();
    }

    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

    public void clicking(By by) {
        driver.findElement(by).click();
    }

    public void type(By by, String text) {
        driver.findElement(by).sendKeys(text);
    }


}






