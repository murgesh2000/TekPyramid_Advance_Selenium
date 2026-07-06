package DDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class AsignmentDDTExcell {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Employee_Details.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Employee");

		for(int i=0;i<=sh.getLastRowNum();i++)
		{
			Row row = sh.getRow(i);
			for(int j=0;j<row.getLastCellNum();j++)
			{
				try {
					Cell cell = row.getCell(j);
					if(cell.equals(null) || cell.equals(""))
					{
						throw new NullPointerException();
					}
					System.out.print(cell.toString() + " || ");

				}catch (NullPointerException e) {
					System.out.print("Null  ||");
				}
			}
			System.out.println();
		}

		wb.close();
	}
}
