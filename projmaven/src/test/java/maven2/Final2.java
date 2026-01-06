package maven2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import maven1.Final1;

public class Final2{
	WebDriver diver;
	@BeforeMethod
	public void setup()
	{
		diver=new ChromeDriver();
		
	}

	@BeforeMethod
	public void urlget()
	{
		diver.get("https://in.puma.com/in/en");
	}
	
	@Test
	public void testlog() throws InterruptedException
	{
		Final1 ob=new Final1(diver);
	    ob.blackfriday();
		ob.New();
		ob.men();
		ob.women();
		ob.sports();
		ob.motosports();
		ob.lifestyle();
	    ob.kids();
		ob.sales();
		ob.searchbar();
		ob.login();
    	ob.footer();
	}

}
