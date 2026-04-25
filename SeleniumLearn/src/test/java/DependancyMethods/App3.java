package DependancyMethods;

import org.testng.Assert;
import org.testng.annotations.*;

public class App3 {
  @Test(priority=1, groups= {"sanity","regression","functional"})
   void twitter() {
	  System.out.println("login to twitter");
	  
  }
  @Test(priority=2, groups={"sanity","regression","functional"})
  void NewsFeed() {
	  System.out.println("login to NewsFeed");
	  Assert.assertTrue(true);
  }
  @Test(priority=3, groups={"sanity","regression","functional"})
  void ScrollDown()
  {
	  System.out.println("Login to ScrollDown");
	  Assert.assertTrue(false);
  }
}
