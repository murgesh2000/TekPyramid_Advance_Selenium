package DDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMltipleData_Conditions {

	public static void main(String[] args) throws Exception {

		String expectTestId = "TC_2";
		String data1="";
		String data2="";
		String data3="";
		boolean flag = false;

		FileInputStream fis = new FileInputStream(".//src//test//resources//Normal_ExcellFile.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int RowCnt = sh.getLastRowNum();

		for(int i = 0;i<= RowCnt;i++)
		{
			String data="";

			try {
				data = sh.getRow(i).getCell(0).toString();
				if(data.equals(expectTestId))
				{
					flag = true;
					data1 =sh.getRow(i).getCell(0).toString();
					data2 =sh.getRow(i).getCell(1).toString();
					data3 =sh.getRow(i).getCell(2).toString();

				}
			}catch (Exception e) {}
		}

		if(flag == true)
		{
			System.out.println(data1);
			System.out.println(data2);
			System.out.println(data3);
		}
		else {
			System.out.println(expectTestId+" data is not available");
		}

		wb.close();
	}


}

