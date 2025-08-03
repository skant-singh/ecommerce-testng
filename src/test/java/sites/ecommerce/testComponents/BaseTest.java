package sites.ecommerce.testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.apache.commons.io.FileUtils;

import sites.ecommerce.pageModels.LoginPage;

public class BaseTest {
	
	public WebDriver driver;
	public LoginPage loginPage;
	Properties prop;
	
	
	public void initialize() throws IOException {
		//read browser value from properties file
		FileInputStream fileInputStream=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//sites//ecommerce//resources//TestConfiguration.properties");
		prop=new Properties();
		prop.load(fileInputStream);
		
		String browser=prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new FirefoxDriver();
		}
		
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
	}
	
	@BeforeMethod
	public void init() throws IOException {
		initialize();
		loginPage=new LoginPage(driver);
	}
	
	@AfterMethod
	public void tearDown() {
		System.out.println("In teardown");
		driver.close();
	}
	
	public  String takeScreenShot(String name,WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		System.out.println("In Screenshot");
		File source=ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File(System.getProperty("user.dir")+"//reports//"+name+".png"));
		return System.getProperty("user.dir")+"//reports//"+name+".png";
				}

}
