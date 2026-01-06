package maven2;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select; 

public class crm2 {
	
	WebDriver cr;
	By l1=By.xpath("/html/body/div/div[1]/div[1]/div/form/div[1]/input");
	By l2=By.xpath("/html/body/div/div[1]/div[1]/div/form/div[2]/div/input");
	By l3=By.xpath("/html/body/div/div[1]/div[1]/div/form/button");
	By l4=By.xpath("/html/body/div/div[1]/div[1]/div/aside/ul/li[2]/a");
	By l5=By.xpath("/html/body/div/div[1]/div[2]/div/div[2]/button");
	By l6=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/form/div[1]/input");
	By l7=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/form/div[2]/select");
	By l8=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/form/div[3]/input");
	By l9=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/form/div[4]/div/input");
	By l10=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/form/button");
	By l11=By.xpath("/html/body/div/div[1]/div[2]/div/div[3]/div[2]/div[1]/button[3]");
	By l12=By.xpath("/html/body/div/div[1]/div[3]/div/div[3]/select");
	By l13=By.xpath("/html/body/div/div[1]/div[3]/div/div[4]/input");
	By l14=By.xpath("/html/body/div/div[1]/div[3]/div/div[5]/button[2]");
	By l15=By.xpath("");
	By l16=By.xpath("/html/body/div/div[1]/div[2]/div/div[3]/div[2]/div[3]/button[1]");
	By l17=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/div/table/tbody/tr[1]/td[4]/label/div");
	By l18=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/button");
	By l19=By.xpath("/html/body/div/div[1]/div[2]/div/div[3]/div[2]/div[3]/button[2]");
	By l20=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/div[2]/div/table/tbody/tr[4]/td[6]/label/div");
	By l21=By.xpath("/html/body/div/div[1]/div[3]/div[2]/div/div/button");
	
	
	
	
	

	public crm2(WebDriver driver)
	{
		this.cr=driver;
		
	}
	public void setvalues() throws InterruptedException
	{
		cr.manage().window().maximize();
		//admin login
		cr.findElement(l1).sendKeys("nygilbinoy83@gmail.com");
		cr.findElement(l2).sendKeys("Nygil@123");
		cr.findElement(l3).click();
		
		Thread.sleep(20000);
		
		
		
		
		//clicking on staff module
		cr.findElement(l4).click();
		Thread.sleep(10000);
		/*
		Thread.sleep(5000);
		cr.findElement(l5).click();
		cr.findElement(l6).sendKeys("Alan Walker");
		Select s=new Select(cr.findElement(l7));
		s.selectByVisibleText("Sub-Admin");
		cr.findElement(l8).sendKeys("alanbiju600@gmail.com");
		cr.findElement(l9).sendKeys("7306672421");
		cr.findElement(l10).click();
		
		//remove sub-admin
		Thread.sleep(8000);
		cr.findElement(l11).click();
		Select s1=new Select(cr.findElement(l12));
		s1.selectByVisibleText("savio george");
		cr.findElement(l13).sendKeys("DELETE");
		cr.findElement(l14).click();
		
		
		*/
		
		
		  //clicking on staff module
		   // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.linkText("Staffs")).click();
		    Thread.sleep(8000);
	
			
			//assign Teams
			cr.findElement(l16).click();
			Thread.sleep(5000);
			cr.findElement(l17).click();	
			Thread.sleep(5000);
			cr.findElement(l18).click();
			Thread.sleep(5000);
			cr.findElement(l19).click();
			Thread.sleep(5000);
			cr.findElement(l20).click();
			Thread.sleep(5000);
			cr.findElement(l21).click();
			Thread.sleep(5000);
			
			// Label: Test
		    // ERROR: Caught exception [ERROR: Unsupported command [resizeWindow | 1536,729 | ]]
		    cr.get("https://crm.projectsinhub.com/leads");
		    
		   Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("svg.w-4.h-4.transition-transform")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(2)")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(3) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(3) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(4) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(4) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(5) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(5) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(6) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(6) > .capitalize")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(7)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("label:nth-of-type(7)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("svg.w-4.h-4.transition-transform.rotate-180")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("svg.-mr-1.ml-2.h-5.w-5")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("button:nth-of-type(10)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".inline-flex")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".absolute > div > button:nth-of-type(1)")).click();
		    Thread.sleep(10000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition"))).selectByVisibleText("Hot");
		    // ERROR: Caught exception [unknown command [waitFor]]
		    Thread.sleep(5000);
		    cr.findElement(By.cssSelector(".flex-wrap > .transition")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition"))).selectByVisibleText("Warm");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition"))).selectByVisibleText("Cold");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition"))).selectByVisibleText("Not Assigned");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition"))).selectByVisibleText("Priority");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all"))).selectByVisibleText("Alan Walker");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("suriya ms");
		    Thread.sleep(5000);
		    
		    //follow -ups
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("li:nth-of-type(4) .font-semibold")).click();
		    Thread.sleep(8000);
		   
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Hot");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Warm");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(1)"))).selectByVisibleText("Cold");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(1)"))).selectByVisibleText("Not Assigned");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Priority");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Alan Walker");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    	Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("SIDHARTH KV");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Saviyo George");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Kavya R Menon");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("one");
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Assigned To");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    	Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Lead Value ↑");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Lead Value ↓");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Lead Value");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("Yesterday");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("div.flex.justify-between.items-center.p-3")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("Search from date");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).sendKeys("2025-11-27");
		    Thread.sleep(5000);
		    
		    
		    //Customers
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("li:nth-of-type(5) .font-semibold")).click();
		    Thread.sleep(8000);
		    
		     
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Pending");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Partially Paid");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    	Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Paid");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Payment Status");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Active");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Inactive");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("All");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all"))).selectByVisibleText("Today");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("Yesterday");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".justify-between > .flex > .transition-all"))).selectByVisibleText("Search from date");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		     Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).sendKeys("2025-11-25");
		    	Thread.sleep(5000);
		    
		    //tasks
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("li:nth-of-type(6) .font-semibold")).click();
		    Thread.sleep(5000);
		    
		    
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".shadow")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("name")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("name")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("name")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.name("name")).sendKeys("blah blah");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("assignedTo")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.name("assignedTo"))).selectByVisibleText("Alan Walker (Sub-Admin)");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).clear();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).sendKeys("2025-12-04");
		    Thread.sleep(5000);	
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.name("description")).sendKeys("Perform a full backup of all servers and databases on the scheduled date. Verify backup integrity and confirm successful storage.");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("form > .text-white")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("div:nth-of-type(2) .border")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".text-center > .absolute")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("div:nth-of-type(2) > .flex > button:nth-of-type(1) > svg")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".rounded")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.name("description")).sendKeys(" This task is critical for data protection and disaster recovery planning.");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("form > .text-white")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".text-center > .absolute")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".appearance-none")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector(".appearance-none"))).selectByVisibleText("Agent");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".shadow")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("name")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("name")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.name("name")).sendKeys("qwerty");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("assignedTo")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.name("assignedTo"))).selectByVisibleText("Kavya R Menon (Agent)");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).click();
		    Thread.sleep(5000);	
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("deadline")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.name("deadline")).sendKeys("2025-12-06");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).clear();
		    	Thread.sleep(5000);
		    cr.findElement(By.name("description")).sendKeys("asdfgfdcxc vbjkjhgfdhsaretrkgjvy@$Wjtuvhhytqadfgjkn;jihgfdssfxghg hoiloi6teqafjlkl\no75weghl;\\\\\n9lkyt l;'\n6=\n'lkujl;'\n692\n59|uk;'");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("form > .text-white")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		   cr.findElement(By.cssSelector("div:nth-of-type(1) > .justify-center > button:nth-of-type(1) path")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("tr:nth-of-type(5) .font-medium")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.name("description")).clear();
		    cr.findElement(By.name("description")).sendKeys("asdfgfdcxc vbjkjhgfdhsaretrkgjvy@$Wjtuvhhytqadfgjkn;jihgfdssfxghg hoiloi6teqafjlkl\no75weghl;\\\\\n9lkyt l;'\n6=\n'lkujl;'\n692\n59|uk;' 876rewsdfyuijhfdhjhhfgytsrtdyfiugoipjhoigwIOUFHGWifhwihdweiohdwEIJFWRFV9ERFJWRCSAFCSAFHWRFWRFGWFRWFBSVNFSOVR9HFRENVROJFWEF0WEHFWE0F0[WEFH[WOHFWRROSA0JFWE9FDHQE-RUFW0YF0234R0T42548587508437509243734265320857324087305748320348575894302-4569543-24549760-");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("form > .text-white")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".text-center > .absolute")).click();
		    Thread.sleep(5000);
		    
		    
		    //payments,payments reports,reports
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.linkText("Payments")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .text-white")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > button:nth-of-type(2)")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("button:nth-of-type(3)")).click();
		    	Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("button:nth-of-type(4)")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.border.rounded.px-3.py-2")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input.border.rounded.px-3.py-2")).clear();
		    cr.findElement(By.cssSelector("input.border.rounded.px-3.py-2")).sendKeys("kkk");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2"))).selectByVisibleText("Paid");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Cash");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("UPI");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Card");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Bank Transfer");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("All Payment Modes");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Digital Marketing");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Software testing");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("All Products");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input:nth-of-type(2)")).clear();
		    cr.findElement(By.cssSelector("input:nth-of-type(2)")).sendKeys("2025-11-27");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("input:nth-of-type(3)")).clear();
		    Thread.sleep(5000);
		    cr.findElement(By.cssSelector("input:nth-of-type(3)")).sendKeys("2025-11-30");
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("li:nth-of-type(8) .font-semibold")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("canvas")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("canvas")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("canvas")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("canvas")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".from-white > div > [role=\"img\"]")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".from-white > div > [role=\"img\"]")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".from-white > div > [role=\"img\"]")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".from-white > div > [role=\"img\"]")).click();
		    Thread.sleep(5000);
		    
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.linkText("Reports")).click();
		    Thread.sleep(8000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > .text-white")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".flex-wrap > button:nth-of-type(2)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("button:nth-of-type(3)")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector("svg.lucide.lucide-bell")).click();
		    Thread.sleep(5000);
		    // ERROR: Caught exception [unknown command [waitFor]]
		    cr.findElement(By.cssSelector(".text-left > .font-semibold")).click();
		
		
			}}

