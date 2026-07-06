package DDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;

public class test_Reading_ExcellSheet {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Normal_ExcellFile.xlsx");

		Workbook wb = WorkbookFactory.create(fis);

		Sheet sh = wb.getSheet("org");

		for(int i = 1;i<=5;i++)
		{
			Row row = sh.getRow(i);
			Cell cell = row.getCell(1);
			System.out.println(cell.getStringCellValue());
		}

		wb.close();

	}

}
