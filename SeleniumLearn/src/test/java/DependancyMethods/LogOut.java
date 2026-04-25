package DependancyMethods;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogOut {
  @Test (priority=1)
  public void twitter() {
	  System.out.println("Log out Twitter");
	  
  }
  @Test (priority=2, dependsOnMethods= {"twitter"})
  void NewsFeed()
  {
	  System.out.println("Log out NewsFeed");
	  Assert.assertTrue(true);
  }
  @Test(priority=3, dependsOnMethods= {"NewsFeed"})
  void ScrollDown()
  {
	  System.out.println("Log out ScrollDown");
	  Assert.assertTrue(false);
	    }
}
