package projmaven;

import org.openqa.selenium.WebDriver;
import  org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import projmaven1.testtwo;




public class testone {
	 
		WebDriver pr;
	
		@BeforeTest
		public void wed()
		{
			pr = new ChromeDriver();
		//pr= new EdgeDriver();
		//pr =  new FirefoxDriver();

		}
		@BeforeMethod
		public void gh()
		{
			pr.get("https://www.nike.com/in/");
		}
		@Test
		public void er() throws InterruptedException
		{
		testtwo	ob= new testtwo(pr);
		ob.setvalues();
		}}
		

