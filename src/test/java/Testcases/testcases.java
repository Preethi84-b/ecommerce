package Testcases;

import org.testng.annotations.Test;

import Pageobjectclasses.APItestingpage;
import Pageobjectclasses.Cartpage;
import Pageobjectclasses.Productspage;
import testbase.Baseclass;

public class testcases extends Baseclass {
	
	@Test//(enabled=false)
	
	public void apitesting() {
		
		driver.get("https://automationexercise.com/");
		APItestingpage n=new APItestingpage(driver);
		n.clickapi();
		n.getmessage();
		n.getLinks();
		n.getLinktext();
	
	}
	@Test
public void apitestingproducts() {
		
		driver.get("https://automationexercise.com/");
		Productspage p=new Productspage(driver);
		p.sendProductlinks();
		p.getimgdisplayed();
		p.getallproducts();
		p.sendproduct();
		p.searchproduct();
		p.Addtocart();
		p.confirmmsg();}
	@Test
public void apitestingcartpage1() {
		
		
		driver.get("https://automationexercise.com/");
		Cartpage c=new Cartpage(driver);
		c.clickCart();
		c.getMsgempty();
		
		
	}
	@Test
public void apitestingcartpage2() {
		
		driver.get("https://automationexercise.com/");
		Productspage p=new Productspage(driver);
		p.sendProductlinks();
		p.getimgdisplayed();
		p.getallproducts();
		p.sendproduct();
		p.searchproduct();
		p.Addtocart();
		p.confirmmsg();
		Cartpage c=new Cartpage(driver);
	
		c.getMsgempty();
		c.clickContinue();		
		
	}
		
	
	
		
		
		
	

}
