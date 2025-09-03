package test_base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.BodyPart;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Store;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testcontainers.shaded.org.apache.commons.lang.RandomStringUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Common_Class {
	
	public WebDriver driver; 
	public String Password;
	public Logger logger = LogManager.getLogger(this.getClass());
	public Properties p;
	String filePath = "src/test/resources/Config.properties";
	public String Email = "kowsalyatest1@gmail.com";
	public String password = "ulzn ohny nkqp wdpw";
    
    @BeforeClass
   @Parameters({"PageURL", "OS", "browser"})  
    public void BrowserLaunch(String PageURL, @Optional("Mac") String os,@Optional("browser") String br) throws Exception {
        logger.info("Starting browser initialization...");

        // Load properties
        p = new Properties();
        FileInputStream fis = new FileInputStream(filePath);
        p.load(fis);

        // Browser selection
        
            driver = new ChromeDriver();
        driver.manage().window().maximize();
        logger.info("Browser launched and maximized");

        // Navigate
        //driver.get(PageURL);
        navigateTo(PageURL);
    }


        public void navigateTo(String PageURL) {
            String url = p.getProperty(PageURL);
            if (url != null) {
                driver.get(url);
            } else {
                throw new RuntimeException("URL not found for key: " + PageURL);
            }
        }
        
        
        
    @AfterClass
    public void postcondition() {
        logger.info("Closing browser...");
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed.");
        }
    }

    public String StringGenerated() {
        String generatedString = RandomStringUtils.randomAlphabetic(9);
        logger.info("Generated Random String: " + generatedString);
        return generatedString;
    }

    public String PasswordGenerated() {
        String generatedString = RandomStringUtils.randomNumeric(6);
        this.Password = generatedString;
        logger.info("Generated Password: " + generatedString);
        return generatedString;
    }
    
    public String getSignupLinkFromGmail(String userEmail, String password, String expectedSubject, String regexPattern) throws Exception {

        logger.info("Step 1: Set mail properties");
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");

        logger.info("Step 2: Create session");
        Session session = Session.getDefaultInstance(props, null);

        logger.info("Step 3: Connect to Gmail");
        Store store = session.getStore("imaps");
        store.connect("imap.gmail.com", userEmail, password);

        logger.info("Step 4: Open inbox folder");
        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY);

        logger.info("Step 5: Fetch all emails");
        Message[] messages = inbox.getMessages();

        logger.info("Step 6: Loop through messages from latest to find the invite email");
        for (int i = messages.length - 1; i >= 0; i--) {
            Message message = messages[i];
            String subject = message.getSubject();

            if (subject != null && subject.contains(expectedSubject)) {
                String content = getTextFromMessage(message); // reuse your existing content parser
                Pattern pattern = Pattern.compile(regexPattern);
                Matcher matcher = pattern.matcher(content);
               

                    if (matcher.find()) {
                        String signupLink = matcher.group();
                        logger.info("Signup link found and returned: " + signupLink);
                        inbox.close(false);
                        store.close();
                        return signupLink;
                    } else {
                        logger.info("No matching link found in the email");
                    }
                }
        }

        // Clean up if nothing found
        inbox.close(false);
        store.close();
        logger.info("No signup link found in any recent emails.");
        return null;
    }

    public String getTextFromMessage(Message message) throws Exception {
        logger.info("Extracting content from message...");

        String contentType = message.getContentType().toLowerCase();

        if (message.isMimeType("text/plain") || contentType.startsWith("text/plain")) {
            logger.info("Message content is of type text/plain");
            return message.getContent().toString();

        } else if (message.isMimeType("text/html") || contentType.startsWith("text/html")) {
            logger.info("Message content is of type text/html");
            return message.getContent().toString();

        } else if (message.isMimeType("multipart/*")) {
            logger.info("Message content is of type multipart/*");
            Multipart multipart = (Multipart) message.getContent();
            return extractTextFromMultipart(multipart);
        } else {
            logger.warn("Unsupported MIME type: " + contentType);
        }

        return "";
    }


    public String extractTextFromMultipart(Multipart multipart) throws Exception {
        for (int i = 0; i < multipart.getCount(); i++) {
            BodyPart bodyPart = multipart.getBodyPart(i);

            if (bodyPart.isMimeType("text/html")) {
                logger.info("Found text/html part");
                return (String) bodyPart.getContent();

            } else if (bodyPart.isMimeType("text/plain")) {
                logger.info("Found text/plain part");
                return (String) bodyPart.getContent();

            } else if (bodyPart.getContent() instanceof Multipart) {
                logger.info("Found nested multipart, going deeper...");
                return extractTextFromMultipart((Multipart) bodyPart.getContent());
            }
        }
        logger.warn("No suitable content found in multipart.");
        return "";
    }
    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;
    }
     
}

            
    
	
	
