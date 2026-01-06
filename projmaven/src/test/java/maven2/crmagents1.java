package maven2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class crmagents1 {
WebDriver cr;
By l15=By.xpath("/html/body/div/div[1]/div[1]/div/form/div[1]/input");
By l16=By.xpath("/html/body/div/div[1]/div[1]/div/form/div[2]/div/input");
By l17=By.xpath("/html/body/div/div[1]/div[1]/div/form/button");
By l18=By.xpath("");
By l19=By.xpath("");

public crmagents1 (WebDriver cr)
{
	this.cr=cr;
}
public void setvalues() throws InterruptedException
{
	cr.manage().window().maximize();
	//login
	cr.findElement(l15).sendKeys("kavayarmenon@gmail.com");
	cr.findElement(l16).sendKeys("+918890765432");
	cr.findElement(l17).click();
	Thread.sleep(20000);
	
	 cr.get("https://crm.projectsinhub.com/followups");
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
	    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Cold");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Not Assigned");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Lead Value ↑");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Lead Value ↓");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(2)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(2)"))).selectByVisibleText("Lead Value");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("Today");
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
	    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).sendKeys("2025-11-25");
	    Thread.sleep(5000);
	    
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.linkText("Customers")).click();
	    Thread.sleep(8000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector(".flex > select:nth-of-type(1)"))).selectByVisibleText("Pending");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(1)")).click();
	    Thread.sleep(5000);	
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(1)"))).selectByVisibleText("Partially Paid");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(1)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(1)"))).selectByVisibleText("Paid");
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
	    cr.findElement(By.cssSelector(".flex-wrap > .transition-all")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector(".flex-wrap > .transition-all"))).selectByVisibleText("Search from date");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).clear();
	    cr.findElement(By.cssSelector("input.px-4.py-2.rounded-lg.border.border-gray-300")).sendKeys("2025-11-20");
	    Thread.sleep(5000);
	    
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.linkText("Tasks")).click();
	    Thread.sleep(8000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(22) .border")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("tr:nth-of-type(22) .border"))).selectByVisibleText("Completed");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(23) .border")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("tr:nth-of-type(23) .border"))).selectByVisibleText("Completed");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(33) .border")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("tr:nth-of-type(33) .border"))).selectByVisibleText("Completed");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("li:nth-of-type(5) .font-semibold")).click();
	    Thread.sleep(8000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("button:nth-of-type(2)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".cursor-pointer")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".absolute > svg")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("button:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("td.px-6.py-4.text-blue-600.underline.font-semibold")).click();
	    Thread.sleep(8000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(3) > .underline")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(4) > .underline")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(5) > .underline")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("tr:nth-of-type(6) > .underline")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("button:nth-of-type(4)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input.border.rounded.px-3.py-2")).click();
	    Thread.sleep(5000);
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
	    cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2"))).selectByVisibleText("Partially Paid");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2"))).selectByVisibleText("Unpaid");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2"))).selectByVisibleText("Overdue");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select.border.rounded.px-3.py-2"))).selectByVisibleText("All Status");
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
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("MERN stack");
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
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Data Science");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Data Analytics");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Software testing");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("div:nth-of-type(3) > div > .border")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Ruby");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("Java");
	    	Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("python");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input:nth-of-type(2)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input:nth-of-type(2)")).clear();
	    cr.findElement(By.cssSelector("input:nth-of-type(2)")).sendKeys("2025-11-20");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("input:nth-of-type(3)")).clear();
	    cr.findElement(By.cssSelector("input:nth-of-type(3)")).sendKeys("2025-11-20");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("select:nth-of-type(3)")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    new Select(cr.findElement(By.cssSelector("select:nth-of-type(3)"))).selectByVisibleText("All Products");
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector("svg.lucide.lucide-bell")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".scrollbar-thin > .text-white")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".overflow-hidden > .relative > .absolute")).click();
	    Thread.sleep(5000);
	    // ERROR: Caught exception [unknown command [waitFor]]
	    cr.findElement(By.cssSelector(".text-left > .font-semibold")).click();
}}
