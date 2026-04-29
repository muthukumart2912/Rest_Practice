package api.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ExcelUtils {

    private static final Logger logger = LogManager.getLogger();

    private  ExcelUtils(){

    }


    public static Object[][] getTestData(String path ,String sheetName){
        List<Map<String,String>> out = readExcel(path,sheetName);
        Object[][] data = new Object[out.size()][1];

        for (int i = 0; i< out.size();i++){
            data[i][0] = out.get(i);
        }
        return data;
    }

    private  static List<Map<String,String>> readExcel(String path, String sheetName) {

        List<Map<String,String>> testdata = new ArrayList<>();
        DataFormatter dataFormatter = new DataFormatter();
        try(  FileInputStream fis = new FileInputStream(path)) {
           Workbook workbook = WorkbookFactory.create(fis);
           Sheet sheet = workbook.getSheet(sheetName);
           Row headerRow = sheet.getRow(0);

           // Iterate through all rows starting from 1 (skipping header)
           for(int i = 1 ; i <= sheet.getLastRowNum(); i++){
               Row row = sheet.getRow(i);

               if(row == null) continue;

               Map<String,String> data = new LinkedHashMap<>();
               // Iterate through all columns based on header
               for(int j = 0 ; j < headerRow.getLastCellNum() ; j++){
                   String header = dataFormatter.formatCellValue(headerRow.getCell(j));
                   Cell cell = row.getCell(j);
                   String value = (cell != null) ? dataFormatter.formatCellValue(cell) : "";
                   data.put(header,value);
               }
               testdata.add(data);
           }
        }
        catch (Exception e){
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }
        return testdata;
    }
}
