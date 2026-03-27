package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class TaskAndDDT {
	
	
//	@Test
//	public void receiver() throws EncryptedDocumentException, IOException {
//		FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Number.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Sheet1");
//		int row = sh.getPhysicalNumberOfRows();
//		int column = sh.getRow(0).getPhysicalNumberOfCells();
//		
//		Object[][] obj = new Object[row][column];
//		for (int i = 0; i < row; i++) {
//			for (int j = 0; j < column; j++) {
//				obj[i][j] = sh.getRow(i).getCell(j).toString();
//				if((int) Double.parseDouble((String)obj[i][j]) % 2 == 0) {
//					System.out.println((int) Double.parseDouble((String)obj[i][j])+" is even");
//				}
//				else {
//					System.out.println((int) Double.parseDouble((String)obj[i][j])+" is odd");
//				}
//			}
//		}
//	}
	
	
//	@Test
//	public void receiver() throws EncryptedDocumentException, IOException {
//		FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Number.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Sheet1");
//		int row = sh.getPhysicalNumberOfRows();
//		int column = sh.getRow(0).getPhysicalNumberOfCells();
//		
//		Object[][] obj = new Object[row][column];
//		int cnt = 0 , itr = 0 ;
//		for (int i = 0; i < row; i++) {
//			for (int j = 0; j < column; j++) {
//				obj[i][j] = sh.getRow(i).getCell(j).toString();
//				
//			}
//			
//		}
//	}
	
	@Test
	public void receiver() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\SeleniumFile\\Number.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		
		Object[][] obj = new Object[row][column];
		
		
		int cnt = 0 ;
		for (int i = 0; i < obj.length; i++) {
			for (int j = 0; j < obj[i].length; j++) {
				if ((int) Double.parseDouble((String)obj[i][j]) % 2 == 0) {
					cnt++ ;
					System.out.println((int) Double.parseDouble((String)obj[i][j]));
				}
				
			}
		}
	}
}
