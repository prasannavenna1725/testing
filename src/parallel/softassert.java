package parallel;


import org.testng.asserts.SoftAssert;

public class softassert {
@org.testng.annotations.Test
void f()
{
	String actual_result="madhu";
	String expected_result="harika";
	
	SoftAssert st=new SoftAssert();
	st.assertEquals("madhu","harika");
	st.assertTrue(5>11,"error");
	
	st.assertAll();
}
}


