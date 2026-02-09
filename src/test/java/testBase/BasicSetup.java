package testBase;
import com.google.common.io.Files;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class BasicSetup {
    public WebDriver driver;
    public Logger logger;
    @BeforeClass
    @Parameters({"browser"})
    public void setup(String browser) throws IOException {
        FileReader fr = new FileReader("./src/test/resources/config.properties");
        Properties pr = new Properties();
        pr.load(fr);
        System.out.println(pr.getProperty("url"));
        logger = LogManager.getLogger(this.getClass());
        System.out.println("BasicSetup setup() executed. logger=" + logger);
        System.out.println("Working dir: " + System.getProperty("user.dir"));
        logger.info("Browser selected: " + browser);
        String env=pr.getProperty("execution_env");


    if(env.equalsIgnoreCase("remote")){
            logger.info("Remote execution selected. Setting up remote WebDriver.");
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setPlatform(Platform.WIN11);
            if(browser.equalsIgnoreCase("chrome")) capabilities.setBrowserName("chrome");
            else if(browser.equalsIgnoreCase("edge")) capabilities.setBrowserName("MicrosoftEdge");
            else if(browser.equalsIgnoreCase("firefox")) capabilities.setBrowserName("firefox");
            else if(browser.equalsIgnoreCase("internet")) capabilities.setBrowserName("internet explorer");
            else {
                logger.error("Unsupported browser specified: " + browser);
                System.out.println("Unsupported browser specified: " + browser);
                return;
            }
            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
            logger.info("Remote WebDriver initialized successfully.");
        } else {
            logger.info("Local execution selected. Setting up local WebDriver.");
            if(browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
                logger.info("ChromeDriver initialized successfully.");
            } else if(browser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
                logger.info("EdgeDriver initialized successfully.");
            } else {
                logger.error("Unsupported browser specified: " + browser);
                System.out.println("Unsupported browser specified: " + browser);
                return;
            }
            
        }
        driver.get(pr.getProperty("url"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
   
    public String CaptureScreen(String tname) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd_HHmmss");
        String formattedDateTime = now.format(formatter);
        System.out.println(System.getProperty("user.dir"));
        String screenPath = System.getProperty("user.dir") + "/src/Screenshots/" + tname + "_" + formattedDateTime + ".png";
        System.out.println(driver.getCurrentUrl());
        TakesScreenshot ts = (TakesScreenshot) driver;
        byte[] source = ts.getScreenshotAs(OutputType.BYTES);
        File target = new File(screenPath);
		System.out.println(target.exists());
		if(!target.exists()) target.createNewFile();
        Files.write(source, target);
        return screenPath;
    }
    //  @AfterClass
    // public void tearDown() {
    //     driver.quit();
    // }
}
