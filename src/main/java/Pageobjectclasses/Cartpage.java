package Pageobjectclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage  {
	
	 WebDriver driver;
	
	public Cartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="(//*[@href=\"/view_cart\"])[last()-1]")   private WebElement clickcart;
	@FindBy(id="empty_cart") private WebElement getmsgempty;
	@FindBy(xpath="(//*[ @href=\"/products\"])[last()]") private WebElement clickproductdhere;
	@FindBy(xpath="//*[@class='btn btn-default check_out']") private WebElement clickcheckout;
	@FindBy(xpath="//*[@data-dismiss=\"modal\"]") private WebElement clickcontinue;
	
	public void clickCart() { clickcart.click();} 
	public void getMsgempty() { String text=getmsgempty.getText();
	System.out.println(text);
	if(text.equals("Cart is empty! Click here to buy products.")) {	clickproductdhere.click();}
	else{
	 clickcheckout.click();
	}
	}
	public void clickContinue() { clickcontinue.click();} 
	
	
	} 

