package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public Logger logger;
	public Properties propertyDetails;
	
	@BeforeClass(groups= {"Sanity", "Regression", "Master", "DataDriven"})
	@Parameters({"os", "browser"})
	public void setup(String os, String browser) throws IOException {
		logger=LogManager.getLogger(this.getClass());  // Log4j2
		
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		propertyDetails=new Properties();
		propertyDetails.load(fis);
		
		String url=propertyDetails.getProperty("appUrl2");
		
		if(propertyDetails.get("execution_env").equals("remote")) {
			DesiredCapabilities cap=new DesiredCapabilities();
//			cap.setPlatform(Platform.WIN11);
//			cap.setBrowserName("chrome");   // cap.setBrowserName("MicrosoftEdge")
			
			if(os.equalsIgnoreCase("windows")) {
				cap.setPlatform(Platform.WIN11);
			}
			
			else if(os.equalsIgnoreCase("mac")) {
				cap.setPlatform(Platform.MAC);
			}
			
			else {
				System.out.println("No matching os");
				return;
			}
			
			switch(browser.toLowerCase()) {
				case "chrome": {
					cap.setBrowserName("chrome");
					break;
				}
				
				case "edge": {
					cap.setBrowserName("MicrosoftEdge");
					break;
				}
				
				default: {
					System.out.println("No matching browser");
					return;
				}
			}
			
			driver=new RemoteWebDriver(new URL("http://192.168.1.2:4444/wd/hub"), cap);
			
		}
		
		else if(propertyDetails.get("execution_env").equals("local")) {
			switch(browser.toLowerCase()) {
				case "chrome" : {
					driver=new ChromeDriver();
					break;
				}
		
				case "edge" : {
					driver=new EdgeDriver();
					break;
				}
		
				case "firefox" : {
					driver=new FirefoxDriver();
					break;
				}
		
				default: {
					System.out.println("Invalid browser name");
					return;
				}
			}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(url);	
	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master", "DataDriven"})
	public void tearDown() {
		driver.quit();
	}
	
	public String randomString(int count) {
		String generatedString=RandomStringUtils.randomAlphabetic(count);
		return generatedString;
	}
	
	public String randomNumber(int count) {
		String generatedNumber=RandomStringUtils.randomNumeric(count);
		return generatedNumber;
	}
	
	public String randomAlphaNumeric() {
		return (randomString(3)+"@"+randomNumber(3));
	}
	
	public String captureScreen(String tname) throws IOException {
		SimpleDateFormat df=new SimpleDateFormat("yyyyMMddHHmmss");
		Date dt=new Date();
		String dateTimestamp=df.format(dt);
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir") + "//screenshots//" + tname + "_" + dateTimestamp;
		File destination=new File(targetFilePath);
		
		source.renameTo(destination);
		
		return targetFilePath;
	}
}
