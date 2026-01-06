package projmaven1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import projmaven.testmaven;



public class nevamtset {
	WebDriver rr;
	@BeforeTest
	public void ser()
	{
		rr=new ChromeDriver();
	}
	@BeforeMethod
	public void gh()
	{
		rr.get("https://www.amazon.in");
	}
	@Test
	public void er() throws InterruptedException
	{
	 testmaven ob=new testmaven (rr);
		ob.setvalues();
		
	}
	}


