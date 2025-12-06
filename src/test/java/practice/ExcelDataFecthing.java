package practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataFecthing {

	public static void main(String[] args) throws IOException {
	
//		String path=System.getProperty("user.dir");
//		FileInputStream file= new FileInputStream(path+"\\testdata\\example.xlsx");
//
//		XSSFWorkbook workbook= new XSSFWorkbook(file);
//		
//		XSSFSheet sheet= workbook.getSheet("fam");
		
		
//		int rownum= sheet.getLastRowNum();
//		
//		int colnum= sheet.getRow(1).getLastCellNum();
//		
//		System.out.println(rownum);
//		System.out.println(colnum);
//		
//		// read data from excel
//		for(int i=0;i<=rownum;i++) {
//			
//			XSSFRow  currenrow= sheet.getRow(i);
//			
//			for(int j=0;j<colnum;j++) {
//				
//				XSSFCell cell=  currenrow.getCell(j);
//				System.out.print("  "+cell.toString());
//			}
//			
//			System.out.println(" ");
//		}
//		
		//file.close();
		//workbook.close();
		
		// write data into excel
		
		
		FileOutputStream fileoutput =new FileOutputStream("F:\\Test Automation\\PracticeMaven\\testdata\\Book1.xlsx");
		
		XSSFWorkbook workbook1= new XSSFWorkbook();
		
		XSSFSheet sheet1=  workbook1.createSheet("Data");
		
		XSSFRow row1=sheet1.createRow(0);
		row1.createCell(0).setCellValue("Hello");
		row1.createCell(1).setCellValue(123);
		row1.createCell(2).setCellValue("Java");
		row1.createCell(3).setCellValue("Bright");
		row1.createCell(4).setCellValue("Hello");
		
		
		XSSFRow row2=sheet1.createRow(1);
		row2.createCell(0).setCellValue("new row");
		row2.createCell(1).setCellValue(1233);
		row2.createCell(2).setCellValue("python");
		row2.createCell(3).setCellValue("shree narayna");
		row2.createCell(4).setCellValue("worst");
	
		workbook1.write(fileoutput);
		fileoutput.close();
        workbook1.close();	
	}

}
