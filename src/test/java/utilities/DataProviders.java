package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	//DataProvider1
		@DataProvider(name="LoginData")
		public String[][] getData() throws IOException{
			String path = ".\\testData\\OpenCart_LoginData.xlsx";//Taking xl file from testData folder
			ExcelUtility xlutil = new ExcelUtility(path);//creating an objet for ExcelUtility
	//we need total no. of rows and total num of cols before making 2d array to define its size to store all the data from Xl file		
			int totalrows = xlutil.getRowCount("Sheet1");
			int totalcols = xlutil.getCellCount("Sheet1",1);
			
			String loginData[][] = new String[totalrows][totalcols];//creates a 2dimensional array which can store
			
			for(int i=1; i<=totalrows; i++) {//1 read the data from xl storing in 2 dimensional array
				for(int j=0; j<totalcols; j++) {// i is row j is col
//bcs array index starts from 0th index thats why we are storing i-1 i.e 0th idx and for j it is 0 we have started loop so no change		
					loginData[i-1][j] = xlutil.getCellData("Sheet1", i, j);//1 0
				}
			}
			return loginData;//returning two dimensional array
		}
}
