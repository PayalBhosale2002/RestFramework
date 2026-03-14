package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name="AllData")
	public String[][] AllDataProvider()
	{
		String fName=System.getProperty("user.dir")+"//TestData//TestData.xlsx";
		int totalRowCount=ReadExcelFile.getRowCount(fName,"Sheet1");
		int totalColumnCount=ReadExcelFile.getColCount(fName,"Sheet1");
		
		String userData[][]=new String[totalRowCount-1][totalColumnCount];
		
		for(int rowNo=1;rowNo<totalRowCount;rowNo++)
		{
			for(int columnNo=0;columnNo<totalColumnCount;columnNo++)
			{
				userData[rowNo-1][columnNo]=ReadExcelFile.getCellValue(fName, "Sheet1", rowNo, columnNo);
			}
		}
		return userData;
		
		
	}
	
	@DataProvider(name="UserNameData")
	public String[] UserNameData()
	{
		String fName=System.getProperty("user.dir")+"//TestData//TestData.xlsx";
		int totalRowCount=ReadExcelFile.getRowCount(fName,"Sheet1");
	
		
		String userData[]=new String[totalRowCount];
		
		for(int rowNo=1;rowNo<=totalRowCount;rowNo++)
		{
			userData[rowNo-1]=ReadExcelFile.getCellValue(fName, "Sheet1", rowNo, 1);
		}
		return userData;
		
		
	}

}
