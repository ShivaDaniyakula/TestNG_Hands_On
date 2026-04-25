package TestNGPack;

import org.testng.annotations.*;

public class AllAnnoations {
  @BeforeSuite
   void BeforeSuite() {
	  System.out.println("Before Suite");
	  	  
  }
  @AfterSuite
  void AfterSuite()
  {
	  System.out.println("After Suite");
	    }
  @BeforeClass
  void BeforeClass()
  {
	  System.out.println("Before Class");
	    }
  @AfterClass
  void AfetClass()
  {
	  System.out.println("After Class");
  }
  @AfterMethod
  void AfterMethod()
  {
	  System.out.println("After Method");
  }
  @BeforeMethod
  void BeforeMethod()
  {
	  System.out.println("Before Method");
  }
  @BeforeTest
  void BeforeTest()
  {
	  System.out.println("Before Test");
  }
  @AfterTest
  void AfterTest()
  {
	  System.out.println("After Test");
  }
  @Test(priority=1)
  void Test()
  {
	  System.out.println("This is test Method");
  }
  @Test(priority=2)
  void Test2()
  {
	  System.out.println("This is test 2 Method");
  }
}
