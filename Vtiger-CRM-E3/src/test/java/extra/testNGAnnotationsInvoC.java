package extra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class testNGAnnotationsInvoC {

		@Test(invocationCount=10)
		public void create() {
			Reporter.log("create noida..", true);
		}
		
		@Test(invocationCount=4,dependsOnMethods="create")
		public void modify() {
			Reporter.log("modify noida......",true);
		}
		
		@Test(enabled=false)
		public void delete() {
			Reporter.log("Delete Noida....",true);
		}
}
