package TestNGPack;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardSoftAssert {
  @Test
  public void Hard() {
	  System.out.println("Hard Assert");
	  System.out.println("Hard Assert");
	  Assert.assertEquals(1,2); //Hard Assert
	  System.out.println("Hard");
	  System.out.println("Hard");
	    }
  @Test
  void Soft()
  {
	  System.out.println("Soft Assert");
	  System.out.println("Soft Assert");
	  SoftAssert sa=new SoftAssert();
	  sa.assertEquals(1, 2);
	  System.out.println("Soft");
	  System.out.println("Soft");
	  sa.assertAll();
  }
}
