package projmaven;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;      
import org.openqa.selenium.WebDriver;

public class testmaven {
	WebDriver rr;
	By l1=By.xpath("//*[@id=\"nav-xshop\"]/ul/li[6]/div/a");
	By l2=By.xpath("//*[@id=\"3\"]/div/div/a/img");
	By l3=By.xpath("//*[@id=\"buy-now-button\"]");
	By l4=By.xpath("//*[@id=\"twotabsearchtextbox\"]");
	
	public testmaven(WebDriver driver)
	{
		this.rr=driver;
	}
	public void setvalues() throws InterruptedException
	{
		rr.manage().window().maximize();
		rr.findElement(l1).click();
		
		JavascriptExecutor gg=(JavascriptExecutor)rr;
		gg.executeScript("window.scrollBy(0,500)","");
		
		rr.findElement(l2).click();
		
		JavascriptExecutor ggf=(JavascriptExecutor)rr;
		ggf.executeScript("window.scrollBy(0,500)","");
		
		rr.findElement(l3).click();
		rr.navigate().back();
		rr.navigate().back();
		rr.navigate().back();
		rr.findElement(l4).sendKeys("ps5",Keys.ENTER);
		
		ggf.executeScript("window.scrollBy(0,1000)","");
			
		String parentwind=rr.getWindowHandle();
	    rr.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[5]/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
		
	Set<String> allwindowhandles =rr.getWindowHandles();
		for(String handle:allwindowhandles)
		{
			System.out.println(handle);
			if(!handle.equalsIgnoreCase(parentwind))
			{
               Thread.sleep(3000);
               JavascriptExecutor QWE=(JavascriptExecutor)rr;
				QWE.executeScript("window.scrollBy(0,1500)","");
				
				rr.switchTo().window(handle);
			rr.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[3]/div/div/div/div[1]/div/div/div/form/div/div/div/div/div[4]/div/div[41]/div/div/span[2]/span/input")).click();
				rr.switchTo().window(parentwind);
				}
	}
	
		
	}}
