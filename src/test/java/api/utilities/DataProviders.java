package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="Data")
	public String [][] getData() throws IOException
	{
		String path=System.getProperty("user.dir")+ "//testdata//User.xlsx";
		ExcelUtility xlutil = new ExcelUtility(path);
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1", 1);
		String apiData[][]=new String[totalrows][totalcols];
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j<totalcols;j++)
			{
				apiData[i-1][j] = xlutil.getCellData("Sheet1", i, j); 
			}
		}
		return apiData;//returning two dimensional array
	}
	
	@DataProvider(name="UserNames")
		public String [] getUserNames() throws IOException
		{
			String path=System.getProperty("user.dir")+ "//testdata//User.xlsx";
			ExcelUtility xlutil = new ExcelUtility(path);
			
			int rownum=xlutil.getRowCount("Sheet1");
			
			String apiData[]= new String[rownum];
			for(int i=1;i<=rownum;i++)
			{
				apiData[i-1]=xlutil.getCellData("Sheet1", i, 1);
			}

		return apiData;//returning two dimensional array
	}
}



