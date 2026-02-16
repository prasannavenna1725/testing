package parallel;


	

	import org.testng.annotations.Test;

	public class group_demo {
		@Test(groups= {"prasanna"})
		  public void f() {
			  System.out.println(" first testcase");
		  }
		  @Test
		  public void f1() {
			  System.out.println("second testcase");
		  }}

