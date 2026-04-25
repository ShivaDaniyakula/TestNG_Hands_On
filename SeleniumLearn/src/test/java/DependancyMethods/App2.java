package DependancyMethods;

import org.testng.Assert;
import org.testng.annotations.*;

public class App2 {
  @Test(priority=1, groups= {"Regression"})
   void twitter() {
	  System.out.println("login to app");
	  
  }
  @Test(priority=2, groups={"Regression"})
  void NewsFeed() {
	  System.out.println("login to up");
	 
  }
  @Test(priority=3, groups={"Regression"})
  void ScrollDown()
  {
	  System.out.println("Login to Down");
	  
  }
}
