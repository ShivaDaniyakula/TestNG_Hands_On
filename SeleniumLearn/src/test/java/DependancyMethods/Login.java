package DependancyMethods;

import org.testng.Assert;
import org.testng.annotations.*;

public class Login {
  @Test(priority=1)
   void twitter() {
	  System.out.println("login to twitter");
	  
  }
  @Test(priority=2, dependsOnMethods="twitter")
  void NewsFeed() {
	  System.out.println("login to NewsFeed");
	  Assert.assertTrue(true);
  }
  @Test(priority=3, dependsOnMethods="NewsFeed")
  void ScrollDown()
  {
	  System.out.println("Login to ScrollDown");
	  Assert.assertTrue(false);
  }
}
