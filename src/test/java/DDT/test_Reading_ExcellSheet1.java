package DDT;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class test_Reading_ExcellSheet1 {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".\\\\src\\\\test\\\\resources\\\\Normal_ExcellFile.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh =  wb.getSheet("org");

		for(int i=0; i<=sh.getLastRowNum()-1; i++)
		{
			Row row = sh.getRow(i);
			for(int j =0;j<=row.getLastCellNum()-1;j++)
			{
				System.out.print("   "+row.getCell(j).getStringCellValue());
			}
			System.out.println();
		}



	}

}
