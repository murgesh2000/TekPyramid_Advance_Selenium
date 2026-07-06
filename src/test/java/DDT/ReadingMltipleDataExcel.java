package DDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMltipleDataExcel {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".//src//test//resources//Normal_ExcellFile.xlsx");

		Workbook wb = WorkbookFactory.create(fis);

		Sheet sh = wb.getSheet("org");

		int RowCount = sh.getLastRowNum();

		for(int i = 1;i<= RowCount; i++)
		{
			System.out.println(sh.getRow(i).getCell(0)+ "  -> "+sh.getRow(i).getCell(1));
		}

		wb.close();

	}

}
