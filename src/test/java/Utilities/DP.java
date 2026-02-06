package Utilities;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
public class DP {
    @DataProvider(name="LoginCredentials")
    public Object[][] getData() throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/testData/Opencart_LoginData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int rowCount = sheet.getPhysicalNumberOfRows();
        Object[][] data = new Object[rowCount - 1][3];

        for (int i = 1; i < rowCount; i++) {
            XSSFRow row = sheet.getRow(i);
              try{
                data[i - 1][0] = row.getCell(0).getStringCellValue();
                data[i - 1][1] = row.getCell(1).getStringCellValue();
                data[i - 1][2] = row.getCell(2).getStringCellValue(); 
              }
              catch(Exception e){
                  data[i - 1][0] ="$";
                data[i - 1][1] = row.getCell(1).getStringCellValue();
                data[i - 1][2] = row.getCell(2).getStringCellValue(); 
              }
        }

        workbook.close();
        fis.close();

        return data;
    }
    

}
