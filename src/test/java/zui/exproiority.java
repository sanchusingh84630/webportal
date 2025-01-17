package zui;

import org.testng.annotations.Test;

public class exproiority {

	    @Test(priority = 1)
	    public void loginTest() {
	        System.out.println("Executing Login Test");
	        // Logic for login validation
	    }

	    @Test(priority = 2)
	    public void searchTest() {
	        System.out.println("Executing Search Test");
	        // Logic for search functionality
	    }

	    @Test(priority = 3)
	    public void logoutTest() {
	        System.out.println("Executing Logout Test");
	        // Logic for logout validation
	    }
	}


