package Fileoperate;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class Diagonal {
	public static void main (String[] args ) throws Exception {
		File f = new File("C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\Book1.xlsx");
		FileOutputStream A1 = new FileOutputStream(f);
		XSSFWorkbook note = new XSSFWorkbook();
		XSSFSheet sheet = note.createSheet("task");
		String sentence = "Have a great day";
		String[] words = sentence.split(" ");
		for (int i =0; i < words.length; i++) {
			XSSFRow row = sheet.createRow(i);
			XSSFCell cell = row.createCell(i);
	cell.setCellValue(words[i]);
		}
	    note.write(A1); 
	    A1.close();
	    note.close(); 
	    
	    System.out.println("Excel file created successfully!");
    }
	}

