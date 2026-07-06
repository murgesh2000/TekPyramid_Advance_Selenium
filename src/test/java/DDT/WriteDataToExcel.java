package DDT;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataToExcel {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".//src//test//resources//Normal_ExcellFile.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(1);
		Cell cell = row.createCell(3);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("PASS");

		FileOutputStream fos = new FileOutputStream(".//src//test//resources//Normal_ExcellFile.xlsx");
		wb.write(fos);
		wb.close();

		System.out.println("====Executed=====");

	}

}
