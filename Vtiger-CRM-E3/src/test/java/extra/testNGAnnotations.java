package extra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class testNGAnnotations {

		@Test(priority=1)
		public void create() {
			Reporter.log("create noida..", true);
		}
		
		@Test(priority=0)
		public void modify() {
			Reporter.log("modify noida..",true);
		}
		
		@Test(priority=-1)
		public void delete() {
			Reporter.log("Delete Noida....",true);
		}
}
