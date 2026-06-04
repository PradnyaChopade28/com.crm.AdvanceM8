package HelperMethods;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class CreatingDependecy {
	@Test (priority = 0)
	public void register() {
		fail("defect in register...") ;
		System.out.println("I am Register");	
	}
	
	@Test (priority = 1, dependsOnMethods = "register")
	public void login() {
		System.out.println("I am login...");	
	}
	@Test (priority = 1, dependsOnMethods = {"register","login"})
	public void homePage() {
		System.out.println("I am Home Page");
	}
	

}
