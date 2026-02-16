package parallel;


	

	import org.testng.Assert;
	import org.testng.annotations.Test;

	public class hardassert {
		 @Test
		  public void f() {
			  
		  String actual_result="prasanna";
		  String expected_result="venna";
		  Assert.assertEquals(actual_result,expected_result);
	

		  Assert.assertTrue(5<3,"error");
		  System.out.println("-----A----");
		  Assert.fail("errorrrr");
		  System.out.println("----B---");
		 }
		 
	}


