package day3;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
//import jxl.Cell;

public class p2_apachepoi {
	public static void main(String[] args)
	{
		try (FileInputStream file = new FileInputStream("C:\\Selenium Demo\\logintest.xls");
				HSSFWorkbook workbook = new HSSFWorkbook(file))
		{
			HSSFSheet sheet = workbook.getSheetAt(0);
			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext())
			{
				Row row = rowIterator.next();
				Iterator<Cell> cellIterator = row.cellIterator();
				while (cellIterator.hasNext())
				{
					Cell cell = cellIterator.next();
					switch (cell.getCellType())
					{
					case STRING:
						System.out.println(cell.getStringCellValue() + "\t");
						break;
					case NUMERIC:
						System.out.println(cell.getNumericCellValue() + "\t");
						break;
					default:
						break;
					}
				}
			System.out.println();
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}
