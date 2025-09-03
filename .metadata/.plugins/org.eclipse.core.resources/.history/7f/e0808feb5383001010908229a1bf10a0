package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

public class Dataproviders {

    ExcelUtils excel;
    public Logger logger = LogManager.getLogger(this.getClass());


	@DataProvider(name = "inviteCodeOptions")
    public Object[][] getInviteCodeOptions() {
        return new Object[][] {
            { "YXAA4UZQ" },
            { "" }
        };
	
	}
	
	@DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws Exception {
		String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/LoginTestData.xlsx";
		System.out.println("Excel File Path: " + filePath);

        String sheetName = "LoginData";
        
        ExcelUtils excel = new ExcelUtils();
        excel.setExcelFile(filePath, sheetName);
        logger.info("sheet found!");
        return excel.getTestData(sheetName);
	}



	
	@DataProvider(name = "webinarTypes")
	public Object[][] provideTypes() {
	    return new Object[][] {
	        {"new"},
	        {"new"}
	    };
	}
}
	
	
	
	
	
	
	
	
	
	
	
