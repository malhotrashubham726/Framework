package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException {
		String path=".\\testData\\OpenCart_LoginData.xlsx"; // Taking xl file from testData
//		String path="C:\\Users\\K9IN\\eclipse-workspace\\Framework\\testData\\OpenCart_LoginData.xlsx";
		
//		String path=System.getProperty("user.dir") + "\\testData\\OpenCart_LoginData.xlsx";
		
		ExcelUtility xlutil=new ExcelUtility(path);
		int totalRows=xlutil.getRowCount("Sheet1");
		int totalCols=xlutil.getCellCount("Sheet1", 1);
		
		String [][]loginData=new String[totalRows][totalCols];
		for(int i=1; i<=totalRows; i++) {
			for(int j=0; j<totalCols; j++) {
				loginData[i-1][j]=xlutil.getCellData("Sheet1", i, j);
			}
		}
	
		return loginData; 	// returns two dimensional array
			
		
	}
}