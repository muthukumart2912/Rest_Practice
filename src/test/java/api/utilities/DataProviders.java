package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "userData")
    public Object[][] testData(){
        return ExcelUtils.getTestData("src/test/resources/testdata/testdata.xlsx","Sheet1");
    }

}
