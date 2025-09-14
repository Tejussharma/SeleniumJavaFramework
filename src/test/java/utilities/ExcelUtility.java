package utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {
    FileInputStream file;
    XSSFWorkbook wb;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;
    String path;

    public ExcelUtility(String path){
        this.path = path;
    }


    public int getRowCount(String sheetName) throws IOException {
         file = new FileInputStream(this.path);
         wb = new XSSFWorkbook(file);
         sheet = wb.getSheet(sheetName);
        int rowNum =  sheet.getLastRowNum();
        wb.close();
        file.close();
        return rowNum;
    }

    public int getColCount(String sheetName) throws IOException {
         file = new FileInputStream(this.path);
         wb = new XSSFWorkbook(file);
         sheet = wb.getSheet(sheetName);
        int colNum =  sheet.getRow(0).getLastCellNum();
        wb.close();
        file.close();
        return colNum;
    }

    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
        file = new FileInputStream(this.path);
        wb = new XSSFWorkbook(file);
        sheet = wb.getSheet(sheetName);
        row = sheet.getRow(rowNum);
        cell = row.getCell(colNum);

        DataFormatter formatter = new DataFormatter();
        String data;
        try {
            data = formatter.formatCellValue(cell);
        } catch (Exception e) {
            data="";
        }
        wb.close();
        file.close();
        return data;
    }

    public void setCellData(String sheetName, int rowNum , int colNum,String data) throws IOException {
        file = new FileInputStream(this.path);
        wb = new XSSFWorkbook(file);
        if(wb.getSheetIndex(sheetName)==-1){
            wb.createSheet(sheetName);
        }
        sheet =  wb.getSheet(sheetName);
        if(sheet.getRow(rowNum)==null){
            sheet.createRow(rowNum);
        }
        row =sheet.getRow(rowNum);
        row.createCell(colNum).setCellValue(data);
        FileOutputStream file2 = new FileOutputStream(this.path);
        wb.write(file2);
        wb.close();
        file.close();
        file2.close();


    }

}
