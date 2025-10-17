package marthon2;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class editOppturnity extends BaseClass {
	
	@Test(dependsOnMethods = "marthon2.oppturnity.opp")

	
	public void edit() throws InterruptedException {
		
		driver.findElement(By.xpath("//a[text()='Opportunities']")).click();
		driver.findElement(By.linkText("Find Opportunities")).click();
		driver.findElement(By.xpath("(//input[@name='opportunityName'])[2]")).sendKeys("Gaja");
		driver.findElement(By.xpath("//button[text()='Find Opportunities']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='x-grid3-cell-inner x-grid3-col-salesOpportunityId']//a")).click();
		//edit
		

		driver.findElement(By.xpath("//a[text()='Edit']")).click();
		driver.findElement(By.id("updateOpportunityForm_changeNote")).sendKeys("updae");
		driver.findElement(By.xpath("//input[@value='Update']")).click();
		
		
		
	}

}
