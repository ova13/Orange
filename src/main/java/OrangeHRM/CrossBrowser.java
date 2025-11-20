package OrangeHRM;
 
 
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class CrossBrowser {
	WebDriver driver;
	@BeforeTest
	@Parameters("browser")
	public void setup(String browser) throws Exception{
	if(browser.equalsIgnoreCase("firefox")){
 
		//System.setProperty("webdriver.gecko.driver","C:\\driver\\geckodriver.exe");
		 driver = new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("chrome")){
	//System.setProperty("webdriver.chrome.driver", "C:\\driver\\chromedriver.exe");
			driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("Edge")){
		// System.setProperty("webdriver.edge.driver", "C:\\driver\\msedgedriver.exe");
 
		
		 driver = new EdgeDriver();
	}
	else{
 
	throw new Exception("Incorrect Browser");
	}
	//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	//System.out.println(" no browser is available ");
	}
	@Test
	public void testParameterWithXML() throws InterruptedException{
 
		driver.manage().window().maximize();
       // driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
		WebElement sign_in_button=driver.findElement(By.name("proceed"));
		sign_in_button.click();
		Alert al= driver.switchTo().alert();
		String str=al.getText();
		System.out.println(str);
		Assert.assertEquals(str, "Please enter a valid user name");
		System.out.println("alert text validated ");
		Thread.sleep(3000);
		al.accept();
		//al.dismiss();
		driver.quit();
	}
	}
 
 