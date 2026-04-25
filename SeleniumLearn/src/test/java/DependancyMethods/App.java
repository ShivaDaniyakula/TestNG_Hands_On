package DependancyMethods;

import org.testng.Assert;
import org.testng.annotations.*;

public class App {
  @Test(priority=1, groups={"sanity"})
   void twitter() {
	  System.out.println("login to twitter X");
	  
  }
  @Test(priority=2, groups={"sanity"})
  void NewsFeed() {
	  System.out.println("login to Fans Feed");
	 
  }
  @Test(priority=3, groups={"Sanity"})
  void ScrollDown()
  {
	  System.out.println("ScrollDown to bottom");
	
  }
}
