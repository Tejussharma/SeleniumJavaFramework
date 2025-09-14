package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public Object[][] DP1() throws IOException {

        String path = ".\\TestData\\Login_TestData.xlsx";
        ExcelUtility xlutil = new ExcelUtility(path);
        int totalrows = xlutil.getRowCount("Sheet1");
        int totalcols = xlutil.getColCount("Sheet1");

        String loginData[][] = new String[totalrows][totalcols];


        for(int i = 1;i<=totalrows;i++){
            for(int j=0;j<totalcols;j++){
                loginData[i-1][j] = xlutil.getCellData("Sheet1",i,j);
            }
        }

        return loginData;


    }
}
