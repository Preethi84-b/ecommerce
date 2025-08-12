package Pageobjectclasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class APItestingpage {
	private WebDriver driver;
	
	public APItestingpage(WebDriver driver) {
		this.driver=driver;
		
	}
	public WebDriver getDriver() {
	    return this.driver;
	}
	
	By apiclick=By.xpath("//a[contains( text(),' API ')]");
	By getmsg=By.xpath("//*[@class='title text-center']");
	By getlinks=By.xpath("(//*[@data-toggle='collapse'])");
	By getlinktext=By.xpath("//*[@class='panel-group']");

	
	public void clickapi() {
		driver.findElement(apiclick).click();
	}
	public void getmessage() {
		driver.findElement(getmsg).getText();
	}
	public void getLinks() {
		List<WebElement> s=driver.findElements(getlinks);
		for(WebElement x:s) {
			/*Wait<WebDriver> wait= new FluentWait<>(driver)
			.withTimeout(Duration.ofSeconds(150000))
		    .pollingEvery(Duration.ofMillis(10))
		    .ignoring(NoSuchElementException.class);
			WebElement clickableElement = wait.until(driver -> {
		        return (x.isDisplayed() && x.isEnabled()) ? x : null;
		    });*/
		
			
				if(!(x.getText()).equals("Feedback for Us")){
					JavascriptExecutor js1=(JavascriptExecutor)driver;
					js1.executeScript("arguments[0].click()",x);}}
					 
				}public void getLinktext() {
					List<WebElement> s1=driver.findElements(getlinktext);
					for(WebElement x1:s1) {
						/*Wait<WebDriver> wait= new FluentWait<>(driver)
						.withTimeout(Duration.ofSeconds(150000))
					    .pollingEvery(Duration.ofMillis(10))
					    .ignoring(NoSuchElementException.class);
						WebElement clickableElement = wait.until(driver -> {
					        return (x.isDisplayed() && x.isEnabled()) ? x : null;
					    });*/
					
						System.out.println(x1.getText());
					
							
				
				 
			}}
			}

			 
		    
		
		
		
	

