package maven1;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Final1 {
	WebDriver diver;//instance variable
	
	



	By lnk4=By.xpath("//*[@id=\"size-picker\"]/label[3]");
	By lnk5=By.xpath("/html/body/div[1]/div[1]/main/div[1]/section/div[1]/div/section[2]/div/div[9]/div[1]/form/div/div[2]/input");
   
    By lnk7=By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[1]/div/div[2]/div/ul[3]/li[3]/a");
    By lnk8=By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[1]/div/div[2]/div/ul[4]/li[2]/a");
    By lnk9=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[2]/div/ul[5]/li[3]/a");
    By lnk10=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[2]/div/ul[6]/li[3]/a");
    By lnk11=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[1]/li[5]/a");
    By lnk12=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[2]/li[3]/a");
    By lnk13=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[3]/li[4]/a");
    By lnk14=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[4]/li[3]/a");
    By lnk15=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[5]/li[3]/a");
    By lnk16=By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[6]/li[2]/a");
   
	public Final1(WebDriver driver)
	{
		this.diver=driver;
	}
	
	public void blackfriday()  throws InterruptedException
	{
	diver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)diver;
	Actions act=new Actions(diver);
	WebElement x= diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[1]/a/span"));	
	
	act.moveToElement(x);
	act.perform();
	Thread.sleep(4000);	
	diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[2]/div/ul[1]/li[3]/a")).click();
	Thread.sleep(6000);
	js.executeScript("window.scrollBy(0,500)", "");
	Thread.sleep(4000);	
	js.executeScript("window.scrollBy(0,-500)", "");
	Thread.sleep(6000);
	diver.navigate().back();
	
	WebElement x1= diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[1]/a/span"));	

	act.moveToElement(x1);
	act.perform();
	Thread.sleep(4000);	
	diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[2]/div/ul[2]/li[1]/ul/li[1]/a")).click();
	Thread.sleep(6000);
	js.executeScript("window.scrollBy(0,500)", "");
	Thread.sleep(4000);	
	js.executeScript("window.scrollBy(0,-500)", "");
	Thread.sleep(6000);
	diver.navigate().back();
	
	WebElement x3= diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[1]/div/div[1]/a/span"));	

	act.moveToElement(x3);
	act.perform();
	Thread.sleep(4000);	
	diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[1]/div/div[2]/div/ul[2]/li[2]/ul/li[1]/a")).click();
	Thread.sleep(6000);
	js.executeScript("window.scrollBy(0,500)", "");
	Thread.sleep(4000);	
	js.executeScript("window.scrollBy(0,-500)", "");
	Thread.sleep(6000);
	diver.navigate().back();
	
	
	}
	
	public void New() throws InterruptedException
	{
	  diver.manage().window().maximize();
	  String parentwindow = diver.getWindowHandle();
		System.out.println("parent window Title ="  + diver.getTitle());
		JavascriptExecutor js=(JavascriptExecutor)diver;
		Actions act=new Actions(diver);
		
	  
		WebElement a = diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[1]/a/span"));	
		
		act.moveToElement(a);
		act.perform();
		
		diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[1]/li[1]/a")).click();
		Thread.sleep(5000);
		
		js.executeScript("window.scrollBy(0,800)", "");
		diver.findElement(By.xpath("//*[@id=\"product-list-items\"]/li[1]/a/div/div[1]/div/div/img")).click();
		Thread.sleep(4000);
		js.executeScript("window.scrollBy(0,800)", "");
		diver.findElement(lnk4).click();		
		js.executeScript("window.scrollBy(0,300)", "");
		Thread.sleep(1000);
		diver.findElement(lnk5).sendKeys("123456",Keys.ENTER);	
		

		diver.navigate().back();
		diver.navigate().back();
		Thread.sleep(4000);
		
		
		act.moveToElement(a);
		act.perform();
		Thread.sleep(4000);
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[2]/div/div[2]/div/ul[2]/li[2]/a")).click();
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-800)", "");
		Thread.sleep(5000);
		diver.navigate().back();
	
		act.moveToElement(a);
		
		act.perform();

		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[2]/div/div[2]/div/ul[3]/li[5]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-800)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(a);
		
		act.perform();
		
		diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[4]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-800)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement p = diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[1]/a/span"));	

		act.moveToElement(p);
		
		act.perform();
		
		diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[5]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-800)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement q = diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[1]/a/span"));	

		act.moveToElement(q);
		
		act.perform();
		
		diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[2]/div/div[2]/div/ul[6]/li[3]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-800)", "");
		Thread.sleep(6000);
		diver.navigate().back();
	}
	public void men()  throws InterruptedException
	{
		
		  diver.manage().window().maximize();
    		JavascriptExecutor js=(JavascriptExecutor)diver;
			Actions act=new Actions(diver);
			
			WebElement c= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	

			act.moveToElement(c);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[3]/div/div[2]/div/ul[1]/li[6]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
			WebElement p= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	

			act.moveToElement(p);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[2]/div/ul[2]/li[4]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
			
			WebElement q= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	

			act.moveToElement(q);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[3]/div/div[2]/div/ul[3]/li[6]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
			
			WebElement r= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	
			
			act.moveToElement(r);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[3]/div/div[2]/div/ul[4]/li[6]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
		
			WebElement s= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	

			act.moveToElement(s);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[3]/div/div[2]/div/ul[5]/li[6]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
			
			WebElement t= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[3]/div/div[1]/a/span"));	

			act.moveToElement(t);
			act.perform();
			Thread.sleep(4000);	
			diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/ul/li[3]/div/div[2]/div/ul[6]/li[2]/a")).click();
			Thread.sleep(6000);
			js.executeScript("window.scrollBy(0,500)", "");
			Thread.sleep(4000);	
			js.executeScript("window.scrollBy(0,-500)", "");
			Thread.sleep(6000);
			diver.navigate().back();
			
	}
	public void women()  throws InterruptedException
	{
		
		  diver.manage().window().maximize();
  		JavascriptExecutor js=(JavascriptExecutor)diver;
			Actions act=new Actions(diver);
			
		WebElement c= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(c);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[1]/li[3]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		WebElement p= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(p);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[2]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement q= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(q);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[3]/li[6]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement r= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(r);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[4]/li[6]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
	
		WebElement s= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(s);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[5]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement t= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[1]/a/span"));	

		act.moveToElement(t);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[4]/div/div[2]/div/ul[6]/li[2]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		}
		public void sports()  throws InterruptedException
		{
			
			  diver.manage().window().maximize();
	  		JavascriptExecutor js=(JavascriptExecutor)diver;
				Actions act=new Actions(diver);
				
		
		WebElement d= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[1]/a/span"));	

		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[1]/li[5]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[2]/li[7]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[3]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[4]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[5]/li[5]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(d);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[5]/div/div[2]/div/ul[6]/li[2]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		}
		public void motosports()  throws InterruptedException
		{
		diver.manage().window().maximize();
  		JavascriptExecutor js=(JavascriptExecutor)diver;
		Actions act=new Actions(diver);
		WebElement x= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[6]/div/div[1]/a/span"));	
		
		act.moveToElement(x);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[6]/div/div[2]/div/ul/li[1]/ul/li[1]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		act.moveToElement(x);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[6]/div/div[2]/div/ul/li[2]/ul/li[2]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		act.moveToElement(x);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[6]/div/div[2]/div/ul/li[3]/ul/li/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		}
		public void lifestyle()  throws InterruptedException
		{
		diver.manage().window().maximize();
  		JavascriptExecutor js=(JavascriptExecutor)diver;
		Actions act=new Actions(diver);
		WebElement f= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[1]/a/span"));	

		act.moveToElement(f);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[2]/div/ul[1]/li[3]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement s= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[1]/a/span"));	
		act.moveToElement(s);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[2]/div/ul[2]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement t= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[1]/a/span"));	
		act.moveToElement(t);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[2]/div/ul[3]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
	
		WebElement u= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[1]/a/span"));	
		act.moveToElement(u);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[7]/div/div[2]/div/ul[4]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();

		
		}
		public void kids()  throws InterruptedException
		{
		diver.manage().window().maximize();
  		JavascriptExecutor js=(JavascriptExecutor)diver;
		Actions act=new Actions(diver);
		
		
		WebElement g= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[1]/a/span"));	
			
		
		act.moveToElement(g);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[2]/div/ul[1]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement h= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[1]/a/span"));	
		act.moveToElement(h);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[2]/div/ul[2]/li[3]/ul/li[1]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		
		WebElement i= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[1]/a/span"));
		act.moveToElement(i);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[2]/div/ul[3]/li[3]/ul/li[1]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		WebElement j= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[1]/a/span"));
		act.moveToElement(j);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[2]/div/ul[4]/li[6]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement k= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[1]/a/span"));
		act.moveToElement(k);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[8]/div/div[2]/div/ul[5]/li[3]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		}
		public void sales()  throws InterruptedException
		{
		diver.manage().window().maximize();
  		JavascriptExecutor js=(JavascriptExecutor)diver;
		Actions act=new Actions(diver);
		
		WebElement l= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[1]/a/span"));
		act.moveToElement(l);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[2]/div/ul[1]/li[1]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		WebElement m= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[1]/a/span"));
		act.moveToElement(m);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[2]/div/ul[2]/li[3]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		

		WebElement n= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[1]/a/span"));
		act.moveToElement(n);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[2]/div/ul[3]/li[4]/a")).click();
		Thread.sleep(6000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(4000);	
		js.executeScript("window.scrollBy(0,-500)", "");
		Thread.sleep(6000);
		diver.navigate().back();
		
		
		
		WebElement o= diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[1]/a/span"));
		act.moveToElement(o);
		act.perform();
		Thread.sleep(4000);	
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/ul/li[9]/div/div[2]/div/ul[4]/li[4]/a")).click();
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,500)", "");
		diver.findElement(By.xpath("//*[@id=\"product-list-items\"]/li[1]/a/div/div[1]/div/div/img")).click();
		Thread.sleep(4000);
		js.executeScript("window.scrollBy(0,800)", "");
		Thread.sleep(2000);
		diver.findElement(By.xpath("/html/body/div[1]/div[1]/main/div/section/div[1]/div/section[2]/div/div[8]/div/button")).click();
		Thread.sleep(5000);

		 File srcc=((TakesScreenshot)diver).getScreenshotAs(OutputType.FILE);
		    try {
		        	FileHandler.copy(srcc, new File("./screenshot//ss.png"));
	          	}
		    catch (IOException e) 
		                      {
		                         	e.printStackTrace();
	                           	}
		diver.navigate().back();
	    diver.navigate().back();

	    
		}
	public void searchbar()  throws InterruptedException
			{
				diver.manage().window().maximize();
				JavascriptExecutor js=(JavascriptExecutor)diver;
				Actions act=new Actions(diver);
				diver.findElement(By.xpath("//*[@id=\"nav-bar-sticky\"]/nav/div/div[2]/div[1]/button[1]")).click();
				Thread.sleep(4000);
				diver.findElement(By.name("Search")).sendKeys("inhale sonic",Keys.ENTER);
				Thread.sleep(8000);
				js.executeScript("window.scrollBy(0,400)","");
				Thread.sleep(2000);
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/section/ul/li/a/div/div[1]/div/div/img")).click();
				Thread.sleep(4000);
				js.executeScript("window.scrollBy(0,800)","");
				Thread.sleep(3000);
				diver.findElement(By.xpath("//*[@id=\"size-picker\"]/label[6]/span")).click();
				diver.findElement(By.xpath("//*[@id=\"puma-skip-here\"]/div/section/div[1]/div/section[2]/div/div[7]/div")).click();
				diver.navigate().back();
				diver.navigate().back();
				Thread.sleep(3000);
				
				diver.findElement(By.xpath("//*[@id=\"nav-cart-link\"]/div[1]")).click();
			//Thread.sleep(3000);
			//	diver.findElement(By.xpath("//*[@id=\"buttonGroup\"]/button[2]/div")).click();
				Thread.sleep(3000);
				js.executeScript("window.scrollBy(0,300)","");

				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div/section/div[2]/div[2]/div[3]/a/div/div")).click();
				Thread.sleep(3000);
				js.executeScript("window.scrollBy(0,300)","");
				
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[2]/div[1]/div[2]/input")).sendKeys("sarath");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[2]/div[2]/div[2]/input")).sendKeys("chandran");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[3]/div/div/div[2]/input")).sendKeys("686671");
				js.executeScript("window.scrollBy(0,300)","");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[4]/div/div[1]/div[2]/input")).sendKeys("abcdefghi");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[5]/div/div[2]/input")).sendKeys("jklmnop");
			//	diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[1]/div/div/div[2]/div/div[6]/div/div[2]/input")).sendKeys("686671");
				js.executeScript("window.scrollBy(0,300)","");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[2]/div[2]/div[1]/div/div[2]/input")).sendKeys("sample@gmail.com");
				js.executeScript("window.scrollBy(0,300)","");
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/fieldset[2]/div[2]/div[2]/div/div[2]/input")).sendKeys("7896541230");
				Thread.sleep(3000);
				js.executeScript("window.scrollBy(0,300)","");
				
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/form/div[3]/div/button")).click();
				Thread.sleep(3000);
				
				
				js.executeScript("window.scrollBy(0,300)","");

				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/div[2]/div[1]/div/label/div[1]")).click();
				Thread.sleep(3000);
				diver.findElement(By.xpath("/html/body/div[2]/div[1]/main/div/section/div[2]/div/div[2]/div[2]/div/button")).click();
				Thread.sleep(3000);
			//	diver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[1]/div[2]/button[2]/span")).click();
				diver.navigate().refresh();
				Thread.sleep(3000);

				diver.navigate().back();
				Thread.sleep(1000);
				diver.navigate().back();
				Thread.sleep(1000);
				diver.navigate().back();
				Thread.sleep(1000);
			    diver.navigate().back();
			    Thread.sleep(1000);
				
			    
			}
		public void login()  throws InterruptedException
				{
					diver.manage().window().maximize();

				diver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/nav/div/div[2]/div[4]/button/div[1]")).click();
				Thread.sleep(4000);			
				diver.findElement(By.xpath("//*[@id=\"radix-1\"]/div/div/div/div[4]/div/button[1]/div/div")).click();
				Thread.sleep(4000);			
				diver.findElement(By.xpath("//*[@id=\"login-container\"]/div/form/div[2]/button[1]")).click();
				Thread.sleep(3000);			
			//	diver.findElement(By.xpath("/html/body/div[7]/div/div/div/div/div[1]/div[2]/div/div/form/div[1]/div[2]/input")).click();

				diver.findElement(By.id("email")).sendKeys("alanbiju600@gmail.com");
				Thread.sleep(3000);			
			//	diver.findElement(By.xpath("/html/body/div[7]/div/div/div/div/div[1]/div[2]/div/div/form/div[2]/div[2]/input")).click();
				diver.findElement(By.id("password")).sendKeys("#Alan@puma2004#");
				Thread.sleep(3000);			
				diver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
				Thread.sleep(5000);			
			    
				}
			public void footer()  throws InterruptedException
					{
				  String parentwindow = diver.getWindowHandle();
     
				JavascriptExecutor js=(JavascriptExecutor)diver;
		
				        diver.manage().window().maximize();
						js.executeScript("window.scrollBy(0,10000)","");

					/*
						diver.findElement(By.linkText("Contact us")).click();
						js.executeScript("window.scrollBy(0,100)","");

						Thread.sleep(4000);	

						 diver.navigate().back();
							
						 Thread.sleep(4000);	
							
						 diver.findElement(By.linkText("My Account")).click();
							
						 Thread.sleep(4000);	

						 diver.navigate().back();

						 Thread.sleep(4000);	

							 
					     diver.findElement(By.linkText("Running Shoes")).click();
								
						 Thread.sleep(4000);	

						  diver.navigate().back();
			    
*/
						  Thread.sleep(4000);	
					
							 
						     diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[1]/div[3]/div[1]/div[2]/ul/li[1]/a/div")).click();
									
							 Thread.sleep(4000);	
							

				
							 Set<String> allwindowhandles = diver.getWindowHandles();
								
								for(String handle:allwindowhandles) 
									{
										System.out.println(handle);
									
										if(!handle.equalsIgnoreCase(parentwindow))
										{
											diver.switchTo().window(handle);
											  Thread.sleep(3000);	
											  diver.close();
											diver.switchTo().window(parentwindow);

										}
							 
		                      	}
								
					Thread.sleep(5000);	
		
				diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[1]/div[3]/div[1]/div[2]/ul/li[2]/a/div")).click();
				 Thread.sleep(4000);	

				
				 Set<String> allwindowhandles1 = diver.getWindowHandles();
					
					for(String handle:allwindowhandles1) 
						{
							System.out.println(handle);
						
							if(!handle.equalsIgnoreCase(parentwindow))
							{
								diver.switchTo().window(handle);
								  Thread.sleep(3000);	
								  diver.close();
								diver.switchTo().window(parentwindow);

							}
				 
               	}
					
				Thread.sleep(5000);	
		
				
				diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[1]/div[3]/div[1]/div[2]/ul/li[3]/a/div")).click();
				 Thread.sleep(4000);	

				
				 Set<String> allwindowhandles2 = diver.getWindowHandles();
					
					for(String handle:allwindowhandles2) 
						{
							System.out.println(handle);
						
							if(!handle.equalsIgnoreCase(parentwindow))
							{
								diver.switchTo().window(handle);
								  Thread.sleep(3000);	
								  diver.close();
								diver.switchTo().window(parentwindow);

							}
				 
              	}
					
					
					
					Thread.sleep(5000);	
			
					
					diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[1]/div[3]/div[1]/div[2]/ul/li[4]/a/div")).click();
					 Thread.sleep(4000);	

					
					 Set<String> allwindowhandles3 = diver.getWindowHandles();
						
						for(String handle:allwindowhandles3) 
							{
								System.out.println(handle);
							
								if(!handle.equalsIgnoreCase(parentwindow))
								{
									diver.switchTo().window(handle);
									  Thread.sleep(3000);	
									  diver.close();
									diver.switchTo().window(parentwindow);

								}
					 
	              	}
						
						
						
						Thread.sleep(5000);	
						
						
						diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[1]/div[3]/div[1]/div[2]/ul/li[5]/a/div")).click();
						 Thread.sleep(4000);	

						
						 Set<String> allwindowhandles4 = diver.getWindowHandles();
							
							for(String handle:allwindowhandles4) 
								{
									System.out.println(handle);
								
									if(!handle.equalsIgnoreCase(parentwindow))
									{
										diver.switchTo().window(handle);
										  Thread.sleep(3000);	
										  diver.close();
										diver.switchTo().window(parentwindow);

									}
						 
		              	}
							
							 Thread.sleep(4000);	
			
			diver.findElement(By.xpath("//*[@id=\"puma-skip-here\"]/div[2]/div/div/div/button[2]")).click();
			Thread.sleep(3000);	
	
							
			diver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/footer/nav/div[2]/div[1]/button")).click();
			
			Thread.sleep(4000);	
			
			
				
			diver.findElement(By.xpath("//*[@id=\"location-selector-input\"]")).sendKeys("canada");
			
			Thread.sleep(3000);	

			diver.findElement(By.xpath("//*[@id=\"location-results-listbox\"]/li/a/div")).click();
			
			Thread.sleep(4000);	

			
						
		
		/*	WebElement abc = diver.findElement(By.xpath("//*[@id=\"radix-3\"]/div"));
    	
		
		File Src1 = abc.getScreenshotAs(OutputType.FILE);
		
		try {
			FileHandler.copy(Src1, new File("./screenshot//webele.png"));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		
		
					

				}
			}
				
				*/
					}
	}

	

