package WorkingWithMs_EXCEL;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDynamicDataIntoExcel {

	public static void main(String[] args) throws IOException {

        FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\file_dynamic.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("DynamicData");
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Enter how many rows?");
		int noOfrows = in.nextInt();
		
		System.out.println("Enter how many cells?");
		int noOfcells = in.nextInt();
		
		
		for(int r = 0;r<=noOfrows;r++)
		{
			XSSFRow currentRow = sheet.createRow(r);
			
			for(int c= 0;c < noOfcells;c++)
			{
				XSSFCell cell = currentRow.createCell(c); 
				cell.setCellValue(in.next());
				//System.out.print(cell.toString()+"\t");
			}
			//System.out.println();
		}
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is created....");
		

	}

}
