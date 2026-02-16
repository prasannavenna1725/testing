package parallel;


	

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class provider_demo
	{
	@DataProvider(name="madhu")
	public Object[][] dataProviderMethod()
	{
		return new Object[][] {{"1.venna"},
			{"2.ankitha"},{"3.harika"}};
			
		}
		@Test(dataProvider="venna")
		public void testMethod(String data)
		{
			System.out.println("data is: "+data);
		}
	}

