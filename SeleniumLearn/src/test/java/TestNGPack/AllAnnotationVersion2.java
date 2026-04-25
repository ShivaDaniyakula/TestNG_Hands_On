package TestNGPack;
 
import org.testng.annotations.*;
 
public class AllAnnotationVersion2 {
 
  @BeforeSuite
  public void beforeSuite() {
    System.out.println("Before Suite");
  }
 
  @BeforeTest
  public void beforeTest() {
    System.out.println("Before Test");
  }
 
  @BeforeClass
  public void beforeClass() {
    System.out.println("Before Class");
  }
 
  @BeforeMethod
  public void beforeMethod() {
    System.out.println("Before Method");
  }
 
  @Test(priority = 1)
  public void test1() {
    System.out.println("This is test Method 1");
  }
 
  @Test(priority = 2)
  public void test2() {
    System.out.println("This is test Method 2");
  }
 
  @AfterMethod
  public void afterMethod() {
    System.out.println("After Method");
  }
 
  @AfterClass
  public void afterClass() {
    System.out.println("After Class");
  }
 
  @AfterTest
  public void afterTest() {
    System.out.println("After Test");
  }
 
  @AfterSuite
  public void afterSuite() {
    System.out.println("After Suite");
  }
}