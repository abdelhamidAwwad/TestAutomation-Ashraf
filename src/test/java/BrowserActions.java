import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserActions {
    WebDriver driver;

    @Test
    public void Testcase() {
        driver = new EdgeDriver();
        //SetSize(430, 932);
        maximize();
        //SetPosition(100, 100);
        navigateTo("https://www.google.com/");
        Geturl();
        navigateTo("https://www.filgoal.com/?top=true");
        navigateback();
        navigateforward();
        refresh();
        driver.quit();

    }

    public void navigateTo(String url) {
        driver.navigate().to(url);

    }

    public void navigateback() {
        driver.navigate().back();
    }

    public void navigateforward() {
        driver.navigate().forward();
    }

    public void refresh() {
        driver.navigate().refresh();
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void SetPosition(int x, int y) {
        // Point point = new Point(int x , int y ) ;
        driver.manage().window().setPosition(new org.openqa.selenium.Point(x, y));
    }

    public void SetSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    public void Geturl() {
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);
    }

}
