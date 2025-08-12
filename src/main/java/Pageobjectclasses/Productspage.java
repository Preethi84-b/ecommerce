package Pageobjectclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Productspage {
  WebDriver driver;
	public Productspage(WebDriver driver) {
this.driver=driver;
	}
	
	
	By productslink=By.xpath("//*[@href='/products']");
	By img=By.xpath("//*[@id='sale_image']");
	By prdsearch=By.xpath("//*[@name='search']");
	By productsearch=By.xpath("//*[@id='submit_search']");
	By tpo1=By.xpath("(//*[@data-product-id='1' and contains(text(),'Add')])[position()=2]");
	By products=By.xpath("//*[@class='left-sidebar']");
	By confirmmsg1=By.xpath("//p//a[@href='/view_cart']");
		
	//action methods
	
	public void sendProductlinks() {
		
		driver.findElement(productslink).click();
		}
public void getimgdisplayed() {
		
		System.out.println(driver.findElement(img).isDisplayed());
	
		}
public void sendproduct() {
	
	driver.findElement(prdsearch).sendKeys("tops");
	}
public void searchproduct() {
	
	driver.findElement(productsearch).click();
	}
public void Addtocart() {
	
	WebElement x=driver.findElement(tpo1);
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	js1.executeScript("arguments[0].click()",x);
	}
public void confirmmsg() {
	
	driver.findElement(confirmmsg1).click();

	}
public void getallproducts() {
	
	System.out.println(driver.findElement(products).getText());

	}

	

}
