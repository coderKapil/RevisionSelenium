package testBase;

import java.io.File;
import java.io.FileReader;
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
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	//this base class is the parent class for all the testcases classes bcs it contains all the reusable 
	//methods which are req by other test cases classes and we can reuse these methods in those classes
	public static WebDriver driver;
	//for loading log4j2 config file in out base class bcs logs are common for all the test method	
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"browser","os"})
	public void setup(String br,String os) throws IOException {
	//loading config.properties file
		FileReader file = new FileReader("./src/test/resources/config.properties");
		p = new Properties();
		p.load(file);//this command will load the property file
		
//this.getClass() load the log3j2.xml file here and with the help of logger we will generate our logs	
		logger = LogManager.getLogger(this.getClass());
		
		//for remote execution of test methods
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities cap = new DesiredCapabilities();
			
			//OS
			if(os.equalsIgnoreCase("Windows")) {
				cap.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("Linux")) {
				cap.setPlatform(Platform.LINUX);
			}
			else if(os.equalsIgnoreCase("Mac")) {
				cap.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No matching os");
				return;
			}
			
			//BROWSER
			switch(br.toLowerCase()) {
			case "chrome": cap.setBrowserName("chrome"); break;
			case "edge": cap.setBrowserName("edge"); break;
			case "firefox": cap.setBrowserName("firefox"); break;
			default:
				System.out.println("Invalid browser name");
				return;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
			
		}
		//for local execution of test methods
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch(br.toLowerCase()){
			case "chrome":driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			default:
				System.out.println("Invalid browser");
				return;//to exit from the execution automatically if invalid browser name pass
			}
		}
		//this will delete all the presaved cookies from browser memory
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appUrl"));//reading app url from property file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown() {
       driver.quit();
	}
	
	 public String randomString() {
    	 String generatedString = RandomStringUtils.randomAlphabetic(5);//define how much length or alphabet string u want
        return generatedString;
     }
     
     public String randomNumbers() {
    	 String generatedNumber = RandomStringUtils.randomNumeric(10);
      return generatedNumber;
     }
     
     public String randomAlphanumberic() {
    	 String generatedString = RandomStringUtils.randomAlphabetic(3);
    	 String generatedNumber = RandomStringUtils.randomNumeric(3);
      return (generatedString+"@#$"+generatedNumber);
     }

	 public String captureScreen(String tname) {
		
		 String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		 
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots"+tname+"_"+timestamp+".png";
		File targetFile = new File(targetFilePath); 
		sourcefile.renameTo(targetFile);
		return targetFilePath;
	 }
	 
	 
	 
	
}
