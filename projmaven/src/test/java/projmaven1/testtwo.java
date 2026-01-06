package projmaven1;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class testtwo {
	WebDriver pr;
	By l1=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/button"); // new & featured
	By l2=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"); // men
	By l3=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"); //women
	By l4=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"); //kids
	By l5=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"); //sale
	By l6=By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[6]/div/a"); //SNKRS
			 
public testtwo(WebDriver driver)
{
     this.pr=driver;
}
		
	public void setvalues() throws  InterruptedException
	{
		pr.manage().window().maximize();
		
		pr.findElement(l1).click();
		Thread.sleep(5000);
		
		 pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/details/div/div[1]/ul/li[7]/a")).click();
		 
			JavascriptExecutor a=(JavascriptExecutor)pr;
			a.executeScript("window.scrollBy(0,500)","");
		 
			pr.findElement(By.xpath("/html/body/div[5]/div/div/div[2]/div[6]/div/div/div/div/section/ul/li[2]/div/a/figure/div[1]/div/div/div/img")).click();
			
			JavascriptExecutor a1=(JavascriptExecutor)pr;
			a1.executeScript("window.scrollBy(0,500)","");
			
			//Thread.sleep(5000);
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[5]/label")).click();
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
			
			Thread.sleep(5000);
			
			pr.navigate().back();
			pr.navigate().back();
			
	        WebElement a2=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/button"));
			Actions act=new Actions(pr);
			act.moveToElement(a2);
			act.perform();
			
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/details/div/div[2]/ul/li[4]/a")).click();
			
		JavascriptExecutor a21=(JavascriptExecutor)pr;
		a21.executeScript("window.scrollBy(0,1500)","");
		
		pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[7]/div[2]/main/section/div/div[5]/div/figure/a[1]")).click();
		
		JavascriptExecutor a211=(JavascriptExecutor)pr;
		a211.executeScript("window.scrollBy(0,500)","");
			
			//Thread.sleep(5000);
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[7]/label")).click();
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
		
		Thread.sleep(5000);
		
		pr.navigate().back();
		pr.navigate().back();
		
		  WebElement a31=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/button"));
			Actions act1=new Actions(pr);
			act1.moveToElement(a31);
			act1.perform();
			
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/details/div/div[3]/ul/li[8]/a")).click();
			
		JavascriptExecutor a3=(JavascriptExecutor)pr;
		a3.executeScript("window.scrollBy(0,1500)","");
		
		pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();
		
		JavascriptExecutor a312=(JavascriptExecutor)pr;
		a312.executeScript("window.scrollBy(0,500)","");
			
			//Thread.sleep(5000);
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div[1]/div[10]/label")).click();
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
		
		Thread.sleep(5000);
		
		pr.navigate().back();
		pr.navigate().back();
		
		  WebElement a41=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/button"));
			Actions act2=new Actions(pr);
			act2.moveToElement(a41);
			act2.perform();
			
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[1]/div/details/div/div[4]/ul/li[9]/a")).click();
			
		JavascriptExecutor a411=(JavascriptExecutor)pr;
		a411.executeScript("window.scrollBy(0,500)","");
		
		pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[2]/div/figure/a[2]/div/img")).click();
		
		JavascriptExecutor a42=(JavascriptExecutor)pr;
		a42.executeScript("window.scrollBy(0,500)","");
			
			//Thread.sleep(5000);
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[13]/label")).click();
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
		
		Thread.sleep(5000);
		
		pr.navigate().back();
		pr.navigate().back();
		
		pr.findElement(l2).click();
		Thread.sleep(5000);
		
		 WebElement a51=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"));
			Actions act5=new Actions(pr);
			act5.moveToElement(a51);
			act5.perform();
			
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/details/div/div[1]/ul/li[2]/a")).click();
			
		JavascriptExecutor a511=(JavascriptExecutor)pr;
		a511.executeScript("window.scrollBy(0,500)","");
		
		pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[6]/div/figure/a[2]/div/img")).click();
		
		JavascriptExecutor a52=(JavascriptExecutor)pr;
		a52.executeScript("window.scrollBy(0,500)","");
			
			//Thread.sleep(5000);
			
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[10]/label")).click();
			//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
		
		Thread.sleep(5000);
		
		pr.navigate().back();
		pr.navigate().back();
		
		
		WebElement a523=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"));
		Actions act6=new Actions(pr);
		act6.moveToElement(a523);
		act6.perform();
		
	pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/details/div/div[2]/ul/li[6]/a")).click();
		
	JavascriptExecutor a533=(JavascriptExecutor)pr;
	a533.executeScript("window.scrollBy(0,500)","");
	
	pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[4]/div/figure/a[2]/div/img")).click();
	
	JavascriptExecutor a532=(JavascriptExecutor)pr;
	a532.executeScript("window.scrollBy(0,500)","");
		
		//Thread.sleep(5000);
		
		//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[9]/label")).click();
		//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();
	
	Thread.sleep(5000);
	
	pr.navigate().back();
	pr.navigate().back();

	
	WebElement a544=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"));
	Actions act7=new Actions(pr);
	act7.moveToElement(a544);
	act7.perform();
	
pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/details/div/div[3]/ul/li[7]/a")).click();
	
JavascriptExecutor a5414=(JavascriptExecutor)pr;
a5414.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[4]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5424=(JavascriptExecutor)pr;
a5424.executeScript("window.scrollBy(0,500)","");
	
	//Thread.sleep(5000);
	
	//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[4]/label")).click();
	//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();


WebElement a582=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"));
Actions act9=new Actions(pr);
act9.moveToElement(a582);
act9.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/details/div/div[4]/ul/li[5]/a")).click();

JavascriptExecutor a519=(JavascriptExecutor)pr;
a519.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[2]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529=(JavascriptExecutor)pr;
a529.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[11]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();


WebElement a525=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/a"));
Actions act8=new Actions(pr);
act8.moveToElement(a525);
act8.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[2]/div/details/div/div[5]/ul/li[3]/a")).click();

JavascriptExecutor a563=(JavascriptExecutor)pr;
a563.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[7]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a727=(JavascriptExecutor)pr;
a727.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

		
		pr.findElement(l3).click();
		Thread.sleep(2000);

WebElement a5821=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"));
Actions act91=new Actions(pr);
act91.moveToElement(a5821);
act91.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/details/div/div[1]/ul/li[2]/a")).click();

JavascriptExecutor a5191=(JavascriptExecutor)pr;
a5191.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5291=(JavascriptExecutor)pr;
a5291.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[2]/div[2]/div/a[24]/div/img")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[8]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a58211=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"));
Actions act911=new Actions(pr);
act911.moveToElement(a58211);
act911.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/details/div/div[2]/ul/li[10]/a")).click();

JavascriptExecutor a51911=(JavascriptExecutor)pr;
a51911.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a52911=(JavascriptExecutor)pr;
a52911.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[2]/div[2]/div/a[9]/div/img")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div[1]/div[4]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();


WebElement a582111=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"));
Actions act9111=new Actions(pr);
act9111.moveToElement(a582111);
act9111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/details/div/div[3]/ul/li[9]/a")).click();

JavascriptExecutor a519111=(JavascriptExecutor)pr;
a519111.executeScript("window.scrollBy(0,2700)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[16]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529111=(JavascriptExecutor)pr;
a529111.executeScript("window.scrollBy(0,200)","");

Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[4]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a5821156=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"));
Actions act911891=new Actions(pr);
act911891.moveToElement(a5821156);
act911891.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/details/div/div[4]/ul/li[5]/a")).click();

JavascriptExecutor a51915611=(JavascriptExecutor)pr;
a51915611.executeScript("window.scrollBy(0,2500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[19]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5291111=(JavascriptExecutor)pr;
a5291111.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[4]/div/div[1]/div[1]/div/div[1]/div[2]/div/div[1]/div[2]/div/div[2]/div[2]/ul/li[10]/button")).click();
//pr.findElement(By.xpath("/html/body/div[4]/div/div[1]/div[1]/div/div[1]/div[2]/div/div[1]/div[2]/div/div[2]/div[2]/div/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a5821111=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/a"));
Actions act91111=new Actions(pr);
act91111.moveToElement(a5821111);
act91111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[3]/div/details/div/div[5]/ul/li[5]/a")).click();

JavascriptExecutor a5191111=(JavascriptExecutor)pr;
a5191111.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a52911111=(JavascriptExecutor)pr;
a52911111.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[2]/div[2]/div/a[2]/div/img")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[2]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();


		
		
		pr.findElement(l4).click();
		Thread.sleep(5000);
		
		WebElement a5821110=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act911111=new Actions(pr);
act911111.moveToElement(a5821110);
act911111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[1]/ul/li[7]/a")).click();

JavascriptExecutor a5191181=(JavascriptExecutor)pr;
a5191181.executeScript("window.scrollBy(0,200)","");
Thread.sleep(5000);


pr.findElement(By.xpath("/html/body/div[5]/div/div/div[2]/div[2]/div/div/div/div[1]/div[1]/div/div/div/div[2]/div/div/div/a")).click();

JavascriptExecutor a529451=(JavascriptExecutor)pr;
a529451.executeScript("window.scrollBy(0,700)","");

Thread.sleep(5000);

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5294512=(JavascriptExecutor)pr;
a5294512.executeScript("window.scrollBy(0,500)","");
Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[6]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();
pr.navigate().back();

WebElement a5821110541252=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act91111781=new Actions(pr);
act91111781.moveToElement(a5821110541252);
act91111781.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[2]/ul/li[3]/a")).click();

JavascriptExecutor a519118785=(JavascriptExecutor)pr;
a519118785.executeScript("window.scrollBy(0,1500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[9]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529451456=(JavascriptExecutor)pr;
a529451456.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[5]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[2]/ul/li[3]/a")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[8]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a58211101798=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act91111111=new Actions(pr);
act91111111.moveToElement(a58211101798);
act91111111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[3]/ul/li[5]/a")).click();

JavascriptExecutor a5191181568=(JavascriptExecutor)pr;
a5191181568.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[1]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529451556=(JavascriptExecutor)pr;
a529451556.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[5]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a582111011=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act458=new Actions(pr);
act458.moveToElement(a582111011);
act458.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[4]/ul[1]/li[2]/a")).click();

JavascriptExecutor a519118111=(JavascriptExecutor)pr;
a519118111.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[7]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a52945111=(JavascriptExecutor)pr;
a52945111.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[8]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a5821114564951=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act91114561=new Actions(pr);
act91114561.moveToElement(a5821114564951);
act91114561.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[4]/ul[2]/li[3]/a")).click();

JavascriptExecutor a519118111451=(JavascriptExecutor)pr;
a519118111451.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[10]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529451111=(JavascriptExecutor)pr;
a529451111.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[2]/div[2]/div/a[2]/div/img")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[11]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a58211145649512=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/a"));
Actions act911145612=new Actions(pr);
act911145612.moveToElement(a58211145649512);
act911145612.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[4]/div/details/div/div[5]/ul/li[5]/a")).click();

JavascriptExecutor a5191181114512=(JavascriptExecutor)pr;
a5191181114512.executeScript("window.scrollBy(0,1000)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[10]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5294511112=(JavascriptExecutor)pr;
a5294511112.executeScript("window.scrollBy(0,500)","");

Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

pr.navigate().back();
pr.navigate().back();

		pr.findElement(l5).click();
		Thread.sleep(5000);
		
		
WebElement a58211101=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"));
Actions act9111111=new Actions(pr);
act9111111.moveToElement(a58211101);
act9111111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[1]/ul/li[2]/a")).click();

JavascriptExecutor a51911811=(JavascriptExecutor)pr;
a51911811.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[5]/div[2]/main/section/div/div[5]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5294511=(JavascriptExecutor)pr;
a5294511.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[10]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a582111156=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"));
Actions act91111114=new Actions(pr);
act91111114.moveToElement(a582111156);
act91111114.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[2]/ul/li[3]/a")).click();

JavascriptExecutor a5191181111=(JavascriptExecutor)pr;
a5191181111.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[15]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a529451111751=(JavascriptExecutor)pr;
a529451111751.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[3]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a58211101178=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"));
Actions act911111111=new Actions(pr);
act911111111.moveToElement(a58211101178);
act911111111.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[3]/ul/li[4]/a")).click();

JavascriptExecutor a51911811111=(JavascriptExecutor)pr;
a51911811111.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[8]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a52945111186=(JavascriptExecutor)pr;
a52945111186.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[3]/ul/li[4]/a")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a58211101156=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"));
Actions act4565=new Actions(pr);
act4565.moveToElement(a58211101156);
act4565.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[4]/ul/li[3]/a")).click();

JavascriptExecutor a752=(JavascriptExecutor)pr;
a752.executeScript("window.scrollBy(0,1000)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[9]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5294511111=(JavascriptExecutor)pr;
a5294511111.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);

//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[3]/fieldset/div[1]/div/div[3]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

WebElement a5821110111=pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/a"));
Actions act9111111147=new Actions(pr);
act9111111147.moveToElement(a5821110111);
act9111111147.perform();

pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[5]/div/details/div/div[5]/ul/li[5]/a")).click();

JavascriptExecutor a519118111756=(JavascriptExecutor)pr;
a519118111756.executeScript("window.scrollBy(0,500)","");

pr.findElement(By.xpath("/html/body/div[5]/div/div/div/div[5]/div/div[6]/div[2]/main/section/div/div[17]/div/figure/a[2]/div/img")).click();

JavascriptExecutor a5294511166=(JavascriptExecutor)pr;
a5294511166.executeScript("window.scrollBy(0,500)","");

//Thread.sleep(5000);
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[2]/div[2]/div/a[7]/div/img")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[4]/fieldset/div[1]/div[1]/div[8]/label")).click();
//pr.findElement(By.xpath("/html/body/div[6]/div/main/div[2]/div[3]/div[5]/div[1]/button")).click();

Thread.sleep(5000);

pr.navigate().back();
pr.navigate().back();

	

		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[2]/nav/ul/li[6]/div/a")).click();
		try 
		{
			File src=((TakesScreenshot)pr).getScreenshotAs(OutputType.FILE);

	    FileHandler.copy(src,new File("./screenshort1//projmaven1testtwo1.png"));
		}
		catch(IOException e)
		{}
		WebElement kl=pr.findElement(By.xpath("/html/body/div[4]/div/div[1]/div[1]/div/header/div[1]/section/div/div[2]/ul"));
		File src1=kl.getScreenshotAs(OutputType.FILE);
		try {
			 FileHandler.copy(src1,new File("./screenshort1//projmaven1testtwo1.1.png"));
		}
		catch(IOException e)
		{}
		
		
		Thread.sleep(10000);
		
		pr.navigate().back();
		
		Thread.sleep(5000);
		
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[3]/div/search/form/div/div[2]/div/div[1]/div[1]/button")).click();
		Thread.sleep(8000);
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/header/div/div/div[3]/div/search/form/div/div[2]/div/div[1]/input")).sendKeys("sneakers men");
		Thread.sleep(5000);
		
		pr.navigate().back();
		Thread.sleep(5000);
		
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/div[1]/div/div[2]/nav/ul/li[1]/a/p")).click();
		Thread.sleep(8000);
		
		WebElement aqwer=pr.findElement(By.xpath("/html/body/div[4]/div/nav/div[1]/div/div[2]/nav/ul/li[2]/a/p"));
		Actions act789456123=new Actions(pr);
		act789456123.moveToElement(aqwer);
		act789456123.perform();
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/div[1]/div/div[2]/nav/ul/li[2]/details/div/div/ul/li[1]/a")).click();
		Thread.sleep(8000);
		
		pr.navigate().back();
		
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/div[1]/div/div[2]/nav/ul/li[3]/a/p")).click();
		Thread.sleep(8000);
		pr.navigate().back();
		
		pr.findElement(By.xpath("/html/body/div[4]/div/nav/div[1]/div/div[2]/nav/ul/li[4]/a/p")).click();
		Thread.sleep(8000);
		
	
		pr.findElement(By.xpath("/html/body/div[1]/div/div/div/div/form/div/div[2]/div[1]/input")).sendKeys("sarathchandrank361@gmail.com");
		
		Thread.sleep(2000);
		
		pr.findElement(By.xpath("/html/body/div[1]/div/div/div/div/form/div/div[4]/button")).click();
		
		pr.navigate().back();		
		pr.navigate().back();
		pr.navigate().back();
		pr.navigate().back();		
		pr.navigate().back();
		
		
		
		
		
				}}