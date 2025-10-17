package marthon2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class oppturnity extends BaseClass {
	@Test

	public  void opp() throws InterruptedException {
		
		
		//create oppt
		driver.findElement(By.xpath("//a[text()='Opportunities']")).click();
		driver.findElement(By.xpath("//a[text()='Create Opportunity']")).click();
		driver.findElement(By.xpath("//input[@id='createOpportunityForm_opportunityName']")).sendKeys("Gaja");
		driver.findElement(By.xpath("//span[text()='Initial Account']//following::img")).click();
		//windows handler 
		Set<String> widge=driver.getWindowHandles();
		List<String> widge2=new ArrayList<String>(widge);
		driver.switchTo().window(widge2.get(1));
		driver.findElement(By.xpath("//input[@name='id']")).sendKeys("11650");

		driver.findElement(By.xpath("//button[text()='Find Accounts']")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("(//a[@class='linktext'])[1]")).click();
		
		driver.switchTo().window(widge2.get(0));
		driver.findElement(By.xpath("//input[@id='createOpportunityForm_estimatedCloseDate']")).sendKeys("10/17/25");
		driver.findElement(By.xpath("//input[@class='smallSubmit']")).click();
		
		//edit 
		
		
	}

}
