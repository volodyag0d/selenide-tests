package tests.junit5.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SeleniumTests {

    private String downloadFolder = System.getProperty("user.dir") + File.separator + "build" + File.separator + "downloadFiles";
    private WebDriver driver;



    @BeforeEach
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        Map<String, String> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadFolder);
        options.setExperimentalOption("prefs", prefs);

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
        driver = new ChromeDriver(options);
        driver.manage().window().setSize(new Dimension(1920, 1080));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void simpleUiTest(){
        String expectedTitle = "Google";

        driver.get("https://www.google.com/webhp?hl=ru&sa=X&ved=0ahUKEwim4KT9-d6OAxV9PxAIHQX4FK0QPAgI");
        String actualTitle = driver.getTitle();

        assertEquals(expectedTitle, actualTitle);

    }

    @Test
    public void simpleFormTest(){
        String expectedSecure = "Secure Area";
        String expectedUsername = "tomsmith";
        String expectedPassword = "SuperSecretPassword!";

        driver.get("https://the-internet.herokuapp.com/");
        WebElement elementsCard = driver.findElement(By.xpath("//a[@href='/login']"));
        elementsCard.click();

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement login = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));


        username.sendKeys(expectedUsername);
        password.sendKeys(expectedPassword);
        login.click();

        WebElement secureArea = driver.findElement(By.xpath("//*[text()=' Secure Area']"));

        String actualSecure = secureArea.getText();

        assertEquals(expectedSecure, actualSecure);
    }

    @Test
    public void downloadTest(){
        driver.get("https://the-internet.herokuapp.com/");
        WebElement elementsCard = driver.findElement(By.xpath("//a[@href='/download']"));
        elementsCard.click();

        WebElement downloadBtn = driver.findElement(By.xpath("//a[@href='download/image.jpg']"));
        downloadBtn.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(x -> Paths.get(downloadFolder, "image.jpg").toFile().exists());

        File file = new File("build/downloadFiles/image.jpg");
        Assertions.assertTrue(file.length() != 0);
        Assertions.assertNotNull(file);
    }

    @Test
    public void uploadTest(){
        driver.get("https://the-internet.herokuapp.com/");
        WebElement elementsCard = driver.findElement(By.xpath("//a[@href='/upload']"));
        elementsCard.click();

        WebElement chooseFileBtn = driver.findElement(By.id("file-upload"));
        chooseFileBtn.sendKeys(System.getProperty("user.dir") + "/src/test/resources/photo_2024-08-30_11-04-52.jpg");

        WebElement input = driver.findElement(By.id("file-upload"));
        String actualFileName = Paths.get(input.getAttribute("value")).getFileName().toString();
        String expectedFileName = "photo_2024-08-30_11-04-52.jpg";
        assertEquals(expectedFileName, actualFileName);


        WebElement uploadBtn = driver.findElement(By.id("file-submit"));
        uploadBtn.click();

        WebElement uploadedFile = driver.findElement(By.id("uploaded-files"));

        Assertions.assertTrue(uploadedFile.getText().contains("photo_2024-08-30_11-04-52.jpg"));
    }






    @Test
    public void sliderTest(){


        driver.get("https://the-internet.herokuapp.com/");
        WebElement elementsCard = driver.findElement(By.xpath("//a[@href='/horizontal_slider']"));
        elementsCard.click();


        WebElement slider = driver.findElement(By.xpath("//input[@type='range']"));
        //Actions actions = new Actions(driver);
        //actions.dragAndDropBy(slider, 2, 0).build().perform();

        int expectedValue = 4;





    }
}
