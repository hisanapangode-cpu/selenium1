package Hybridpack;

public class TestDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExcelUtils excel = new ExcelUtils("C:\\testfolder_seleniumtest\\Hybrid.xlsx","Sheet1");
        KeywordsLibrary key = new KeywordsLibrary();

        int rowCount = excel.getRowCount();
        for (int i = 1; i <= rowCount; i++) {
        	 System.out.println("rowCount="+rowCount );
            String keyword = excel.getCellData(i, 0);   //Keyword
            System.out.println("keyword="+keyword );
            String locatorType = excel.getCellData(i, 1);
            
            System.out.println("locatorType="+locatorType );
            String locatorValue = excel.getCellData(i, 2);
            String testData = excel.getCellData(i, 3);
            System.out.println("testData="+testData );

            switch (keyword) {
                case "OpenBrowser":
                    key.openBrowser(testData);
                    break;
                case "Navigate":
                    key.navigate(testData);
                    break;
                case "EnterText":
                    key.enterText(locatorType, locatorValue, testData);
                    break;
                case "Click":
                    key.click(locatorType, locatorValue);
                    break;
                case "closeBrowser":
                    key.closeBrowser();
                    break;
            }
        }
    }

	}


