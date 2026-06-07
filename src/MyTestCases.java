import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases {
	// rania 
	
	String MyWebSite= "https://asaqa988.github.io/Api-Library-System-/add.html"; 
	WebDriver  driver= new ChromeDriver();
	
	@BeforeTest
	
	public void ThesIsMyStup() {
		
		driver.get(MyWebSite);
		driver.manage().window().maximize();
		
	}
@Test
public void FirstTest() throws IOException, InterruptedException {
	
	
	Date Mydate = new  Date();
	
	System.out.println(Mydate);
	
	String fitename=Mydate.toString().replace(":", "-");
	
	
	
	driver.findElement(By.name("bookName")).sendKeys("october blue");;
	driver.findElement(By.name("bookISBN")).sendKeys("8665422344");
	driver.findElement(By.name("bookAisle")).sendKeys("0976426655");
	driver.findElement(By.name("authorName")).sendKeys("ahmad mohamad");
	driver.findElement(By.xpath("//*[@id=\"bookForm\"]/button[1]")).click();
	
	Thread.sleep(2000);
	TakesScreenshot ts = (TakesScreenshot) driver ; 
	
	File file = ts.getScreenshotAs(OutputType.FILE);
	
	
	
	FileUtils.copyFile(file, new File("src/scrreenshots/"+fitename+".jpg"));
}
	
	@AfterTest
	
	public void PostTesting() {}

    

}
