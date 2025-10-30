package testPages;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import reusableComponents.ExcelOperations;
import testBase.TestBase;

import java.util.HashMap;

public class UplLmsLoginTests extends TestBase{

	
	String fileName = "//src//test//resources//testData//UplLms_Login.xlsx";

	ExcelOperations excel = new ExcelOperations(fileName, "Sheet1");
	
	

	@Test(dataProvider = "UplLmsLogin")
	public void uplLmsLogin(Object obj1) throws Exception {
		HashMap<String, String> testData = (HashMap<String, String>) obj1;
		uplLmsHomePageObjects.clickLogin();
		uplLmsLoginPageObjects.completeLogin(testData);

		Assert.assertEquals(uplLmsDashboardPageObjects.getUserNameHeaderText(),"Admin Admin");

	}
	
	
	// Data provider method --> return object array

		@DataProvider(name = "UplLmsLogin")
		public Object[][] testDataSupplier() throws Exception {
			Object[][] obj = new Object[excel.getRowCount()][1];
			for (int i = 1; i <= excel.getRowCount(); i++) {
				HashMap<String, String> testData = excel.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;

		}


}
