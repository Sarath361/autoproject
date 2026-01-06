package maven1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import maven2.crmagents1;

public class crmagents {
	WebDriver cr;
	@BeforeTest
	public void ser()
	{
		cr=new ChromeDriver();
	}
	@BeforeMethod
	public void gh()
	{
		cr.get("https://crm.projectsinhub.com");
	}
	@Test
	public void er() throws InterruptedException
	{
		crmagents1 o = new crmagents1 (cr);
		o.setvalues();
		
	}
	}

